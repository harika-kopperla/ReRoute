package com.harika.reroute.seed;

import org.neo4j.driver.Driver;
import org.neo4j.driver.Session;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataSeeder implements CommandLineRunner {

    private final Driver driver;

    public DataSeeder(Driver driver) {
        this.driver = driver;
    }

    @Override
    public void run(String... args) {

        try (Session session = driver.session()) {

            session.run("""
                    MERGE (:Area {name: 'Banjara Hills'})
                    MERGE (:Area {name: 'Jubilee Hills'})
                    MERGE (:Area {name: 'Madhapur'})
                    MERGE (:Area {name: 'Kukatpally'})
                    MERGE (:Area {name: 'Gachibowli'})
                    """);

            System.out.println("Areas seeded successfully!");

            session.run("""
                    MERGE (:FoodType {name: 'Cooked Vegetarian'})
                    MERGE (:FoodType {name: 'Cooked Non-Vegetarian'})
                    MERGE (:FoodType {name: 'Bakery Items'})
                    MERGE (:FoodType {name: 'Packaged Food'})
                    MERGE (:FoodType {name: 'Fresh Produce'})
                    """);

            System.out.println("Food types seeded successfully!");
            session.run("""
        MERGE (:Organization {
            name: 'Hope Shelter',
            capacity: 100,
            contact: '9876543210'
        })

        MERGE (:Organization {
            name: 'Food For All',
            capacity: 150,
            contact: '9876543211'
        })

        MERGE (:Organization {
            name: 'Community Kitchen',
            capacity: 80,
            contact: '9876543212'
        })

        MERGE (:Organization {
            name: 'Helping Hands NGO',
            capacity: 120,
            contact: '9876543213'
        })

        MERGE (:Organization {
            name: 'Care Foundation',
            capacity: 60,
            contact: '9876543214'
        })
        """);

            System.out.println("Organizations seeded successfully!");
            session.run("""
        MATCH (o:Organization {name: 'Hope Shelter'})
        MATCH (a:Area {name: 'Banjara Hills'})
        MERGE (o)-[:LOCATED_IN]->(a)

        MATCH (f:FoodType {name: 'Cooked Vegetarian'})
        MERGE (o)-[:NEEDS]->(f)
        """);

            session.run("""
        MATCH (o:Organization {name: 'Food For All'})
        MATCH (a:Area {name: 'Madhapur'})
        MERGE (o)-[:LOCATED_IN]->(a)

        MATCH (f:FoodType {name: 'Cooked Vegetarian'})
        MERGE (o)-[:NEEDS]->(f)

        MATCH (f:FoodType {name: 'Fresh Produce'})
        MERGE (o)-[:NEEDS]->(f)
        """);

            session.run("""
        MATCH (o:Organization {name: 'Community Kitchen'})
        MATCH (a:Area {name: 'Jubilee Hills'})
        MERGE (o)-[:LOCATED_IN]->(a)

        MATCH (f:FoodType {name: 'Bakery Items'})
        MERGE (o)-[:NEEDS]->(f)

        MATCH (f:FoodType {name: 'Packaged Food'})
        MERGE (o)-[:NEEDS]->(f)
        """);

            session.run("""
        MATCH (o:Organization {name: 'Helping Hands NGO'})
        MATCH (a:Area {name: 'Kukatpally'})
        MERGE (o)-[:LOCATED_IN]->(a)

        MATCH (f:FoodType {name: 'Cooked Non-Vegetarian'})
        MERGE (o)-[:NEEDS]->(f)

        MATCH (f:FoodType {name: 'Packaged Food'})
        MERGE (o)-[:NEEDS]->(f)
        """);

            session.run("""
        MATCH (o:Organization {name: 'Care Foundation'})
        MATCH (a:Area {name: 'Gachibowli'})
        MERGE (o)-[:LOCATED_IN]->(a)

        MATCH (f:FoodType {name: 'Fresh Produce'})
        MERGE (o)-[:NEEDS]->(f)

        MATCH (f:FoodType {name: 'Cooked Vegetarian'})
        MERGE (o)-[:NEEDS]->(f)
        """);

            System.out.println("Organization relationships created successfully!");

            session.run("""
        MERGE (:Donor {
            name: 'Paradise Restaurant',
            type: 'Restaurant',
            contact: '9000000001'
        })

        MERGE (:Donor {
            name: 'Green Leaf Hotel',
            type: 'Hotel',
            contact: '9000000002'
        })

        MERGE (:Donor {
            name: 'Sweet Crust Bakery',
            type: 'Bakery',
            contact: '9000000003'
        })

        MERGE (:Donor {
            name: 'Fresh Mart',
            type: 'Supermarket',
            contact: '9000000004'
        })

        MERGE (:Donor {
            name: 'Celebration Events',
            type: 'Event Organizer',
            contact: '9000000005'
        })
        """);

            System.out.println("Donors seeded successfully!");
            session.run("""
        MERGE (:Donation {
            id: 'D001',
            name: 'Vegetarian Meal Boxes',
            quantity: 50,
            expiryHours: 4
        })

        MERGE (:Donation {
            id: 'D002',
            name: 'Fresh Vegetables',
            quantity: 30,
            expiryHours: 12
        })

        MERGE (:Donation {
            id: 'D003',
            name: 'Bakery Items',
            quantity: 40,
            expiryHours: 8
        })

        MERGE (:Donation {
            id: 'D004',
            name: 'Chicken Meal Boxes',
            quantity: 60,
            expiryHours: 3
        })

        MERGE (:Donation {
            id: 'D005',
            name: 'Packaged Food Kits',
            quantity: 100,
            expiryHours: 72
        })

        MERGE (:Donation {
            id: 'D006',
            name: 'Vegetarian Rice Meals',
            quantity: 75,
            expiryHours: 5
        })

        MERGE (:Donation {
            id: 'D007',
            name: 'Bread and Pastries',
            quantity: 35,
            expiryHours: 10
        })

        MERGE (:Donation {
            id: 'D008',
            name: 'Fresh Fruits',
            quantity: 45,
            expiryHours: 18
        })
        """);

            System.out.println("Donations seeded successfully!");
            // D001
            session.run("""
        MATCH (d:Donor {name: 'Paradise Restaurant'})
        MATCH (donation:Donation {id: 'D001'})
        MATCH (food:FoodType {name: 'Cooked Vegetarian'})
        MATCH (area:Area {name: 'Banjara Hills'})

        MERGE (d)-[:HAS_DONATION]->(donation)
        MERGE (donation)-[:IS_TYPE]->(food)
        MERGE (donation)-[:AVAILABLE_IN]->(area)
        """);

// D002
            session.run("""
        MATCH (d:Donor {name: 'Fresh Mart'})
        MATCH (donation:Donation {id: 'D002'})
        MATCH (food:FoodType {name: 'Fresh Produce'})
        MATCH (area:Area {name: 'Madhapur'})

        MERGE (d)-[:HAS_DONATION]->(donation)
        MERGE (donation)-[:IS_TYPE]->(food)
        MERGE (donation)-[:AVAILABLE_IN]->(area)
        """);

// D003
            session.run("""
        MATCH (d:Donor {name: 'Sweet Crust Bakery'})
        MATCH (donation:Donation {id: 'D003'})
        MATCH (food:FoodType {name: 'Bakery Items'})
        MATCH (area:Area {name: 'Jubilee Hills'})

        MERGE (d)-[:HAS_DONATION]->(donation)
        MERGE (donation)-[:IS_TYPE]->(food)
        MERGE (donation)-[:AVAILABLE_IN]->(area)
        """);

// D004
            session.run("""
        MATCH (d:Donor {name: 'Green Leaf Hotel'})
        MATCH (donation:Donation {id: 'D004'})
        MATCH (food:FoodType {name: 'Cooked Non-Vegetarian'})
        MATCH (area:Area {name: 'Kukatpally'})

        MERGE (d)-[:HAS_DONATION]->(donation)
        MERGE (donation)-[:IS_TYPE]->(food)
        MERGE (donation)-[:AVAILABLE_IN]->(area)
        """);

// D005
            session.run("""
        MATCH (d:Donor {name: 'Fresh Mart'})
        MATCH (donation:Donation {id: 'D005'})
        MATCH (food:FoodType {name: 'Packaged Food'})
        MATCH (area:Area {name: 'Gachibowli'})

        MERGE (d)-[:HAS_DONATION]->(donation)
        MERGE (donation)-[:IS_TYPE]->(food)
        MERGE (donation)-[:AVAILABLE_IN]->(area)
        """);

// D006
            session.run("""
        MATCH (d:Donor {name: 'Celebration Events'})
        MATCH (donation:Donation {id: 'D006'})
        MATCH (food:FoodType {name: 'Cooked Vegetarian'})
        MATCH (area:Area {name: 'Banjara Hills'})

        MERGE (d)-[:HAS_DONATION]->(donation)
        MERGE (donation)-[:IS_TYPE]->(food)
        MERGE (donation)-[:AVAILABLE_IN]->(area)
        """);

// D007
            session.run("""
        MATCH (d:Donor {name: 'Sweet Crust Bakery'})
        MATCH (donation:Donation {id: 'D007'})
        MATCH (food:FoodType {name: 'Bakery Items'})
        MATCH (area:Area {name: 'Madhapur'})

        MERGE (d)-[:HAS_DONATION]->(donation)
        MERGE (donation)-[:IS_TYPE]->(food)
        MERGE (donation)-[:AVAILABLE_IN]->(area)
        """);

// D008
            session.run("""
        MATCH (d:Donor {name: 'Fresh Mart'})
        MATCH (donation:Donation {id: 'D008'})
        MATCH (food:FoodType {name: 'Fresh Produce'})
        MATCH (area:Area {name: 'Gachibowli'})

        MERGE (d)-[:HAS_DONATION]->(donation)
        MERGE (donation)-[:IS_TYPE]->(food)
        MERGE (donation)-[:AVAILABLE_IN]->(area)
        """);

            System.out.println("Donation relationships created successfully!");

        } catch (Exception e) {
            System.err.println("Error seeding data:");
            e.printStackTrace();
        }
    }
}