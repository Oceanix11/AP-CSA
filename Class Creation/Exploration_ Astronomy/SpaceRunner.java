public class SpaceRunner
{
    public static void main(String[] args)
    {
        // Create a Star object
        Star myStar = new Star();
        myStar.setName("SDFASHFKSADFF");
        myStar.setLuminosity(3.2);
        System.out.println(myStar);
        
        // Create a Comet object
        Comet halley = new Comet("Halley", 70, 10.5);
        Comet jalsdfj = new Comet("ajsdf");
        System.out.println("\n" + halley);
    }
}