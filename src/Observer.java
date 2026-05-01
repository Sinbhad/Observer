import java.util.ArrayList;

public class Observer {
    ArrayList<Newspaper> newspapers = new ArrayList<>();

    public void update(Newspaper newspaper) {
        this.newspapers.add(newspaper);
    }


}
