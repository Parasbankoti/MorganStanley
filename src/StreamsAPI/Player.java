package StreamsAPI;

public class Player {
    String name;

    @Override
    public String toString() {
        return
                "{ name='" + name + '\'' +
                ", score=" + score +
                ", country='" + country + '\'' +
                '}';
    }

    Integer score;
    String country;

    public Player(String name, Integer score, String country) {
        this.name = name;
        this.score = score;
        this.country = country;
    }


}
