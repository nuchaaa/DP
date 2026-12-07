import java.util.List;
import java.util.*;

public class KeyValueCharger implements ChargerTelemetryReader {
    ChargingSession chargingSession;
    @Override
    public ChargingSession read(List<String> message) throws  InvalidTelemetryException {
        if(message.isEmpty() || message == null){
            throw new InvalidTelemetryException("Invalid Telemetry Data");
        }
        Map<String, String> values = new HashMap<>();
        for (String line : message) {
            if (line == null) {
                continue;
            }
            String cleaned = line.trim().replace("\"", "");
            int eqIndex = cleaned.indexOf('=');
            if (eqIndex <= 0) {
                continue;
            }
            String key = cleaned.substring(0, eqIndex).trim();
            String val = cleaned.substring(eqIndex + 1).trim();
            values.put(key, val);
        }
        String vehicleId = values.get("VEHICLE");
        String chargerType = values.get("TYPE");
        String kwhRaw = values.get("KWH");
        String minsRaw = values.get("MINS");
        String peakRaw = values.get("PEAK");
        String tier = values.get("TIER");
        if (vehicleId == null || chargerType == null || kwhRaw == null || minsRaw == null || tier == null) {
            throw new InvalidTelemetryException("Missing required telemetry fields");
        }
        boolean peakHour = "PEAK".equalsIgnoreCase(peakRaw);
        double kWhConsumed;
        int durationMinutes;
        try {
            kWhConsumed = Double.parseDouble(kwhRaw);
            durationMinutes = Integer.parseInt(minsRaw);
        } catch (NumberFormatException e) {
            throw new InvalidTelemetryException("Invalid numeric telemetry value", e);
        }

        if (kWhConsumed < 0 || durationMinutes < 0) {
            throw new InvalidTelemetryException("Energy or duration cannot be negative");
        }
        return new ChargingSession(vehicleId, chargerType, kWhConsumed, durationMinutes, tier, peakHour);
    }
}
