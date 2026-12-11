public class ClickCounter {

private int totalClick, clicks;






public ClickCounter(int n) {
totalClick = n;
clicks = 0;
}


public void click() {
clicks++;
}


public int getCount() {
return clicks;
}

public int getTotalClick() {
	return totalClick;
}


public boolean isFull() {
if (this.getCount() >= this.getTotalClick()){
clicks = totalClick;
return true;
} else {
	return false;
}
}


public void reset() {
clicks = 0;
}




public String toString {
	return("Count:" + clicks + "/" + totalClick);
}



}
