public class Buttons {
    private int[][] positions = new int[50][50];
    private int counter = 0;
    public Buttons(){}

    public void getButtons(int row, int column){
        this.positions[this.counter][0] = row;       // rows es su posicion en el y axis
        this.positions[this.counter][1] = column;    // column es su posicion en el x axis
        this.counter += 1;
    }

    public boolean isButton(int x, int y){
        for (int i=0; i<this.counter; i++){
            int buttonY = positions[i][0];
            int buttonX = positions[i][1];

            if(buttonY== x && buttonX == y){
                return true;
            }
        }

        return false;
    }
}