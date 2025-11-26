public class Serie extends Content{
    private int nbEpisodes;
    private int dureeEpisode;
    public Serie(String titre,String genre,boolean isFree,int nbEpisodes,int dureeEpisode){
        super(titre,genre,isFree);
        this.nbEpisodes=nbEpisodes;
        this.dureeEpisode=dureeEpisode;
    }
    public int getDureeEpisode(){
        return dureeEpisode;
    }
    public void afficheDetails(){
        System.out.println("Nombre Episode:" + nbEpisodes + "Durée episode:" + dureeEpisode);
    }
    
}