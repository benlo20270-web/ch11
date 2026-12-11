public static WordleGame {
	
	private String secretWord;
	private int guesses;
	private boolean solved;
	
	public void WordleGame(String secret) {
		secretWord = secret;
		guesses = 6;
		solved = false;
	}


public int getGuessesLeft(){
	return guesses;
}


public boolean isSolved() {
	return solved;
}

	public boolean isOver() {
        return solved || guessesLeft <= 0;
        
    }
	
	
	public String guess(String word) {
	String pattern = "";
	
	if (isOver()) {
            return "GAME OVER";
		}
 
       
     for (int i = 0, i < 6, i++) {
		String letter = word.substring(i,i+1);
		String secretLetter = secretWord.substring(i,i+1);
		
		
		if (letter.equals(secretLetter) {
			pattern += "G";
			
		} else if (secret.indexOf(letter) != -1) {
			pattern += "Y";
		} else {
			pattern += "-";
			}
	}
	if (word.equals(secret)) {
            solved = true;
        }

        return pattern;
    }



}
	
	
	
