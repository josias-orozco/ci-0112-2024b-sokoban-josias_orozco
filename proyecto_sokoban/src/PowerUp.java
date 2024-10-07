public class PowerUp{
    private char[] numeritos = {'₀', '₁', '₂', '₃', '₄', '₅', '₆', '₇', '₈', '₉'};
    
    public String transformNumber(int numero) {
        String cambio = "";
        String numStr = Integer.toString(numero);
        for (char digito : numStr.toCharArray()) {
            cambio += this.numeritos[digito - '0'];
        }
        return cambio;
    }

    public void printPowerUpScreen(char[][] matrix){
        System.out.print("  "); // Start with two spaces for the row numbers
        for (int i = 0; i < matrix[0].length; i++) {
            System.out.print(transformNumber(i));
        }
        System.out.println();

        // Print the map with row headers (y-axis) using subscript numbers
        for (int i = 0; i < matrix.length; i++) {
            System.out.print(transformNumber(i) + " ");  // Print row number in subscript
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }



    
}