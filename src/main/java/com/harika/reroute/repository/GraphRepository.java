package com.harika.reroute.repository;

import com.harika.reroute.model.Donation;
import com.harika.reroute.model.OrganizationMatch;
import org.neo4j.driver.Driver;
import org.neo4j.driver.Record;
import org.neo4j.driver.Result;
import org.neo4j.driver.Session;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class GraphRepository {

    private final Driver driver;

    public GraphRepository(Driver driver) {
        this.driver = driver;
    }

    public List<OrganizationMatch> findMatchingOrganizations(String donationId) {

        List<OrganizationMatch> organizations = new ArrayList<>();

        try (Session session = driver.session()) {

            Result result = session.run("""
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
                            """,
                    java.util.Map.of("donationId", donationId)
            );

            while (result.hasNext()) {

                Record record = result.next();

                OrganizationMatch match = new OrganizationMatch(
                        record.get("organizationName").asString(),
                        record.get("capacity").asInt(),
                        record.get("area").asString(),
                        record.get("foodType").asString()
                );

                organizations.add(match);
            }

        } catch (Exception e) {
            System.err.println(
                    "Error finding matching organizations: " + e.getMessage()
            );
        }

        return organizations;
    }
    public List<Donation> findAllDonations() {

        List<Donation> donations = new ArrayList<>();

        try (Session session = driver.session()) {

            Result result = session.run("""
                MATCH (d:Donation)-[:IS_TYPE]->(f:FoodType)
                MATCH (d)-[:AVAILABLE_IN]->(a:Area)

                RETURN
                    d.id AS id,
                    d.name AS name,
                    d.quantity AS quantity,
                    d.expiryHours AS expiryHours,
                    a.name AS area,
                    f.name AS foodType
                ORDER BY d.expiryHours ASC
                """);

            while (result.hasNext()) {

                Record record = result.next();

                Donation donation = new Donation(
                        record.get("id").asString(),
                        record.get("name").asString(),
                        record.get("quantity").asInt(),
                        record.get("expiryHours").asInt(),
                        record.get("area").asString(),
                        record.get("foodType").asString()
                );

                donations.add(donation);
            }

        } catch (Exception e) {
            System.err.println(
                    "Error finding donations: " + e.getMessage()
            );
        }

        return donations;
    }
}