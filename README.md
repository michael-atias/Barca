# Barca – Client-Server Java Project

## Overview
This is my first major Java project, developed as part of my Software Engineering diploma. 
It implements a client-server board game with multithreaded server logic and a Swing GUI.
Some code sections contain repeated blocks, which was a learning experience at the time.
The focus was on understanding network communication, threading, and GUI design, rather than perfect code structure.

## Academic Context
- Program: Software Engineering Diploma
- Language: Java
- Architecture: Client–Server
- Communication: TCP Sockets
- Concurrency: Java Threads

## Project Description
The system allows multiple clients to connect to a server simultaneously.
Each client is handled in a separate thread, enabling concurrent communication
and proper handling of client connections and disconnections.

The game implements basic board logic, piece movement, and turn management.
It demonstrates a client-server architecture suitable for learning networking and GUI design.

## Key Concepts Implemented
- TCP socket communication
- Socket abstraction layer
- Multithreaded server design
- Client connection management
- Handling unexpected client disconnects
- Swing GUI implementation for the board and game interactions

## Running the Project
1. Start the **server** application.
2. Run one or more **client** applications in separate processes.
3. The clients will connect to the server and allow multiple players to interact concurrently.

> Note: UI icons were removed due to unknown licensing.

## Known Limitations
- Minor bugs may occur under certain conditions
- Basic input validation
- Limited error handling
- Academic-level implementation (focus on learning objectives, not production readiness)

## Documentation
The full academic project report (in Hebrew) is available here:
📄 `docs/Project_Report_HE.pdf`

## Assets & Licensing
- The original UI icons were removed due to unknown licensing.
- The focus of this repository is on the application logic and structure.

## License
This project is provided for educational purposes.
