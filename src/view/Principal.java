package view;

import controller.HistoricoController;
import br.elinos.pilhaString.PilhaString;
import java.util.Scanner;

public class Principal {

	public static void main(String[] args) {
		HistoricoController hc = new HistoricoController();
		PilhaString historico = new PilhaString();
		Scanner sc = new Scanner(System.in);
		
		int opc = 0;
		
		do {
			System.out.println("===== MENU HISTÓRICO =====\n"
					+ "1 - Inserir endereço\n"
					+ "2 - Remover ultimo endereço\n"
					+ "3 - Consultar ultimo endereco\n"
					+ "9 - Sair");
			opc = sc.nextInt();
			sc.nextLine();
			
			try {
				switch (opc) {

                case 1:
                    System.out.print("Digite o endereço: ");
                    String endereco = sc.nextLine();
                    hc.inserirEndereco(historico, endereco);
                    System.out.println("Endereço inserido!");
                    break;

                case 2:
                    String removido = hc.removerEndereco(historico);
                    System.out.println("Removido: " + removido);
                    break;

                case 3:
                    String topo = hc.consultarUltimo(historico);
                    System.out.println("Último visitado: " + topo);
                    break;

                case 9:
                    System.out.println("Encerrando...");
                    break;

                default:
                    System.out.println("Opção inválida!");
				}
			} catch (Exception e) {
				e.printStackTrace();
			}
		} while (opc != 9);
		
		sc.close();
	}
}
