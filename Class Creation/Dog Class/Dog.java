public class Dog
{
    private String name;
    private String breed;
    private boolean hasShots;

    public Dog(String name, String breed, boolean hasShots)
    {
        this.name = name;
        this.breed = breed;
        this.hasShots = hasShots;
    }

    public Dog(String name, String breed)
    {
        this.name = name;
        this.breed = breed;
        this.hasShots = false;
    }

    public String toString()
    {
        String output = "Name: " + name;
        output += "\nBreed: " + breed;

        if(hasShots)
        {
            output += "\nUp to date on shots\n";
        }
        else
        {
            output += "\nMissing shots\n";
        }

        return output;
    }
}