import java.text.DecimalFormat;
import java.util.Random;

public class Main {
    public static void main(String[] args) {

//        MyBag<Route> myBag = new MyBag<>();
        MyHashBag<Route> myBag = new MyHashBag<>();
        Navigator navigator = new NavigatorImpl(myBag);

        Random rand = new Random();

//        List<String> locations = List.of("Moscow", "Saint Petersburg", "Novosibirsk", "Yekaterinburg", "Kazan", "Krasnoyarsk",
//                "Nizhny Novgorod", "Chelyabinsk", "Ufa", "Samara", "Rostov-on-Don", "Krasnodar", "Omsk", "Voronezh", "Perm", "Volgograd",
//                "Saratov", "Tyumen", "Tolyatti", "Makhachkala", "Barnaul", "Izhevsk", "Khabarovsk", "Ulyanovsk", "Irkutsk", "Vladivostok",
//                "Yaroslavl", "Sevastopol", "Stavropol", "Tomsk", "Kemerovo", "Naberezhnye Chelny", "Orenburg", "Novokuznetsk", "Balashikha");
        MyList<String> locations = new MyList<>();
        locations.add("Moscow");
        locations.add("Saint Petersburg");
        locations.add("Novosibirsk");
        locations.add("Yekaterinburg");
        locations.add("Kazan");
        locations.add("Krasnoyarsk");
        locations.add("Nizhny Novgorod");
        locations.add("Chelyabinsk");
        locations.add("Ufa");
        locations.add("Samara");
        locations.add("Rostov-on-Don");
        locations.add("Krasnodar");
        locations.add("Omsk");
        locations.add("Voronezh");
        locations.add("Perm");
        locations.add("Volgograd");
        locations.add("Saratov");
        locations.add("Tyumen");
        locations.add("Tolyatti");
        locations.add("Makhachkala");
        locations.add("Barnaul");
        locations.add("Izhevsk");
        locations.add("Khabarovsk");
        locations.add("Ulyanovsk");
        locations.add("Irkutsk");
        locations.add("Vladivostok");
        locations.add("Yaroslavl");
        locations.add("Sevastopol");
        locations.add("Stavropol");
        locations.add("Tomsk");
        locations.add("Kemerovo");
        locations.add("Naberezhnye Chelny");
        locations.add("Orenburg");
        locations.add("Novokuznetsk");
        locations.add("Balashikha");

        for (int i = 0; i < 100; i++) {
            MyList<String> newLocation = new MyList<>();
            for (int j = 0; j < rand.nextInt(10); j++) {
                newLocation.add(locations.get(rand.nextInt(locations.size())));
            }
            navigator.addRoute(new Route("Route " + i, rand.nextDouble(50000), rand.nextInt(100), rand.nextBoolean(),
                    newLocation));
        }

        System.out.println("\nКол-во маршрутов навигатора после создания:");
        System.out.println(navigator.size());

        System.out.println("\nСуществует ли маршрут 3?");
        System.out.println(navigator.contains(navigator.getRoute("Route 3")));

        System.out.println("\nСуществует ли маршрут 250?");
        System.out.println(navigator.contains(navigator.getRoute("Route 250")));

        navigator.removeRoute("Route 1");

        System.out.println("\nКол-во маршрутов навигатора после удаления первого маршрута:");
        System.out.println(navigator.size());

        System.out.println("\nПоказать маршрут 6:");
        System.out.println(navigator.getRoute("Route 6"));

        System.out.println("\nПоказать маршрут 280");
        System.out.println(navigator.getRoute("Route 280"));

        System.out.println("\nПоказать маршрут 8:");
        System.out.println(navigator.getRoute("Route 8"));

        navigator.chooseRoute("Route 8");

        System.out.println("\nПоказать маршрут 8 после увеличения его популярности на 1:");
        System.out.println(navigator.getRoute("Route 8"));

        System.out.println("\nМаршруты от Красноярска до Кемерово:");
        System.out.println(navigator.formatRoutes(navigator.searchRoutes("Krasnoyarsk", "Kemerovo")));

        System.out.println("Маршруты от Нижнего Новгорода до Томска:");
        System.out.println(navigator.formatRoutes(navigator.searchRoutes("Nizhny Novgorod", "Tomsk")));

        System.out.println("Маршруты от Новосибирска до Оренбурга:");
        System.out.println(navigator.formatRoutes(navigator.searchRoutes("Novosibirsk", "Orenburg")));

        System.out.println("Маршруты от Челябинска до Ставрополя:");
        System.out.println(navigator.formatRoutes(navigator.searchRoutes("Chelyabinsk", "Stavropol")));

        System.out.println("Избранные маршруты, содержащие Екатеринбург:");
        System.out.println(navigator.formatRoutes(navigator.getFavoriteRoutes("Yekaterinburg")));

        System.out.println("Избранные маршруты, содержащие Набережные Челны:");
        System.out.println(navigator.formatRoutes(navigator.getFavoriteRoutes("Naberezhnye Chelny")));

        System.out.println("Избранные маршруты, содержащие Казань:");
        System.out.println(navigator.formatRoutes(navigator.getFavoriteRoutes("Kazan")));

        System.out.println("Первые три маршрута по популярности:");
        System.out.println(navigator.formatRoutes(navigator.getTop3Routes()));

    }
}