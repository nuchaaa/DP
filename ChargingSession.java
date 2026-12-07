public class ChargingSession {
    String vehicle_ID;
    String  charger_type;
    double kwh_consumed;
    int  duration_in_minutes;
    boolean peak_hour_flag;
    String tier;
    public ChargingSession(String vehicle_ID, String charger_type, double kwh_consumed, int duration_in_minutes, String tier,boolean peak_hour_flag) {
        this.vehicle_ID = vehicle_ID;
        this.charger_type = charger_type;
        this.kwh_consumed = kwh_consumed;
        this.duration_in_minutes = duration_in_minutes;
        this.tier = tier;
        this.peak_hour_flag = peak_hour_flag;
    }
    public String getVehicle_ID() {
        return vehicle_ID;
    }
    public void setVehicle_ID(String vehicle_ID) {
        this.vehicle_ID = vehicle_ID;
    }
    public String getCharger_type() {
        return charger_type;
    }
    public void setCharger_type(String charger_type) {
        this.charger_type = charger_type;
    }
    public double getKwh_consumed() {
        return kwh_consumed;
    }
    public void setKwh_consumed(double kwh_consumed) {
        this.kwh_consumed = kwh_consumed;
    }
    public int getDuration_in_minutes() {
        return duration_in_minutes;
    }
    public void setDuration_in_minutes(int duration_in_minutes) {
        this.duration_in_minutes = duration_in_minutes;
    }
    public boolean isPeak_hour_flag() {
        return peak_hour_flag;
    }
    public void setPeak_hour_flag(boolean peak_hour_flag) {
        this.peak_hour_flag = peak_hour_flag;
    }
    public String getTier() {
        return tier;
    }
    public void setTier(String tier) {
        this.tier = tier;
    }

    @Override
    public String toString() {
        return "ChargingSession{" + "vehicle_ID='" + vehicle_ID + '\'' + ", charger_type='" + charger_type + '\'' + ", kwh_consumed=" + kwh_consumed + ", duration_in_minutes=" + duration_in_minutes + ", peak_hour_flag=" + peak_hour_flag + ", tier='" + tier + '\'' + '}';
    }
}
