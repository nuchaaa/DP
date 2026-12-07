public class FlatRateTariffPolicy implements TariffPricingPolicy{
    public double trafficCharge(ChargingSession sesion){
        return ChargingSession.kWh * 1150;
    }
}
