from flask import Flask, request, jsonify
from flask_cors import CORS
import json
import random
import numpy as np
from datetime import datetime
import requests
import os

app = Flask(__name__)
CORS(app)

class TravelPlanner:
    def __init__(self):
        self.cost_models = self._load_cost_models()
    
    def _load_cost_models(self):
        return {
            'flight': lambda dist: dist * 0.15 + random.uniform(50, 200),
            'train': lambda dist: dist * 0.08 + random.uniform(20, 100),
            'bus': lambda dist: dist * 0.05 + random.uniform(10, 50),
            'car': lambda dist: dist * 0.12 + random.uniform(30, 80)
        }
    
    def get_weather_data(self, location, date, api_key):
        """Get weather data from OpenWeatherMap API"""
        if not api_key or api_key == 'stub':
            return self._get_mock_weather()
        
        try:
            url = f"http://api.openweathermap.org/data/2.5/weather"
            params = {
                'q': location,
                'appid': api_key,
                'units': 'metric'
            }
            response = requests.get(url, params=params)
            data = response.json()
            return data
        except:
            return self._get_mock_weather()
    
    def _get_mock_weather(self):
        """Return mock weather data when API is unavailable"""
        conditions = ['Clear', 'Clouds', 'Rain', 'Snow']
        return {
            'weather': [{'main': random.choice(conditions)}],
            'main': {'temp': random.uniform(10, 30)},
            'mock_data': True
        }
    
    def get_places_data(self, location, api_key):
        """Get places data from Geoapify API"""
        if not api_key or api_key == 'stub':
            return self._get_mock_places()
        
        try:
            url = "https://api.geoapify.com/v1/geocode/search"
            params = {
                'text': location,
                'apiKey': api_key,
                'format': 'json',
                'limit': 1
            }
            response = requests.get(url, params=params)
            data = response.json()
            
            if data.get('results') and len(data['results']) > 0:
                result = data['results'][0]
                return {
                    'name': result.get('name', location),
                    'country': result.get('country', 'Unknown'),
                    'population': result.get('population', random.randint(50000, 2000000)),
                    'lat': result.get('lat', 0),
                    'lon': result.get('lon', 0),
                    'source': 'geoapify'
                }
            return self._get_mock_places()
        except:
            return self._get_mock_places()
    
    def _get_mock_places(self):
        """Return mock places data"""
        return {
            'name': 'Destination City',
            'country': 'Country',
            'population': random.randint(50000, 2000000),
            'lat': round(random.uniform(-90, 90), 6),
            'lon': round(random.uniform(-180, 180), 6),
            'source': 'mock',
            'mock_data': True
        }
    
    def generate_plan(self, journey_data, plan_type):
        """Generate a travel plan based on type"""
        budget = journey_data['budget']
        duration = journey_data['duration_days']
        members = journey_data['members']
        
        # Get real data from APIs
        weather_data = self.get_weather_data(
            journey_data['destination'], 
            journey_data['start_date'],
            journey_data.get('weather_api_key', '')
        )
        
        places_data = self.get_places_data(
            journey_data['destination'],
            journey_data.get('places_api_key', '')
        )
        
        # Calculate costs based on plan type
        if plan_type == 'within_budget':
            total = budget * 0.9
        elif plan_type == 'extra_saving':
            total = budget * 0.7
        else:  # expensive
            total = budget * 1.2
        
        transport_cost = total * 0.4
        hotel_cost = total * 0.35
        food_cost = total * 0.25
        
        return {
            'plan_type': plan_type,
            'total_cost': round(total, 2),
            'transport_cost': round(transport_cost, 2),
            'hotel_cost': round(hotel_cost, 2),
            'food_cost': round(food_cost, 2),
            'weather_data': weather_data,
            'places_data': places_data,
            'safety_score': round(random.uniform(0.7, 0.95), 2),
            'packing_list': self._generate_packing_list(weather_data, duration)
        }
    
    def _generate_packing_list(self, weather_data, duration):
        """Generate packing list based on weather and duration"""
        base_items = ['Passport', 'Wallet', 'Phone charger', 'Medications', 'Toiletries']
        
        weather_condition = weather_data.get('weather', [{}])[0].get('main', 'Clear')
        weather_items = {
            'Rain': ['Umbrella', 'Raincoat', 'Waterproof shoes'],
            'Snow': ['Warm coat', 'Gloves', 'Scarf', 'Boots'],
            'Clear': ['Sunscreen', 'Sunglasses', 'Hat'],
            'Clouds': ['Light jacket']
        }.get(weather_condition, [])
        
        duration_items = []
        if duration > 3:
            duration_items.extend(['Extra clothes', 'Laundry bag'])
        if duration > 7:
            duration_items.extend(['Travel adapter', 'Extra snacks'])
        
        return base_items + weather_items + duration_items

planner = TravelPlanner()

@app.route('/predictPlan', methods=['POST'])
def predict_plan():
    try:
        data = request.get_json()
        
        # Generate three plan variants
        plans = [
            planner.generate_plan(data, 'within_budget'),
            planner.generate_plan(data, 'extra_saving'),
            planner.generate_plan(data, 'expensive')
        ]
        
        return jsonify(plans)
    except Exception as e:
        return jsonify({'error': str(e)}), 500

@app.route('/health', methods=['GET'])
def health_check():
    return jsonify({'status': 'healthy'})

if __name__ == '__main__':
    app.run(host='0.0.0.0', port=5000, debug=True)