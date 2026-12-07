import java.util.List;
import java.util.Locale;

public class Main {
    public static void main(String[] args) {
        ChargingSession peak = new PipeChargerLog().read(
                List.of("VH-4092|FAST-DC|42.5|75|PEAK|GOLD"));
        ChargingSession fleet = new KeyValueCharger().read(List.of(
                "VEHICLE=VH-4093", "TYPE=FAST-DC", "KWH=18.0",
                "MINS=75", "PEAK=OFF", "TIER=GOLD"));

        TraficPricer pricer = new TraficPricer(new PeakSurgeTariffPolicy());
        SessionBillGenerator energyBill = new BasicSessionBillGenerator(pricer);
        SessionBillGenerator peakBill = new VatTaxStampDecorator(
                new GreenCarbonOffsetDecorator(energyBill));
        show("Peak + Green + VAT", new ChargerAccessProxy(peakBill, 100000, "ONLINE"), peak);

        pricer.useTrafficCharger(new FleetTierTariffPolicy());
        SessionBillGenerator fleetBill = new IdleOverstayFeeDecorator(energyBill);
        show("Fleet + parking", new ChargerAccessProxy(fleetBill, 100000, "ONLINE"), fleet);
        show("Insufficient balance", new ChargerAccessProxy(fleetBill, 50, "ONLINE"), fleet);
        show("Offline charger", new ChargerAccessProxy(fleetBill, 100000, "OFFLINE"), fleet);
    }

    private static void show(String scenario, SessionBillGenerator generator,
                             ChargingSession session) {
        Bill bill = generator.generated(session);
        System.out.println(scenario);
        System.out.println(bill.receipt);
        System.out.printf(Locale.ROOT, "Total: %.2f%n%n", bill.total);
    }
}
