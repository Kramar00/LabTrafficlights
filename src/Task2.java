public class Task2 {
    public static void main(String[] args) throws InterruptedException {
        TrafficSimulator simulator = new TrafficSimulator(TrafficLight.RED);

        while (true) {
            System.out.println(simulator.toString());
            Thread.sleep(2000);
            simulator.changeColor(simulator.getCurrentColor());
        }
    }
}