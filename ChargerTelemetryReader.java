import java.util.List;

public interface ChargerTelemetryReader {
    ChargingSession read(List<String> message) throws InvalidTelemetryException;
}
