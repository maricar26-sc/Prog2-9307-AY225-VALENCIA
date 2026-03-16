/**
 * =====================================================
 * Student Name    : Maricar Valencia
 * Course          : Math 101 — Linear Algebra
 * Assignment      : Programming Assignment 1 — 3x3 Matrix Determinant Solver
 * School          : University of Perpetual Help System DALTA, Molino Campus
 * Date            : March 2026
 *
 * Description:
 * This program calculates the determinant of a 3x3 matrix using
 * cofactor expansion along the first row and prints the step-by-step
 * solution in the console.
 * =====================================================
 */

public class DeterminantSolver {

    // Assigned Matrix
    static int[][] matrix = {
        {5,3,6},
        {2,4,3},
        {1,5,2}
    };

    // 2x2 determinant
    static int computeMinor(int a,int b,int c,int d){
        return (a*d)-(b*c);
    }

    // Print matrix
    static void printMatrix(int[][] m){
        System.out.println("┌               ┐");
        for(int[] row : m){
            System.out.printf("│  %2d  %2d  %2d  │%n",row[0],row[1],row[2]);
        }
        System.out.println("└               ┘");
    }

    static void solveDeterminant(int[][] m){

        System.out.println("====================================================");
        System.out.println("3x3 MATRIX DETERMINANT SOLVER");
        System.out.println("Student: Maricar Valencia");
        System.out.println("Assigned Matrix:");
        System.out.println("====================================================");

        printMatrix(m);

        System.out.println("====================================================");

        int minor11 = computeMinor(m[1][1],m[1][2],m[2][1],m[2][2]);
        System.out.printf("Step 1 - Minor M11: det([%d,%d],[%d,%d]) = (%d×%d) - (%d×%d) = %d\n",
                m[1][1],m[1][2],m[2][1],m[2][2],
                m[1][1],m[2][2],m[1][2],m[2][1],minor11);

        int minor12 = computeMinor(m[1][0],m[1][2],m[2][0],m[2][2]);
        System.out.printf("Step 2 - Minor M12: det([%d,%d],[%d,%d]) = (%d×%d) - (%d×%d) = %d\n",
                m[1][0],m[1][2],m[2][0],m[2][2],
                m[1][0],m[2][2],m[1][2],m[2][0],minor12);

        int minor13 = computeMinor(m[1][0],m[1][1],m[2][0],m[2][1]);
        System.out.printf("Step 3 - Minor M13: det([%d,%d],[%d,%d]) = (%d×%d) - (%d×%d) = %d\n",
                m[1][0],m[1][1],m[2][0],m[2][1],
                m[1][0],m[2][1],m[1][1],m[2][0],minor13);

        int c11 = m[0][0]*minor11;
        int c12 = -m[0][1]*minor12;
        int c13 = m[0][2]*minor13;

        System.out.println();
        System.out.println("Cofactor C11 = (+1) × 5 × "+minor11+" = "+c11);
        System.out.println("Cofactor C12 = (-1) × 3 × "+minor12+" = "+c12);
        System.out.println("Cofactor C13 = (+1) × 6 × "+minor13+" = "+c13);

        int det = c11 + c12 + c13;

        System.out.println("\ndet(M) = "+c11+" + ("+c12+") + "+c13);
        System.out.println("====================================================");
        System.out.println("✓ DETERMINANT = "+det);
        System.out.println("====================================================");
    }

    public static void main(String[] args){
        solveDeterminant(matrix);
    }
}