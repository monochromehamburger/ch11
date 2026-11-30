
public class WordleGame{
	
	private String secretWord;
	private int guessesLeft;
	private boolean solved;
	public WordleGame(String secret){
		secretWord=secret;
		guessesLeft=6;
		solved=false;
	}
	public int getGuessesLeft(){
		return guessesLeft;
	}
	public boolean isSolved(){
		return solved;
	}
	public boolean isOver(){
		if(guessesLeft==0 || solved==true)return true;
		return false;
	}
	public String guess(String word){
		if(isOver())return "GAME OVER";
		String output="";
		for(int i=0;i<5;i++){
			if(word.charAt(i)==secretWord.charAt(i)){
				output+="G";
			}
			else{
				boolean found=false;
				for(int j=0;j<5;j++){
					if(found==false && word.charAt(i)==secretWord.charAt(j)){
						output+="Y";
						found=true;
					}
				}
				if(found==false)output+="-";
			}
		 }
		 guessesLeft--;
		 if(output.equals("GGGGG")){
			 solved=true;
		 }
		 return output;
		 
			
	}
}
