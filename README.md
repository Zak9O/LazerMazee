# LazerMazee 🎮

A Java-based puzzle game inspired by [ThinkFun's Laser Maze](https://www.thinkfun.com/products/laser-maze/). This is a school project that implements a laser reflection puzzle game with both single-player and multiplayer capabilities.

## 🎯 About the Game

LazerMazee is a puzzle game where players must strategically place and rotate mirrors, beam splitters, and other optical pieces to guide laser beams to their targets. The game challenges players to think critically about light reflection and path planning.

## ✨ Features

### Game Modes
- **Campaign Mode**: Progress through multiple levels across different campaigns
- **Random Level Mode**: Play randomly generated levels with varying difficulty (Easy, Medium, Hard)
- **Specific Level Mode**: Choose and play specific levels, including bonus levels
- **Sandbox Mode**: Free play mode to experiment with pieces and create custom puzzles
- **Multiplayer Mode**: Online multiplayer via WebSocket connection (Azure deployment)

### Game Pieces
- **Laser Piece**: Source of the laser beam
- **Mirrors**: Single mirrors that reflect the laser beam
- **Double Mirrors**: Mirrors with two reflective surfaces
- **Beam Splitter**: Splits laser beams into multiple paths
- **Target**: Goal pieces that need to be hit by the laser
- **Wall Pieces**: Obstacles that block the laser
- **Cell Blockers**: Pieces that block specific grid cells
- **Checkpoints**: Intermediate goals in puzzles
- **Flicker**: Special pieces with dynamic behavior

### Additional Features
- **Save/Load Game**: Save your progress and load previous games
- **Lives System**: Campaign mode includes a lives mechanic
- **Sound Effects**: Background music and sound effects
- **JavaFX UI**: Rich graphical user interface

## 🛠️ Technology Stack

- **Java**: Core programming language
- **JavaFX 19**: GUI framework for the game interface
- **Spring Boot 3.2.5**: Backend server for multiplayer functionality
- **WebSocket (STOMP)**: Real-time multiplayer communication
- **Maven**: Build and dependency management
- **JUnit & Cucumber**: Testing framework (BDD tests)
- **Docker**: Containerization for deployment

## 📋 Prerequisites

- Java Development Kit (JDK) 17 or higher
- Maven 3.6 or higher
- Docker (optional, for multiplayer server deployment)

## 🚀 Getting Started

### Installation

1. Clone the repository:
```bash
git clone https://github.com/Zak9O/LazerMazee.git
cd LazerMazee
```

2. Build the project:
```bash
mvn clean install
```

### Running the Game

#### Single Player Mode
Run the JavaFX application:
```bash
mvn javafx:run
```

Or run directly from your IDE by executing the main class:
- Main Class: `View.LaserGameUI`

#### Multiplayer Server
Run the Spring Boot WebSocket server:
```bash
mvn spring-boot:run
```

The server will start on port 8080 by default.

### Docker Deployment

The project includes a Dockerfile for deploying the multiplayer server.

Build the Docker image:
```bash
docker build -t lazermaze-server .
```

Run the Docker container:
```bash
docker run -p 8080:8080 lazermaze-server
```

**Note**: The Azure cloud deployment is currently not active.

## 🧪 Testing

The project uses Cucumber for behavior-driven development (BDD) tests.

Run all tests:
```bash
mvn test
```

Test features include:
- Game mode selection and transitions
- Piece movement and rotation
- Laser shooting mechanics
- Multiplayer functionality
- Save/Load game functionality

## 📁 Project Structure

```
LazerMazee/
├── src/
│   ├── main/
│   │   └── java/
│   │       ├── Controllers/       # Game controllers and logic
│   │       ├── Model/             # Game models and engine
│   │       │   ├── Boards/        # Board implementations
│   │       │   ├── Campaign/      # Campaign mode logic
│   │       │   ├── GameEngine/    # Core game engine
│   │       │   ├── Level/         # Level management
│   │       │   ├── Multiplayer/   # Multiplayer game logic
│   │       │   ├── Pieces/        # Game pieces (mirrors, lasers, etc.)
│   │       │   ├── Shapes/        # Geometric shapes for rendering
│   │       │   └── Subscriber/    # Observer pattern implementation
│   │       ├── SavedGames/        # Save/Load functionality
│   │       ├── Server/            # Spring Boot multiplayer server
│   │       └── View/              # JavaFX UI components
│   └── test/                      # Cucumber feature tests and step definitions
├── Dockerfile                     # Docker configuration for server
├── pom.xml                        # Maven project configuration
└── README.md                      # This file
```

## 🎮 How to Play

1. **Start the Game**: Launch the application to see the main menu
2. **Select Game Mode**: Choose between Campaign, Random Level, Specific Level, or Sandbox mode
3. **Place Pieces**: Drag and drop pieces onto the game board
4. **Rotate Pieces**: Click on pieces to rotate them
5. **Shoot Laser**: Activate the laser to see if your setup hits all targets
6. **Win Condition**: Successfully guide the laser to all target pieces
7. **Save Progress**: Use the save feature to preserve your progress

## 🔧 Build System

The project uses Maven with the following key plugins:
- **javafx-maven-plugin**: For running the JavaFX application
- **spring-boot-maven-plugin**: For running the Spring Boot server

## 🤝 Multiplayer

The multiplayer mode uses WebSocket communication with STOMP protocol. Players can:
- Join a shared game session
- See real-time updates from other players
- Start and end games collaboratively

**Current Status**: The multiplayer server can be run locally or in a Docker container. The Azure cloud deployment is not currently active.

## 📝 License

This is a school project created for educational purposes.

## 👥 Contributors

This project was created as a school assignment.

## 🐛 Known Issues

- Azure cloud deployment for multiplayer is currently inactive
- Some game features may require additional configuration

## 📞 Support

For issues or questions, please open an issue on the GitHub repository.
