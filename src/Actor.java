import java.lang.foreign.StructLayout;
import java.util.Objects;

public class Actor {
    String firstName;
    String lastName;

    public Actor(String firstName, String lastName){
        this.firstName = firstName;
        this.lastName = lastName;
    }

    @Override
    public boolean equals(Object obj){
        if(this == obj){
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Actor other = (Actor) obj;
        if(firstName == null){
            if(other.firstName != null){
                return false;
            }
        } else {
            if(!firstName.equals(other.firstName)){
                return false;
            }
        }

        if(lastName == null){
            if(other.lastName != null){
                return false;
            }
        } else {
            if(!lastName.equals(other.lastName)){
                return false;
            }
        }
        return true;
    }

    @Override
    public int hashCode() {
        int result = 1;

        if (firstName != null) {
            result = result * 31 + firstName.hashCode();
        } else {
            result = result * 31;
        }

        if (lastName != null) {
            result = result * 31 + lastName.hashCode();
        } else {
            result = result * 31;
        }
        return result;
    }
}