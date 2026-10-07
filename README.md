# Barca - Java Client-Server Board Game

Barca is a Java board game project developed as part of my Software Engineering studies.

The project began as a local implementation focused on learning Java, object-oriented programming, game logic, and GUI development. It was later extended into a client-server system to practice networking, concurrency, and modular design.

## Project Evolution

The project was developed in stages:

1. Local board game with the game rules, movement logic, and a Swing interface.
2. Separation of game logic, user interface, and communication responsibilities.
3. TCP client-server communication.
4. Support for multiple connected clients and concurrent game sessions.
5. Network players and AI-controlled opponents.

The main learning goal was to extend the game with networking without rewriting the core game logic.

## Architecture

The repository contains two Java applications.

### BarcaServer

The server is responsible for:

- Accepting TCP client connections
- Managing connected players
- Creating and managing game sessions
- Handling clients concurrently using threads
- Supporting network-player and AI-player games
- Handling client disconnects

### BarcaClient

The client is responsible for:

- Connecting to the server over TCP
- Sending and receiving game messages
- Displaying the board with Java Swing
- Handling player interaction
- Updating the interface according to game state received from the server

## Technical Highlights

- Java
- TCP/IP sockets
- Client-server architecture
- Multithreading
- Object-oriented programming
- Java Swing
- Game-state management
- AI opponent
- Reusable socket communication layer
- Client disconnect handling

## Project Structure

```text
Barca/
├── BarcaClient/
│   ├── src/
│   │   ├── final_ver/
│   │   └── assets/
│   ├── build.xml
│   └── manifest.mf
├── BarcaServer/
│   ├── src/
│   │   └── final_ver/
│   ├── build.xml
│   └── manifest.mf
└── docs/
    └── Project_Report_HE.pdf
```

## Building

The original project uses Apache Ant.

Build the server:

```bash
cd BarcaServer
ant clean jar
```

Build the client:

```bash
cd BarcaClient
ant clean jar
```

The generated JAR files are placed in each project's `dist` directory.

## Running

Start the server first from the repository root:

```bash
java -jar BarcaServer/dist/BarcaServer.jar
```

Then start one or more clients:

```bash
java -jar BarcaClient/dist/BarcaClient.jar
```

The client asks for the server address in `IP:PORT` format and then allows the player to choose between an AI opponent and a network player.

## Documentation

The original academic project report is available in Hebrew:

[`docs/Project_Report_HE.pdf`](docs/Project_Report_HE.pdf)

## Assets

The public repository uses replacement game artwork created specifically for this version of the project.

The original artwork was not republished as standalone assets because its original licensing information was unavailable.

## Background

This is an academic project from my Software Engineering studies and one of my earlier larger Java projects. The implementation is intentionally preserved close to the original code so the repository reflects the architecture and development approach I used at the time.
