public class TrafficSimulator {
    private TrafficLight currentColor;

    public TrafficSimulator(TrafficLight currentColor) {
        this.currentColor = currentColor;
    }

    public void changeColor(TrafficLight color) {
        switch (color) {
            case RED:
                currentColor = TrafficLight.GREEN;
                break;
            case GREEN:
                currentColor = TrafficLight.YELLOW;
                break;
            case YELLOW:
                currentColor = TrafficLight.RED;
                break;
        }
    }

    public TrafficLight getCurrentColor() {
        return currentColor;
    }

    @Override
    public String toString() {
        return "Traffic light is now: " + currentColor;
    }
}
