//public class NavigatorImpl implements Navigator {
//
//    private MyBag<Route> routes;
//
//    public NavigatorImpl(MyBag<Route> routes) {
//        this.routes = routes;
//    }
//
//    @Override
//    public void addRoute(Route route) {
//        if (route.getLocationPoints().isEmpty()) {
//            return;
//        }
//
//        for (Route r : routes) {
//            if (!r.getLocationPoints().isEmpty() &&
//                    r.getLocationPoints().get(0).equals(route.getLocationPoints().get(0)) &&
//                    r.getLocationPoints().get(r.getLocationPoints().size() - 1).equals(route.getLocationPoints()
//                            .get(route.getLocationPoints().size() - 1)) && r.getDistance() == route.getDistance()) {
//                return;
//            }
//        }
//        routes.add(route);
//    }
//
//
//    @Override
//    public void removeRoute(String routeId) {
//        MyBag<Route> tempBag = new MyBag<>();
//        for (Route route : routes) {
//            if (!route.getId().equals(routeId)) {
//                tempBag.add(route);
//            }
//        }
//        routes = tempBag;
//    }
//
//    @Override
//    public boolean contains(Route route) {
//        return routes.contains(route);
//    }
//
//    @Override
//    public int size() {
//        return routes.size();
//    }
//
//    @Override
//    public Route getRoute(String routeId) {
//        for (Route route : routes) {
//            if (route.getId().equals(routeId)) {
//                return route;
//            }
//        }
//        return null;
//    }
//
//    @Override
//    public void chooseRoute(String routeId) {
//        Route route = getRoute(routeId);
//        if (route != null) {
//            route.setPopularity(route.getPopularity() + 1);
//        }
//    }
//
//    @Override
//    public String formatRoutes(Iterable<Route> routes) {
//        StringBuilder sb = new StringBuilder();
//        for (Route route : routes) {
//            sb.append(route.toString()).append("\n");
//        }
//        if (sb.isEmpty()) {
//            return routes.toString();
//        }
//        return sb.toString();
//    }
//
//    @Override
//    public Iterable<Route> searchRoutes(String startPoint, String endPoint) {
//        MyList<Route> result = new MyList<>();
//
//        for (Route route : routes) {
//            MyList<String> points = route.getLocationPoints();
//
//            if (points.contains(startPoint) && points.contains(endPoint)) {
//                int startIndex = points.indexOf(startPoint);
//                int endIndex = points.indexOf(endPoint);
//                if (startIndex < endIndex) {
//                    result.add(route);
//                }
//            }
//        }
//
//        result.sort((Route r1, Route r2) -> {
//            if (r1.isFavorite() && !r2.isFavorite()) {
//                return -1;
//            } else if (!r1.isFavorite() && r2.isFavorite()) {
//                return 1;
//            }
//
//            int sortingDistance = Integer.compare(r1.getLocationPoints().size(), r2.getLocationPoints().size());
//            if (sortingDistance != 0) {
//                return sortingDistance;
//            }
//
//            return Integer.compare(r2.getPopularity(), r1.getPopularity());
//        });
//
//        return result;
//    }
//
//
//    @Override
//    public Iterable<Route> getFavoriteRoutes(String destinationPoint) {
//        MyList<Route> result = new MyList<>();
//
//        for (Route route : routes) {
//            if (route.isFavorite() && route.getLocationPoints().contains(destinationPoint) &&
//                    !route.getLocationPoints().get(0).equals(destinationPoint)) {
//                result.add(route);
//            }
//        }
//
//        result.sort((r1, r2) -> {
//            int distanceComparison = Double.compare(r1.getDistance(), r2.getDistance());
//            if (distanceComparison != 0) {
//                return distanceComparison;
//            }
//
//            return Integer.compare(r2.getPopularity(), r1.getPopularity());
//        });
//
//        return result;
//    }
//
//    @Override
//    public Iterable<Route> getTop3Routes() {
//        MyList<Route> result = new MyList<>();
//
//        for (Route route : routes) {
//            result.add(route);
//        }
//
//        result.sort((r1, r2) -> {
//            int popularityComparison = Integer.compare(r2.getPopularity(), r1.getPopularity());
//            if (popularityComparison != 0) {
//                return popularityComparison;
//            }
//
//            int distanceComparison = Double.compare(r1.getDistance(), r2.getDistance());
//            if (distanceComparison != 0) {
//                return distanceComparison;
//            }
//
//            return Integer.compare(r1.getLocationPoints().size(), r2.getLocationPoints().size());
//        });
//
//        return result.size() > 3 ? result.subList(0, 3) : result;
//    }
//}

    public class NavigatorImpl implements Navigator {
        private MyHashBag<Route> routes;

        public NavigatorImpl(MyHashBag<Route> routes) {
            this.routes = routes;
        }

        @Override
        public void addRoute(Route route) {
            if (route.getLocationPoints().isEmpty()) {
                return;
            }

            for (Route r : routes) {
                if (!r.getLocationPoints().isEmpty() &&
                        r.getLocationPoints().get(0).equals(route.getLocationPoints().get(0)) &&
                        r.getLocationPoints().get(r.getLocationPoints().size() - 1).equals(route.getLocationPoints().get(route.getLocationPoints().size() - 1)) &&
                        r.getDistance() == route.getDistance()) {
                    return;
                }
            }
            routes.add(route);
        }


        @Override
        public void removeRoute(String routeId) {
            Route routeToRemove = null;

            for (Route route : routes) {
                if (route.getId().equals(routeId)) {
                    routeToRemove = route;
                    break;
                }
            }
                routes.remove(routeToRemove);
        }


        @Override
        public boolean contains(Route route) {
            return routes.contains(route);
        }

        @Override
        public int size() {
            return routes.size();
        }

        @Override
        public Route getRoute(String routeId) {
            for (Route route : routes) {
                if (route.getId().equals(routeId)) {
                    return route;
                }
            }
            return null;
        }

        @Override
        public void chooseRoute(String routeId) {
            Route route = getRoute(routeId);
            if (route != null) {
                route.setPopularity(route.getPopularity() + 1);
            }
        }

        @Override
        public String formatRoutes(Iterable<Route> routes) {
            StringBuilder sb = new StringBuilder();
            for (Route route : routes) {
                sb.append(route.toString()).append("\n");
            }
            if (sb.isEmpty()) {
                return routes.toString();
            }
            return sb.toString();
        }

        @Override
        public Iterable<Route> searchRoutes(String startPoint, String endPoint) {
            MyList<Route> result = new MyList<>();

            for (Route route : routes) {
                MyList<String> points = route.getLocationPoints();

                if (points.contains(startPoint) && points.contains(endPoint)) {
                    int startIndex = points.indexOf(startPoint);
                    int endIndex = points.indexOf(endPoint);
                    if (startIndex < endIndex) {
                        result.add(route);
                    }
                }
            }

            result.sort((r1, r2) -> {
                if (r1.isFavorite() && !r2.isFavorite()) {
                    return -1;
                } else if (!r1.isFavorite() && r2.isFavorite()) {
                    return 1;
                }

    //            int sortingDistance = Double.compare(r1.getDistance(), r2.getDistance());
                int sortingDistance = Integer.compare(r1.getLocationPoints().size(), r2.getLocationPoints().size());
                if (sortingDistance != 0) {
                    return sortingDistance;
                }

                return Integer.compare(r2.getPopularity(), r1.getPopularity());
            });
            return result;
        }

        @Override
        public Iterable<Route> getFavoriteRoutes(String destinationPoint) {
            MyList<Route> result = new MyList<>();

            for (Route route : routes) {
                if (route.isFavorite() && route.getLocationPoints().contains(destinationPoint) &&
                        !route.getLocationPoints().get(0).equals(destinationPoint)) {
                    result.add(route);
                }
            }

            result.sort((r1, r2) -> {
                int distanceComparison = Double.compare(r1.getDistance(), r2.getDistance());
                if (distanceComparison != 0) {
                    return distanceComparison;
                }

                return Integer.compare(r2.getPopularity(), r1.getPopularity());
            });

            return result;
        }

        @Override
        public Iterable<Route> getTop3Routes() {
            MyList<Route> result = new MyList<>();

            for (Route route : routes) {
                result.add(route);
            }

            result.sort((r1, r2) -> {
                int popularityComparison = Integer.compare(r2.getPopularity(), r1.getPopularity());
                if (popularityComparison != 0) {
                    return popularityComparison;
                }

                int distanceComparison = Double.compare(r1.getDistance(), r2.getDistance());
                if (distanceComparison != 0) {
                    return distanceComparison;
                }

                return Integer.compare(r1.getLocationPoints().size(), r2.getLocationPoints().size());
            });

            return result.size() > 3 ? result.subList(0, 3) : result;
        }
    }

