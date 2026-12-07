public class TraficPricer {
    private TariffPricingPolicy policy;
    public TraficPricer(TariffPricingPolicy policy) {
        this.policy = policy;
    }

    public void useTrafficCharger(TariffPricingPolicy pricingPolicy){
        this.policy = pricingPolicy;
    }
    public double charge(ChargingSession sesion){
        return policy.trafficCharge(sesion);
    }

}
