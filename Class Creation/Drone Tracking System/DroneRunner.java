
public class DroneRunner
{
    public static void main(String[] args)
    {
        ControlTower hi = new ControlTower();

        Drone hello = new Drone("A1");
        Drone h = new Drone("B7");
        Drone y = new Drone("C9");

        hello.assignDestination(hi, "Warehouse 17");
        h.assignDestination(hi, "Delivery Zone");
        y.assignDestination(hi, "Warehouse 6");

        System.out.println(hi);
    }
}