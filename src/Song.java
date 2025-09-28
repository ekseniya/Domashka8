public class Song {
    public final String title;
    public final String artist;
    public final String songwriter;

    public Song(String title, String artist, String songwriter) {
        this.title = title;
        this.artist = artist;
        this.songwriter = songwriter;
    }

    // переопределите метод equals(Object)
    @Override
    public boolean equals(Object obj){
        if(this == obj){
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Song other = (Song) obj;
        if (this.title == null) {
            if (other.title != null) {
                return false;
            }
        } else {
            if (!this.title.equals(other.title)) {
                return false;
            }
        }

        if (this.artist == null) {
            if (other.artist != null) {
                return false;
            }
        } else {
            if (!this.artist.equals(other.artist)) {
                return false;
            }
        }

        if (this.songwriter == null) {
            if (other.songwriter != null) {
                return false;
            }
        } else {
            if (!this.songwriter.equals(other.songwriter)) {
                return false;
            }
        }
        return true;
    }

}