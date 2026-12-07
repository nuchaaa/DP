public class FlatRateTariffPolicy implements TariffPricingPolicy{
    public double trafficCharge(ChargingSession sesion){
        return sesion.getKwh_consumed() * 1150;
    }
}
