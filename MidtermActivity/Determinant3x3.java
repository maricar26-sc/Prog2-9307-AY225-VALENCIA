package MidtermActivity;
public class Determinant3x3 {

    public static void main(String[] args) {

        // Matrix values
        int[][] matrix = {
            {1, -4, 2},
            {-3, 5, 1},
            {2, -1, -2}
        };

        // Determinant formula for 3x3 matrix
        int determinant =
                matrix[0][0] * (matrix[1][1] * matrix[2][2] - matrix[1][2] * matrix[2][1])
              - matrix[0][1] * (matrix[1][0] * matrix[2][2] - matrix[1][2] * matrix[2][0])
              + matrix[0][2] * (matrix[1][0] * matrix[2][1] - matrix[1][1] * matrix[2][0]);

        System.out.println("Determinant: " + determinant);
    }
}
