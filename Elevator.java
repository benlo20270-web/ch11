public class Elevator {
    private int topFloor;
    private int currentFloor;
    private int floorTravelled;

    public Elevator(int topFloor) {
        currentFloor = 1;
        floorTravelled = 0;
        this.topFloor = topFloor;
    }


//assesor
    public int getCurrentFloor() {
        return currentFloor;
    }

    public int getFloorsTravelled() {
        return floorTravelled;
    }


public boolean goTo(int floor) {

	if ( floor >= 1 && floor <= topFloor && floor != currentFloor) {
		floorTravelled += Math.abs(currentFloor - floor);
		currentFloor = floor;
		return true;
	}
	else {
		return false;
	}
}

public String toString() {
	return "Floor" + currentFloor + "of" + topFloor;
	
}




}
