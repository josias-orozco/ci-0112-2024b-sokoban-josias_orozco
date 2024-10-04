
public class MapStates {
  public char[][][] states = new char[10][][];
  public int counter = 0;

  public char[][] getStates(){
    if (this.counter == 0) {
      return null; 
    }

    char[][] recentState = this.states[this.counter - 1];
    this.counter--;
    
    return recentState; 
  }

  public void setStates(char[][] matriz){
    if (this.counter < this.states.length) {
    
      this.states[this.counter] = matriz;
      this.counter++;
    } else {
      
      for (int i = 1; i < this.states.length; i++) {
          this.states[i - 1] = this.states[i]; 
      }
      
      this.states[this.counter - 1] = matriz;

    }
  }

  
}
