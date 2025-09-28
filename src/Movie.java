public class Movie {
    String title; // название фильма
    int releaseYear; // год выхода на экраны

    public Movie(String title, int releaseYear){
        this.title = title;
        this.releaseYear = releaseYear;
    }

    public String description() { // метод для вывода описания фильма
        return '"' + title + "\" (" + releaseYear + " год)";
    }

    @Override
    public boolean equals(Object obj){
        if(this == obj){
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Movie other = (Movie) obj;
        if(title == null){
            if(other.title != null){
                return false;
            }
        } else {
            if(!title.equals(other.title)){
                return false;
            }
        }

        if(releaseYear != other.releaseYear){
            return false;
        }
        return true;
    }

    @Override
    public int hashCode() {
        int result = 1;

        if (title != null) {
            result = result * 31 + title.hashCode();
        } else {
            result = result * 31;
        }

        result = result * 31 + releaseYear;
        return result;
    }
}