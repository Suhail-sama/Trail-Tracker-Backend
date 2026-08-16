# 🏔️ Vellingiri Trail Tracker

A real-time, full-stack reactive web application designed to track and monitor trekkers across the 7 segments of the Vellingiri Hill hike. This system provides live checkpoint monitoring using Server-Sent Events (SSE) to ensure trekker safety and manage trail flow.

## 🚀 Live Demo
* **Frontend (Vercel):** [https://trail-tracker-fronetnd.vercel.app](https://trail-tracker-fronetnd.vercel.app)
* **Backend API (Render):** [https://trail-tracker-backend.onrender.com](https://trail-tracker-backend.onrender.com)

---

## 🛠️ Technology Stack

### Frontend
* **Framework:** Angular (Standalone Components)
* **Styling:** Tailwind CSS
* **Reactivity:** RxJS
* **Hosting:** Vercel

### Backend
* **Framework:** Spring Boot (Java 21)
* **Architecture:** Spring WebFlux (Reactive Programming)
* **Database:** MongoDB Atlas (NoSQL)
* **Containerization:** Docker (Eclipse Temurin JRE 21)
* **Hosting:** Render

---

## ✨ Key Features
* **Real-Time Live Dashboard:** Utilizes Server-Sent Events (SSE) to push live check-in data from the server to the Angular frontend with zero polling delay.
* **Trekker Registration:** Form-based registration for new hikers starting the trail.
* **Checkpoint Check-Ins:** System to log when a trekker passes one of the 7 designated hills (`Hill_1` to `Hill_7`).
* **Reactive Data Flow:** End-to-end reactive architecture using Spring WebFlux and MongoDB Reactive Streams to handle high concurrency without blocking threads.
* **Cross-Origin Resource Sharing (CORS):** Fully configured to securely bridge the Vercel frontend and Render backend.

---

## 🏗️ System Architecture

1. **Client (Angular):** Connects to the backend via an `EventSource` stream. Users can select a specific hill segment to monitor from a dropdown menu.
2. **Server (Spring Boot):** When a check-in POST request is received, it saves the document to MongoDB and simultaneously broadcasts the event to a reactive `Sinks.Many` stream.
3. **Database (MongoDB Atlas):** Persists all trekker profiles and historical check-in logs.

---

## 💻 Local Development Setup

### Prerequisites
* Java 21 & Maven
* Node.js & npm
* Angular CLI
* MongoDB Atlas Cluster (or local MongoDB server)

### 1. Backend Setup (Spring Boot)
1. Clone the backend repository.
   ```bash
   git clone [https://github.com/Suhail-sama/Trail-Tracker-Backend.git](https://github.com/Suhail-sama/Trail-Tracker-Backend.git)
   cd Trail-Tracker-Backend
