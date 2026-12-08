public class Movie implements Comparable<Movie>{
    //Attributes for name rating and description
    String name;
    String description;
    int rating; //integer rating /100

    public Movie(  String n, String d, int r){
        name = n;
        description = d;
        rating = r;
    }


    public String getName(){
        return name;
    }

    public String getDescription(){
        return description;

    }

    public int getRating(){
        return rating;
    }

    public String toString(){
        return "\"" + name + "\": " + rating + "/100"; 
    }

    public int compareTo(Movie other){

        if(this.getRating() != other.getRating()){
            return this.getRating() - other.getRating();
        }else {
            return (this.getName()).compareTo(other.getName());
        }


    }
}
