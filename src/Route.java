import java.util.Objects;

public class Route {

    private String id;

    private double distance;

    private int popularity;

    private boolean isFavorite;

    private MyList<String> locationPoints;

    public Route(String id, double distance, int popularity, boolean isFavorite, MyList<String> locationPoints) {
        this.id = id;
        this.distance = distance;
        this.popularity = popularity;
        this.isFavorite = isFavorite;
        this.locationPoints = locationPoints;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public double getDistance() {
        return distance;
    }

    public void setDistance(double distance) {
        this.distance = distance;
    }

    public int getPopularity() {
        return popularity;
    }

    public void setPopularity(int popularity) {
        this.popularity = popularity;
    }

    public boolean isFavorite() {
        return isFavorite;
    }

    public void setFavorite(boolean favorite) {
        isFavorite = favorite;
    }

    public MyList<String> getLocationPoints() {
        return locationPoints;
    }

    public void setLocationPoints(MyList<String> locationPoints) {
        this.locationPoints = locationPoints;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Route)) return false;
        Route route = (Route) o;
        return Double.compare(route.distance, distance) == 0 &&
//                popularity == route.popularity &&
//                isFavorite == route.isFavorite &&
//                Objects.equals(id, route.id) &&
                Objects.equals(locationPoints.get(0), route.locationPoints.get(0)) &&
                Objects.equals(locationPoints.get(locationPoints.size() - 1), route.locationPoints.get(route.locationPoints.size() - 1));
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, distance, popularity, isFavorite, locationPoints);
    }

    @Override
    public String toString() {
        return "Route{" +
                "id='" + id + '\'' +
                ", distance=" + distance +
                ", popularity=" + popularity +
                ", isFavorite=" + isFavorite +
                ", locationPoints=" + locationPoints +
                "}";
    }
}
