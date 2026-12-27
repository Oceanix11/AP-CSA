public class Robot
{
    private String name;
    private int level;
    private Kit kit;

    public Robot(String name, int level, Kit kit)
    {
        this.name = name;
        this.level = level;
        this.kit = new Kit(kit.getSensor(), kit.getGripper());
    }

    public void upgradeSensor(String newSensor)
    {
        kit.setSensor(newSensor);
    }

    public void upgradeGripper(String newGripper)
    {
        kit.setGripper(newGripper);
    }

    public String getName()
    {
        return name;
    }

    public int getLevel()
    {
        return level;
    }

    public Kit getKit()
    {
        return kit;
    }

    public String toString()
    {
        return name + " (Level " + level + ")\n" + kit;
    }
}