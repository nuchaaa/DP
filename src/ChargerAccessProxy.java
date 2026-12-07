class ChargerAccessProxy implements SessionBillGenerator {
    SessionBillGenerator generator;
    double balance;
    String status;
    ChargerAccessProxy(SessionBillGenerator generator, double balance, String status){
        this.generator = generator;
        this.balance = balance;
        this.status = status;
    }
    public Bill generated(ChargingSession session){
        if(status.equals("OFFLINE")){
            return new Bill(0, "charger offline");
        }
        Bill bill = generator.generated(session);
        if(balance < bill.total){
            return new Bill(0, "not enough money");
        }
        return bill;
    }
}