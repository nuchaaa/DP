public class FleetTierTariffPolicy implements TariffPricingPolicy{
    private FlatRateTariffPolicy traffic =  new FlatRateTariffPolicy();
    private static final double GOLDEN_RATE = 0.90;
    private static final double PLATINUM_RATE = 0.80;

    public double trafficCharge(ChargingSession sesion){
        double charge = traffic.trafficCharge(sesion);
        if (!"FAST-DC".equals(sesion.getCharger_type())) {
            return charge;
        }
        if("GOLD".equals(sesion.getTier())){
            return charge * GOLDEN_RATE;
        }
        if("PLATINUM".equals(sesion.getTier())){
            return charge * PLATINUM_RATE;
        }
        return charge;
    }
}
