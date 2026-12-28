public class CarsAssemble {

    public double productionRatePerHour(int speed) {
        double carsProducedPerHour = 221.0;
        double rate = speed * carsProducedPerHour;

        if (speed < 5) {
            return rate;
        } else if(speed < 9) {
            return rate * 0.9;
        } else if (speed < 10) {
            return rate * 0.8;
        }

        return rate * 0.77;
    }

    public int workingItemsPerMinute(int speed) {
        return (int) (productionRatePerHour(speed) / 60.0);
    }
}
