import json
import urllib.request

url = "https://bookingapp-ade12-default-rtdb.firebaseio.com/hotels.json"

data = [
    {
        "id": 1,
        "name": "Grand Plaza",
        "description": "Luxury hotel in the city center",
        "pricePerNight": 250.0,
        "imageUrl": "https://images.unsplash.com/photo-1566073771259-6a8506099945",
        "location": "New York"
    },
    {
        "id": 2,
        "name": "Ocean View",
        "description": "Beautiful views of the ocean",
        "pricePerNight": 180.0,
        "imageUrl": "https://images.unsplash.com/photo-1582719508461-905c673771fd",
        "location": "Miami"
    },
    {
        "id": 3,
        "name": "Mountain Retreat",
        "description": "Cozy cabin in the woods",
        "pricePerNight": 120.0,
        "imageUrl": "https://images.unsplash.com/photo-1542314831-068cd1dbfeeb",
        "location": "Denver"
    },
    {
        "id": 4,
        "name": "Urban Inn",
        "description": "Affordable stay in downtown",
        "pricePerNight": 90.0,
        "imageUrl": "https://images.unsplash.com/photo-1551882547-ff40c63fe5fa",
        "location": "Chicago"
    },
    {
        "id": 5,
        "name": "Lakeside Lodge",
        "description": "Peaceful getaway by the lake",
        "pricePerNight": 150.0,
        "imageUrl": "https://images.unsplash.com/photo-1571896349842-33c89424de2d",
        "location": "Seattle"
    },
    {
        "id": 6,
        "name": "Desert Oasis",
        "description": "Experience the magic of the desert",
        "pricePerNight": 300.0,
        "imageUrl": "https://images.unsplash.com/photo-1542314831-068cd1dbfeeb",
        "location": "Dubai"
    },
    {
        "id": 7,
        "name": "Historic Castle",
        "description": "Stay in a real castle",
        "pricePerNight": 200.0,
        "imageUrl": "https://images.unsplash.com/photo-1566073771259-6a8506099945",
        "location": "Edinburgh"
    },
    {
        "id": 8,
        "name": "Tropical Paradise",
        "description": "Relax in a tropical haven",
        "pricePerNight": 160.0,
        "imageUrl": "https://images.unsplash.com/photo-1571896349842-33c89424de2d",
        "location": "Bali"
    },
    {
        "id": 9,
        "name": "City Lights",
        "description": "Modern hotel with skyline views",
        "pricePerNight": 190.0,
        "imageUrl": "https://images.unsplash.com/photo-1551882547-ff40c63fe5fa",
        "location": "Tokyo"
    },
    {
        "id": 10,
        "name": "Safari Lodge",
        "description": "Adventure awaits in the wild",
        "pricePerNight": 350.0,
        "imageUrl": "https://images.unsplash.com/photo-1582719508461-905c673771fd",
        "location": "Kenya"
    },
    {
        "id": 11,
        "name": "Alpine Chalet",
        "description": "Ski-in/ski-out luxury",
        "pricePerNight": 280.0,
        "imageUrl": "https://images.unsplash.com/photo-1542314831-068cd1dbfeeb",
        "location": "Swiss Alps"
    },
    {
        "id": 12,
        "name": "Riverside Cottage",
        "description": "Charming cottage by the river",
        "pricePerNight": 130.0,
        "imageUrl": "https://images.unsplash.com/photo-1571896349842-33c89424de2d",
        "location": "Cotswolds"
    },
    {
        "id": 13,
        "name": "Modern Loft",
        "description": "Stylish loft in the art district",
        "pricePerNight": 110.0,
        "imageUrl": "https://images.unsplash.com/photo-1551882547-ff40c63fe5fa",
        "location": "Berlin"
    },
    {
        "id": 14,
        "name": "Beachfront Villa",
        "description": "Private villa on the beach",
        "pricePerNight": 500.0,
        "imageUrl": "https://images.unsplash.com/photo-1582719508461-905c673771fd",
        "location": "Maldives"
    },
    {
        "id": 15,
        "name": "Cultural Heritage",
        "description": "Traditional stay in historic Kyoto",
        "pricePerNight": 220.0,
        "imageUrl": "https://images.unsplash.com/photo-1566073771259-6a8506099945",
        "location": "Kyoto"
    }
]

json_data = json.dumps(data).encode('utf-8')
req = urllib.request.Request(url, data=json_data, method='PUT')
req.add_header('Content-Type', 'application/json')

try:
    with urllib.request.urlopen(req) as response:
        print(f"Status: {response.status}")
        print(f"Response: {response.read().decode('utf-8')}")
        print("Data successfully uploaded to Firebase!")
except Exception as e:
    print(f"Error: {e}")
