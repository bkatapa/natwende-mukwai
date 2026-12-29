package com.mweka.natwende.dashboard.action;

import java.util.Map;

import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.fasterxml.jackson.databind.ObjectMapper;

public class DataModelGenerator {
    private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();

    public String createPieChartModel(long allocatedBayCount, long bookedBayCount) {
        ObjectNode model = OBJECT_MAPPER.createObjectNode();
        model.put("type", "pie");

        ObjectNode data = model.putObject("data");
        data.putArray("labels").add("Booked").add("Available");
        ObjectNode dataset = data.putArray("datasets").addObject();
        dataset.putArray("data").add(bookedBayCount).add(allocatedBayCount - bookedBayCount);
        dataset.putArray("backgroundColor").add("#c4d5f2").add("#deefbd");

        ObjectNode options = model.putObject("options");
        ObjectNode plugins = options.putObject("plugins");
        plugins.putObject("title").put("display", true).put("text", "Bays [Booked vs Available]");
        plugins.putObject("legend").put("position", "left");
        return model.toString();
    }
    
    public String createHourlyBookingModel(Map<Integer, Integer> bookingCountPerHourMap) {
        ObjectNode model = OBJECT_MAPPER.createObjectNode();
        model.put("type", "bar");

        ObjectNode data = model.putObject("data");
        ArrayNode labels = data.putArray("labels");
        ObjectNode dataset = data.putArray("datasets").addObject();
        dataset.put("label", "Booking count");
        ArrayNode values = dataset.putArray("data");
        int maxBookingsPerHour = 0;
        if (bookingCountPerHourMap != null) {
            for (Map.Entry<Integer, Integer> entry : bookingCountPerHourMap.entrySet()) {
                int count = entry.getValue() == null ? 0 : entry.getValue();
                labels.add(String.valueOf(entry.getKey()));
                values.add(count);
                maxBookingsPerHour = Math.max(maxBookingsPerHour, count);
            }
        }

        dataset.put("backgroundColor", "#c4d5f2");

        ObjectNode options = model.putObject("options");
        options.putObject("scales").putObject("y")
                .put("beginAtZero", true)
                .put("max", maxBookingsPerHour + (maxBookingsPerHour * 0.10 < 5
                        ? 10
                        : maxBookingsPerHour * 0.10));
        options.putObject("plugins").putObject("legend").put("position", "top");
        return model.toString();
    }
}
