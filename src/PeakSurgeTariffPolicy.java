public class PeakSurgeTariffPolicy implements TariffPricingPolicy {
    private FlatRateTariffPolicy traffic =  new FlatRateTariffPolicy();
    public double trafficCharge(ChargingSession sesion){
        double charge = traffic.trafficCharge(sesion);
        if(sesion.flag){
            return charge * 0.8;
        }
        else{
            return charge;
        }
    }
}
