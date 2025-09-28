import java.util.ArrayList;

public class LostAndFoundOffice {
    ArrayList<Object> things = new ArrayList<Object>();

    public void put(Object element) {
        things.add(element);
    }

    public boolean check(Object target) {
        if (things.isEmpty()) {
            return false;
        }

        if (target == null) {
            return false;
        }

        for (int i = 0; i < things.size(); i++) {
            Object currentThing = things.get(i);
            if (currentThing.equals(target)) {
                return true;
            }
        }

        return false;
    }
}
