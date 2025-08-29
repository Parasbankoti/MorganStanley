package StreamsAPI;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class PlayerMain {
    public static void main(String[] args) {
        Player p1 = new Player("paras",403,"India");
        Player p2 = new Player("paras",12,"asdwd");
        Player p4 = new Player("rahul",3221,"aaaada");
        Player p3 = new Player("hero",43,"zzzz");

        List<Player> list = new ArrayList<>(Arrays.asList(p1,p2,p3,p4));

        List<Player> sortedList = list.stream().sorted((e1,e2)->e1.name.toLowerCase().compareTo(e2.name.toLowerCase())).toList();
        System.out.println(sortedList);


        // Using stream sorting, sorted re writes all before elements
        List<Player> sortOnAllBasis = list.stream().sorted((e1,e2)->e1.name.compareTo(e2.name))
                .sorted((e1,e2)->e1.score.compareTo(e2.score)).sorted((e1,e2)->e1.country.compareTo(e2.country)).toList();

        System.out.println(sortOnAllBasis);


        List<Player> properChainingSorting = list.stream().sorted(Comparator.comparing((Player p) ->p.name)
                .thenComparing(p->p.score).thenComparing(p->p.country)).toList();
        System.out.println(properChainingSorting);
    }
}
