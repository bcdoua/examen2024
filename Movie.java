public class Movie extends Content{
    private int duration;
    public Serie(String titre,String genre,boolean isFree,int duration){
        super(titre,genre,isFree);
        this.duration=duration;
    }
    public int getDuration(){
        return duration;
    }
    public void afficheDetails(){
        System.out.printl("Durée:" + duration);
    }
}