# Ocean Explorer Kata

## Overview

This project is a Java-based backend application that simulates a probe moving on a 2D grid. The probe can move forward, backward, and turn left or right based on given commands. It also tracks its current position and visited locations.

## Features

* Initialize probe with position and direction
* Execute commands (`F`, `B`, `L`, `R`)
* Track visited positions
* Prevent movement outside the grid
* REST APIs for interaction
* Unit testing included

## Tech Stack

* Java
* Spring Boot
* Maven
* JUnit 5
* Mockito

## API Endpoints

### Initialize Probe

POST `/probe/init`

```json
{
  "x": 0,
  "y": 0,
  "direction": "NORTH"
}
```

### Execute Commands

POST `/probe/commands`

```json
{
  "commands": "FFRFF"
}
```

### Get Status

GET `/probe/status`

## Running the Application

```bash
mvn clean install
mvn spring-boot:run
```

## Running Tests

```bash
mvn test
```

## Example

Input: Start at (0,0,NORTH), Commands: FFRFF
Output: Position (2,2), Direction EAST

## Author

Kasala Hemasikha
