public class PeakSurgeTariffPolicy implements TariffPricingPolicy {
    private FlatRateTariffPolicy traffic =  new FlatRateTariffPolicy();
    public double trafficCharge(ChargingSession sesion){
        double charge = traffic.trafficCharge(sesion);
        return charge * (sesion.isPeak_hour_flag() ? 1.5 : 0.8);
    }
}
