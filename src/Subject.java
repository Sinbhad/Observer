import java.util.ArrayList;

public class Subject {
    ArrayList<Observer> observers = new ArrayList<>();
    ArrayList<Observer> brokeObservers = new ArrayList<>();


    public void registerObserver(Observer observer) {
        if(observer.getClass() == FreeUser.class){
            brokeObservers.add(observer);
        }else{
            observers.add(observer);
        }
    }

    public void unregisterObserver(Observer observer) {
        observers.remove(observer);
    }

    public void notifyObservers(Newspaper newspaper) {
        if(newspaper.getTarget() == 1){
            for (Observer observer : observers) {
                observer.update(newspaper);
            }
        }else{
            for (Observer observer : brokeObservers) {
                observer.update(newspaper);
            }
        }
    }
}
