import java.util.List;

public class PipeChargerLog implements ChargerTelemetryReader {
    private ChargingSession chargingSession;
    @Override
    public ChargingSession read(List<String> message) throws InvalidTelemetryException {
        if(message==null || message.isEmpty() || message.get(0)==null){
            throw new InvalidTelemetryException("Invalid Telemetry Data");
        }
        String[] parts = message.get(0).trim().split("\\|");
        if(parts.length<6){
            throw new InvalidTelemetryException("Invalid Telemetry Data");
        }
        double kWhConsumed;
        int durationMinutes;
        String vehicleId = parts[0].trim();
        String chargerType = parts[1].trim();
        String tier = parts[5].trim();
        boolean peakHour = "PEAK".equals(parts[4].trim());
        try{
            kWhConsumed = Double.parseDouble(parts[2].trim());
            durationMinutes = Integer.parseInt(parts[3].trim());
        }
        catch(NumberFormatException e){
            throw new InvalidTelemetryException("Invalid Telemetry Data");
        }
        if(!Double.isFinite(kWhConsumed) || kWhConsumed < 0 || durationMinutes<0){
            throw new InvalidTelemetryException("Invalid Telemetry Data");
        }
        return new ChargingSession(vehicleId, chargerType, kWhConsumed, durationMinutes, tier, peakHour);
    }
}
