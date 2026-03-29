package controller;

import br.elinos.pilhaString.PilhaString;

public class HistoricoController {

	public void inserirEndereco(PilhaString historico, String endereco) throws Exception {
		if (!endereco.matches("^http://www\\..+\\..+")) {
			throw new Exception("Endereço inválido. O endereço precisa ser: \"http://www.endereco.com\"");
		}
		historico.Push(endereco);
	}
	
	public String removerEndereco(PilhaString historico) throws Exception {
		if (historico.isEmpty()) {
			throw new Exception("Histórico vazio!");
		}
		return historico.Pop();
	}

	public String consultarUltimo(PilhaString historico) throws Exception {
		if (historico.isEmpty()) {
			throw new Exception ("Histórico vazio!");
		}
		return historico.Top();
	}
}
