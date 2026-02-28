import javax.swing.JOptionPane;
public class ex6reclist2 {
	public static void inverter(int[] vetor, int inicio, int fim) {

        if (inicio >= fim) {
            return;
        }

        int temp = vetor[inicio];
        vetor[inicio] = vetor[fim];
        vetor[fim] = temp;

        inverter(vetor, inicio + 1, fim - 1);
    }

    public static void main(String[] args) {

        int tamanho;

        do {
            tamanho = Integer.parseInt(
                    JOptionPane.showInputDialog("Digite o tamanho do vetor (maior que 0):")
            );

            if (tamanho <= 0) {
                JOptionPane.showMessageDialog(null,
                        "O tamanho deve ser maior que 0!");
            }

        } while (tamanho <= 0);

        int[] vetor = new int[tamanho];

        for (int i = 0; i < tamanho; i++) {
            vetor[i] = Integer.parseInt(
                    JOptionPane.showInputDialog("Digite o valor da posição " + i + ":")
            );
        }

        String original = "Vetor original:\n";
        for (int i = 0; i < vetor.length; i++) {
            original += vetor[i] + " ";
        }

        JOptionPane.showMessageDialog(null, original);

        inverter(vetor, 0, vetor.length - 1);

        String invertido = "Vetor invertido:\n";
        for (int i = 0; i < vetor.length; i++) {
            invertido += vetor[i] + " ";
        }

        JOptionPane.showMessageDialog(null, invertido);
    }
}