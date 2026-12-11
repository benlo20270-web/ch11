public class Duration {

private int hours, minutes, seconds;

private static String twoDigits(int n) {
    if (n < 10) {
        return "0" + n;
    }
    return "" + n;
}

//constructor

public Duration(int hours, int minutes, int seconds) {


int n = minutes/60;           
int b = seconds/60;


this.hours = hours + n;
this.minutes = minutes - n*60 + b;
this.seconds = seconds - b*60; 


}


public Duration(int totalSeconds) {

int a = totalSeconds/3600;
int b = (totalSeconds - a*3600)/60;
int c = (totalSeconds - a*3600 - b*60);

hours = a;
minutes = b;
seconds = c;

}



//accesors

public int getHours() {
 return hours;
}

public int getMinutes() {
 return minutes;
}

public int getSeconds() {
 return seconds;
}

//other stuff

public int getTotalSeconds() {
 
 int total = hours*3600 + minutes*60 + seconds;
 return total;

}

public Duration add(Duration other) {
	
	int combination = this.getTotalSeconds() + other.getTotalSeconds();

	return new Duration(combination);

}


public void increment(int secs) {
	
int finalSeconds = this.getTotalSeconds() + secs;

int a = finalSeconds/3600;
int b = (finalSeconds - a*3600)/60;
int c = (finalSeconds - a*3600 - b*60);

hours = a;
minutes = b;
seconds = c;
}
 

public boolean equals(Duration other) {
	if (this.getTotalSeconds() == other.getTotalSeconds()){
	return true;
} else {
	return false;
}
	
	
	
}




public String toString() {
        return hours + ":" + minutes + ":" + seconds;
    }

















}
