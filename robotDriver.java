public class robotDriver {


//b1b
Robot r1 = Robot("bern", 0, 0);

for (int i = 0; i < 4; i ++) {
	
	r1.turnRight();
	r1.foward(5);
	
}

//b2b

Robot r2 = Robot("berno",1, 1)
	heading = 0 
	dis
	
to -4,7 


}

Robot mover = new Robot("Mover", 1, 1);
head = 0
//go to -4,7

public static void moveTo(Robot r, int targetX, int targetY) {
	
	int moveX = targetX - r.getX();
	int moveY = targetY - r.getY();
	
	if (moveX < 0) {
        while (!r.getHeading().equals("W")) {
            r.turnRight();
        }
        r.forward(Math.abs(moveX));
    } else if (moveX > 0) {
        while (!r.getHeading().equals("E")) {
            r.turnRight();
        }
        r.forward(Math.abs(moveX));
    }

    if (moveY < 0) {
        while (!r.getHeading().equals("S")) {
            r.turnRight();
        }
        r.forward(Math.abs(moveY));
    } else if (moveY > 0) {
        while (!r.getHeading().equals("N")) {
            r.turnRight();
        }
        r.forward(Math.abs(moveY));
    }
}


//B2d
	Robot spiralBot = new Robot("SpiralBot", 0, 0);
    Robot origin = new Robot("Origin", 0, 0);
        int stepLength = 1;
        int moves = 0;

        while (spiralBot.distanceTo(origin) <= 20) {
            spiralBot.forward(stepLength);
            spiralBot.turnRight();
            stepLength++;
            moves++;

	
	
	
	
	
	
	
	
	
	
}
