# 🎓 Smart Campus Navigator

A graph-based campus navigation system that helps students, faculty, and visitors find the shortest route between locations inside a large educational campus using Dijkstra's Algorithm.

---

## 📌 Project Overview

Large campuses often contain multiple academic blocks, hostels, cafeterias, auditoriums, medical facilities, and placement centers spread across a vast area.

Smart Campus Navigator helps users:

- Find the shortest path between campus locations
- Calculate total travel distance
- Navigate efficiently across campus
- Demonstrate real-world application of Data Structures and Algorithms

The project models the campus as a weighted graph where:

- Locations are vertices (nodes)
- Pathways are edges
- Distances are edge weights

Dijkstra's Algorithm is used to compute the optimal route.

---

## 🚀 Features

### Navigation System
- Select source location
- Select destination location
- Calculate shortest route
- Display total distance

### DSA Implementation
- Graph Data Structure
- Adjacency List Representation
- Priority Queue
- Dijkstra's Shortest Path Algorithm

### User Interface
- Clean and responsive UI
- Interactive dropdown selection
- Real-time route calculation

### Backend API
- Java HTTP Server
- REST-style endpoint communication
- JSON response handling

---

## 🛠️ Tech Stack

### Frontend
- HTML5
- CSS3
- JavaScript

### Backend
- Java

### Data Structures & Algorithms
- Graph
- Adjacency List
- Priority Queue
- Dijkstra Algorithm

---

## 📂 Project Structure

```text
SmartCampusNavigator/

│
├── backend/
│   ├── Main.java
│   ├── Graph.java
│   └── Dijkstra.java
│
└── frontend/
    ├── index.html
    ├── style.css
    └── script.js
```

---

## 🏫 Campus Locations

The campus graph consists of the following locations:

1. Main Gate
2. Admin Block
3. Library
4. CSE Block
5. ECE Block
6. Mechanical Block
7. Auditorium
8. Hostel
9. Cafeteria
10. Placement Cell
11. Medical Center
12. Sports Complex

---

## 🗺️ Campus Graph

The campus is represented as a weighted graph.

Example:

```text
Main Gate
    |
Admin Block
    |
 Library
 /  |   \
CSE ECE Placement Cell
 |   |       |
Cafe Auditorium Medical Center
 |
Hostel
 |
Sports Complex
```

Each edge contains the walking distance in meters.

---

## ⚙️ Algorithm Used

### Dijkstra's Algorithm

Dijkstra's Algorithm finds the shortest path between two nodes in a weighted graph.

Steps:

1. Initialize all distances as infinity.
2. Set source distance to 0.
3. Insert source into Priority Queue.
4. Extract nearest node.
5. Relax adjacent edges.
6. Update shortest distances.
7. Repeat until destination is reached.

### Time Complexity

```text
O((V + E) log V)
```

Where:

- V = Number of Locations
- E = Number of Paths

---

## 📡 API Endpoint

### Find Route

```http
GET /route
```

Example:

```http
http://localhost:8080/route?source=Hostel&destination=PlacementCell
```

Sample Response:

```json
{
  "distance": 210,
  "path": "Hostel -> Cafeteria -> PlacementCell"
}
```

---

## ▶️ How To Run

### Step 1: Navigate to Backend Folder

```bash
cd backend
```

### Step 2: Compile Java Files

```bash
javac *.java
```

### Step 3: Start Server

```bash
java Main
```

Output:

```text
Smart Campus Navigator Server Running on http://localhost:8080
```

### Step 4: Open Frontend

Open:

```text
frontend/index.html
```

in your browser.

---

## 🧪 Sample Test Cases

### Test Case 1

Source:

```text
Hostel
```

Destination:

```text
PlacementCell
```

Output:

```text
Hostel -> Cafeteria -> PlacementCell
Distance: 210 m
```

---

### Test Case 2

Source:

```text
MainGate
```

Destination:

```text
Library
```

Output:

```text
MainGate -> AdminBlock -> Library
Distance: 180 m
```

---

## 🎯 Learning Outcomes

Through this project, the following concepts were implemented:

- Graph Data Structure
- Weighted Graph Modeling
- Dijkstra's Algorithm
- Priority Queue
- Java Backend Development
- REST API Communication
- Frontend-Backend Integration
- Problem Solving Using DSA

---

## 📈 Future Enhancements

- Interactive Campus Map
- Clickable Location Nodes
- Route Visualization
- GPS Integration
- Multi-Campus Support
- Real-Time Crowd Analysis
- Mobile Application Version

---

## 👨‍💻 Author

Developed as a mini-project to demonstrate practical application of Data Structures & Algorithms, Java Backend Development, and Frontend Integration through a Smart Campus Navigation System.
