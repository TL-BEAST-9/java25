import javax.swing.JOptionPane;
public class Static3 {
    static int[][] x;

    static {
        x = new int[3][3];
    }

    static void input(int[][] a) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                try {
                    a[i][j] = Integer.parseInt(JOptionPane.showInputDialog(null,"Data:")); // Placeholder for actual input logic
                } catch (Exception e) {
                    continue;
                }
            }
        }
    }


    static void display(int[][] a) {
        String s = "Matrix\n";
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                s += a[i][j] + " ";
            }
            s += "\n";
        }
        JOptionPane.showMessageDialog(null, s); // Show matrix as output
    }

    public static void main(String[] args) {
        input(x);
        display(x);
    }
}