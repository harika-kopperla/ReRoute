# ReRoute — Food Redistribution Matching System

ReRoute is a food redistribution application that connects available surplus food donations with organizations that need them.

The application uses a **graph database** to model and explore relationships between donors, donations, food types, locations, and recipient organizations. Based on a donation's food type and location, ReRoute finds suitable organizations that can receive it.

## The Problem

Food donors may have surplus food available, while shelters and other organizations may need that food. Finding suitable recipients can be difficult when multiple factors need to be considered, such as:

* Food type
* Location
* Organization capacity
* Food requirements
* Donation expiry time

ReRoute models these connected entities and relationships as a graph, making it possible to traverse the data and identify suitable matches.

## Solution

A donor provides surplus food, which is represented as a donation in the system. Each donation is connected to its food type and location.

Organizations are also connected to the food types they need and the areas where they operate.

ReRoute traverses these relationships to find organizations that match a donation based on its **food type** and **location**.

For example:

```text
Donation
   │
   ├── IS_TYPE → Cooked Vegetarian
   │                    ↑
   │                  NEEDS
   │                    │
   └── AVAILABLE_IN → Banjara Hills ← LOCATED_IN ── Organization
```
## Why a Graph Database?

The core problem in ReRoute is relationship-driven. A donation is connected to a food type and an area, while organizations are connected to the food types they need and the locations where they operate.

A graph database is a natural fit because these connections can be represented directly as nodes and relationships rather than reconstructed through multiple table joins.

ReRoute uses the graph structure to follow connections such as:

```text
(Donor)-[:DONATED]->(Donation)

(Donation)-[:IS_TYPE]->(FoodType)

(Donation)-[:AVAILABLE_IN]->(Area)

(Organization)-[:NEEDS]->(FoodType)

(Organization)-[:LOCATED_IN]->(Area)
```

This allows the application to traverse the graph and identify organizations that are connected to the same food type and area as a donation.

### Benefits of Using a Graph Database

* Relationships are first-class parts of the data model.
* Matching logic maps naturally to graph traversal.
* The data model can easily be extended with additional relationships, such as transportation availability, organization preferences, or donor history.
* Connected data can be queried directly using Cypher.

## Graph Data Model

The main entities in ReRoute are:

| Node           | Description                                             |
| -------------- | ------------------------------------------------------- |
| `Donor`        | A person or entity providing surplus food               |
| `Donation`     | A specific food donation available for redistribution   |
| `FoodType`     | The category of food being donated or requested         |
| `Area`         | The location associated with a donation or organization |
| `Organization` | A recipient organization that can receive donations     |

The relationships between these nodes are used to determine suitable matches.
## Tech Stack

* **Java 25**
* **Spring Boot**
* **Thymeleaf**
* **CognoDB** — Graph database
* **Neo4j Java Driver**
* **Cypher** — Graph query language
* **Maven**
* **HTML & CSS**

## How Matching Works

When a user selects **Find Matches** for a donation, ReRoute retrieves the donation's connected data from the graph.

The matching process checks whether an organization:

1. Needs the same food type as the donation.
2. Is located in the same area as the donation.

The graph relationships allow ReRoute to traverse from a `Donation` node to its connected `FoodType` and `Area`, and then find `Organization` nodes connected to those same nodes.

Conceptually, the matching pattern looks like:

```text
(Donation)-[:IS_TYPE]->(FoodType)<-[:NEEDS]-(Organization)

(Donation)-[:AVAILABLE_IN]->(Area)<-[:LOCATED_IN]-(Organization)
```

An organization is considered a suitable match when both conditions are satisfied.

The matching query is executed using **Cypher** through the Neo4j Java Driver, and the results are returned through the Spring Boot application to the Thymeleaf user interface.

## Application Flow

```text
User
  ↓
Home Page
  ↓
Available Donations
  ↓
Select "Find Matches"
  ↓
Spring Boot Controller
  ↓
Matching Service
  ↓
Graph Repository
  ↓
CognoDB / Cypher Query
  ↓
Matching Organizations
```
## Project Structure

```text
ReRoute/
├── src/
│   ├── main/
│   │   ├── java/com/harika/reroute/
│   │   │   ├── config/
│   │   │   │   └── CognoDbConfig.java
│   │   │   ├── controller/
│   │   │   │   └── DonationController.java
│   │   │   ├── model/
│   │   │   │   ├── Donation.java
│   │   │   │   └── OrganizationMatch.java
│   │   │   ├── repository/
│   │   │   │   └── GraphRepository.java
│   │   │   ├── seed/
│   │   │   │   └── DataSeeder.java
│   │   │   ├── service/
│   │   │   │   └── MatchingService.java
│   │   │   └── ReRouteApplication.java
│   │   │
│   │   └── resources/
│   │       ├── static/
│   │       │   └── style.css
│   │       ├── templates/
│   │       │   ├── index.html
│   │       │   ├── donations.html
│   │       │   └── matches.html
│   │       └── application.properties
│   │
│   └── test/
│
├── pom.xml
├── .gitignore
└── README.md
```

## Running the Application

### Prerequisites

Before running the project, make sure you have:

* Java 25 installed
* Maven installed, or use the included Maven Wrapper
* A CognoDB database instance and valid connection credentials

### Configure Environment Variables

Set the following environment variables with your CognoDB connection details:

```text
COGNODB_URI=your_database_uri
COGNODB_USERNAME=your_username
COGNODB_PASSWORD=your_password
```

The application reads these values from `application.properties`.

### Run the Application

Clone the repository:

```bash
git clone https://github.com/harika-kopperla/ReRoute.git
cd ReRoute
```

Run using the Maven Wrapper:

**Windows:**

```bash
.\mvnw.cmd spring-boot:run
```

**macOS/Linux:**

```bash
./mvnw spring-boot:run
```

Once the application starts, open:

```text
http://localhost:8080
```

The `DataSeeder` component automatically creates the sample graph data when the application starts.
## Graph Matching Query

ReRoute uses Cypher to find organizations that match a donation based on both its **food type** and **area**.

```cypher
MATCH (d:Donation {id: $donationId})
      -[:IS_TYPE]->(f:FoodType)
      <-[:NEEDS]-(o:Organization)

MATCH (d)-[:AVAILABLE_IN]->(a:Area)
MATCH (o)-[:LOCATED_IN]->(a)

RETURN
    o.name AS organizationName,
    o.capacity AS capacity,
    a.name AS area,
    f.name AS foodType
```

The query works as follows:

1. Finds the `Donation` node using the selected donation ID.
2. Traverses from the donation to its `FoodType`.
3. Finds organizations connected to that same food type through the `NEEDS` relationship.
4. Traverses from the donation to its `Area`.
5. Checks that the matched organization is also connected to that same area through `LOCATED_IN`.
6. Returns the organization's name, capacity, area, and required food type.

An organization is returned only when it matches **both** the donation's food type and location.

The query results are mapped to `OrganizationMatch` objects and returned to the application.

## Key Features

* Browse available food donations.
* Highlight donations with urgent expiry times.
* Find suitable recipient organizations.
* Match organizations based on food type and location.
* Display why an organization is a suitable match.
* Handle invalid donation IDs and cases where no matches are available.
* Automatically seed sample graph data when the application starts.
# ReRoute — Food Redistribution Matching System

## Screenshots

### Home Page

![ReRoute Home Page](screenshots/home.PNG)

### Available Donations

![Available Donations](screenshots/donations.PNG)

### Matching Organizations

![Matching Organizations](screenshots/matches.PNG)

### No Matches Found

![No matches](screenshots/nomatch.PNG)


## Future Improvements

ReRoute can be extended with additional graph relationships and matching criteria, such as:

* Transportation availability between donors and organizations.
* Organization capacity based on current demand.
* Donation quantity and organization requirements.
* Food expiry time as a matching priority.
* Distance-based matching between locations.
* Donation status tracking after a successful match.
* Donor and organization history.
* User authentication and dashboards.

These additional connections could be naturally represented in the graph and incorporated into more advanced matching queries.

## Conclusion

ReRoute demonstrates how a graph database can be used to solve a relationship-driven matching problem.

By modeling donors, donations, food types, areas, and organizations as connected nodes, the application can traverse these relationships to identify suitable recipients for available food donations.

The project combines **Spring Boot, Thymeleaf, Cypher, the Neo4j Java Driver, and CognoDB** to provide a simple end-to-end food redistribution matching system.
