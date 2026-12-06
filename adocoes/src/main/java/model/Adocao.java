package model;

import java.time.LocalDate;
import java.time.ZoneId;

public class Adocao {

	private int adotantes_id;
	private int animais_id;
	private LocalDate date_adocao;
	private int adocao_id;
	private String nomeAdotante;
	private String nomeAnimal;
	private String telefoneAdotante;
	private String emailAdotante;

	//cadastro
	public Adocao(int adotantes_id, int animais_id, LocalDate date_adocao) {
		// TODO Auto-generated constructor stub

		if (adotantes_id <= 0) {
			throw new IllegalArgumentException("O ID do adotante não pode ser zero ou negativo.");
		}
		
		if (animais_id <= 0) {
			throw new IllegalArgumentException("O ID do animal não pode ser zero ou negativo.");
		}
		
		LocalDate hoje = LocalDate.now(ZoneId.of("America/Sao_Paulo"));
		if (date_adocao == null || date_adocao.isAfter(hoje)) {
			throw new IllegalArgumentException("A data da adoção é inválida.");
		}

		this.adotantes_id = adotantes_id;
		this.animais_id = animais_id;
		this.date_adocao = date_adocao;
	}

	//para atualizar e listar
	public Adocao(int id, int adotantes_id, String nomeAdotante, String telefoneAdotante,
			String emailAdotante, int animais_id, String nomeAnimal, LocalDate date_adocao) {

		if (id <= 0 || adotantes_id <= 0 || animais_id <= 0) {
			throw new IllegalArgumentException("Os ids devem ser positivos.");
		}

		if (nomeAdotante == null || nomeAdotante.trim().isEmpty()) {
			throw new IllegalArgumentException("O nome do adotante não pode ser vazio.");
		}

		if (telefoneAdotante == null || telefoneAdotante.trim().isEmpty()) {
			throw new IllegalArgumentException("O telefone do adotante não pode ser vazio.");
		}

		String emailLimpo = (emailAdotante == null) ? "" : emailAdotante.trim();
		if (emailLimpo.isEmpty() || !emailLimpo.contains("@")) {
			throw new IllegalArgumentException("E-mail inválido.");
		}

		if (nomeAnimal == null || nomeAnimal.trim().isEmpty()) {
			throw new IllegalArgumentException("O nome do animal não pode ser vazio.");
		}

		LocalDate hoje = LocalDate.now(ZoneId.of("America/Sao_Paulo"));
		if (date_adocao == null || date_adocao.isAfter(hoje)) {
			throw new IllegalArgumentException("A data da adoção é inválida.");
		}

		this.adocao_id = id;
		this.adotantes_id = adotantes_id;
		this.animais_id = animais_id;
		this.date_adocao = date_adocao;
		this.nomeAdotante = nomeAdotante.trim();
		this.telefoneAdotante = telefoneAdotante.trim();
		this.emailAdotante = emailLimpo;
		this.nomeAnimal = nomeAnimal.trim();
	}

	public int getAdotantes_id() {
		return adotantes_id;
	}
	
	public int getAnimais_id() {
		return animais_id;
	}
	
	public LocalDate getDate_adocao() {
		return date_adocao;
	}
	
	public String getNomeAnimal() {
		return nomeAnimal;
	}

	public String getNomeAdotante() {
		return nomeAdotante;
	}

	public String getTelefoneAdotante() {
		return telefoneAdotante;
	}

	public String getEmailAdotante() {
		return emailAdotante;
	}
	
	public int getAdocao_id() {
		return adocao_id;
	}

}
