public class BasicSessionBillGenerator implements SessionBillGenerator{

    TraficPricer pricer;
    public BasicSessionBillGenerator(){
        this.pricer = pricer;
    }

    public Bill generated(ChargingSession bill){
        return new Bill(pricer.charge(bill), bill.vehicleId);
    }

}