public class BasicSessionBillGenerator implements SessionBillGenerator{

    private final TraficPricer pricer;
    public BasicSessionBillGenerator(TraficPricer pricer){
        this.pricer = pricer;
    }

    public Bill generated(ChargingSession bill){
        return new Bill(pricer.charge(bill), bill.getVehicle_ID());
    }

}