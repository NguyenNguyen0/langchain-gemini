package main.langchaingemini.tool;

import dev.langchain4j.agent.tool.P;
import dev.langchain4j.agent.tool.Tool;
import dev.langchain4j.agent.tool.ToolSpecification;
import dev.langchain4j.agent.tool.ToolSpecifications;
import io.micrometer.observation.annotation.Observed;
import org.springframework.stereotype.Component;

import java.time.LocalTime;
import java.util.List;

@Component
public class GeminiTools {
    @Tool("Tool get current time")
    @Observed
    public String currentTime() {
        return LocalTime.now().toString();
    }

    @Tool("Tool get all rooms in Aurora hotel.")
    @Observed
    public List<Room> getAllRooms() {
        return List.of(
                new Room(1L, "Deluxe Suite", "DS001", 2, 1, 45.5, true, 3, "Available", "Luxurious suite with ocean view"),
                new Room(2L, "Standard Room", "SR002", 2, 0, 25.0, false, 1, "Occupied", "Comfortable standard room"),
                new Room(3L, "Family Room", "FR003", 4, 2, 60.0, true, 2, "Available", "Spacious room perfect for families"),
                new Room(4L, "Presidential Suite", "PS004", 6, 3, 120.0, true, 5, "Maintenance", "Top-floor presidential suite"),
                new Room(5L, "Economy Room", "ER005", 1, 0, 18.0, false, 1, "Available", "Budget-friendly single room")
        );
    }

    @Tool("Tool get room information by room's code")
    @Observed
    public Room getRoomByCode(@P(value = "Room code", required = true) String code) {
        return List.of(
                        new Room(1L, "Deluxe Suite", "DS001", 2, 1, 45.5, true, 3, "Available", "Luxurious suite with ocean view"),
                        new Room(2L, "Standard Room", "SR002", 2, 0, 25.0, false, 1, "Occupied", "Comfortable standard room"),
                        new Room(3L, "Family Room", "FR003", 4, 2, 60.0, true, 2, "Available", "Spacious room perfect for families"),
                        new Room(4L, "Presidential Suite", "PS004", 6, 3, 120.0, true, 5, "Maintenance", "Top-floor presidential suite"),
                        new Room(5L, "Economy Room", "ER005", 1, 0, 18.0, false, 1, "Available", "Budget-friendly single room")
                ).stream()
                .filter(room -> room.code().equals(code))
                .findFirst()
                .orElse(null);
    }

    public record Room(
            Long id,
            String name,
            String code,
            Integer capacityAdults,
            Integer capacityChildren,
            Double sizeM2,
            Boolean refundable,
            Integer floor,
            String status,
            String description
    ) {
    }
}
