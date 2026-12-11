public class Temperature {
    private double celsius;

    public Temperature(double celsius) {
        this.celsius = celsius;
    }

    public static Temperature fromFahrenheit(double fahrenheit) {
        double celsius = (fahrenheit - 32.0) * 5.0 / 9.0;
        return new Temperature(celsius);
    }

    public double getCelsius() {
        return celsius;
    }

    public double getFahrenheit() {
        return celsius * 9.0 / 5.0 + 32.0;
    }

    public boolean isFreezing() {
        return celsius <= 0.0;
    }

    public boolean warmerThan(Temperature other) {
        return this.celsius > other.celsius;
    }

    public void warm(double deltaCelsius) {
        this.celsius += deltaCelsius;
    }

    @Override
    public String toString() {
        return celsius + " C";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Temperature)) {
            return false;
        }
        Temperature other = (Temperature) obj;
        return Double.compare(this.celsius, other.celsius) == 0;
    }
}
