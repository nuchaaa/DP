public class IdleOverstayFeeDecorator implements  SessionBillGenerator{
    SessionBillGenerator sessionBillGenerator;
    public IdleOverstayFeeDecorator(SessionBillGenerator sessionBillGenerator) {
        this.sessionBillGenerator = sessionBillGenerator;
    }
    public Bill generated(ChargingSession session){
        Bill bill = sessionBillGenerator.generated(session);
        if(session.getDuration_in_minutes()>60){
            bill.receipt+="\n parking fee is 1000";
            bill.total+=1000;
        }
        return bill;
    }
}