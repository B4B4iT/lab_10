import java.util.Comparator;

public class BusStopDistanceComparator implements Comparator<BusStop> {
    double baseLat;
    double baseLon;

    public BusStopDistanceComparator(double baseLat, double baseLon) {
        this.baseLat = baseLat;
        this.baseLon = baseLon;
    }

    @Override
    public int compare(BusStop o1, BusStop o2) {
        return (int) (dist(baseLat, baseLon, o1.lat, o1.lon) - dist(baseLat, baseLon, o2.lat, o2.lon));
    }

    double dist(double lat1, double lon1, double lat2, double lon2) {
        double R = 6371000; // metres
        double phi1 = Math.toRadians(lat1);
        double phi2 = Math.toRadians(lat2);
        double dphi = phi2-phi1;
        double dl = Math.toRadians(lon2-lon1);
        double a = Math.sin(dphi/2) * Math.sin(dphi/2) +
                Math.cos(phi1) * Math.cos(phi2) *
                        Math.sin(dl/2) * Math.sin(dl/2);
        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1-a));
        double d = R * c;
        return d;
    }

}
