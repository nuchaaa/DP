class GreenCarbonOffsetDecorator implements SessionBillGenerator {
    SessionBillGenerator generator;
    GreenCarbonOffsetDecorator(SessionBillGenerator generator){
        this.generator = generator;
    }
    public Bill generated(ChargingSession session){
        Bill bill = generator.generated(session);
        bill.total += bill.total * 0.05;
        bill.receipt += "\nCertificate: GREEN-001";
        return bill;
    }
}