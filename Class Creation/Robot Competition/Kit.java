public class Kit
{
    private String sensor;
    private String gripper;

    public Kit(String sensor, String gripper)
    {
        this.sensor = sensor;
        this.gripper = gripper;
    }

    public void setSensor(String newSensor)
    {
        sensor = newSensor;
    }

    public void setGripper(String newGripper)
    {
        gripper = newGripper;
    }

    public String getSensor()
    {
        return sensor;
    }

    public String getGripper()
    {
        return gripper;
    }

    public String toString()
    {
        return "Sensor: " + sensor + ", Gripper: " + gripper;
    }
}