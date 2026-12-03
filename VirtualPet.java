public class VirtualPet {
    private int hunger, happiness;
    private String name;

    public VirtualPet(String name) {
        hunger = 5;
        happiness = 5;
    }

    public VirtualPet(String name, int hunger, int happiness) {
        setHunger(hunger);
        setHappiness(happiness);
        setName(name);
    }

    // accessor
    public int getHunger() {
        return hunger;
    }

    public int getHappiness() {
        return happiness;
    }

    public String getName() {
        return name;
    }

    public void setHunger(int h) {
        hunger = h;
        if (hunger <= 0) {
            hunger = 0;
        } else if {
            if (hunger >= 10) {
                hunger = 10;
            } else {
                hunger = h;
            }
        }
    }

    public void setHappiness(int n) {
        happiness = n;
        if (happiness <= 0) {
            happiness = 0;
        } else if () {
            if (happiness >= 10) {
                happiness = 10;
            } else {
                happiness = h;
            }
        }
    }

    public void setName(String n) {
        name = n;
    }

    public void feed(int hunger) {
        hunger = +3;
    }

    public void happiness(int happy, int hunger) {
		happiness += 2;
		hunger += 1;
		
		
		
		
		}
}
