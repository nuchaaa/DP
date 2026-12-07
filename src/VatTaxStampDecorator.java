class VatTaxStampDecorator implements SessionBillGenerator {
    SessionBillGenerator generator;
    VatTaxStampDecorator(SessionBillGenerator generator){
        this.generator = generator;
    }
    public Bill generated(ChargingSession session){
        Bill bill = generator.generated(session);
        double vat = bill.total * 0.12;
        bill.total += vat;
        bill.receipt += "\nVAT: " + vat;
        return bill;
    }
}