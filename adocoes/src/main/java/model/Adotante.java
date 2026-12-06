package model;

public class Adotante {
	
	private String nome;
	private String telefone;
	private String email;
	private int id;
	
	//cadastro
	public Adotante(String nome, String telefone, String email) {
		// TODO Auto-generated constructor stub
		if (nome == null || nome.trim().isEmpty()) {
	        throw new IllegalArgumentException("O nome do adotante não pode ser vazio.");
	    }
	    
	    if (telefone == null || telefone.trim().isEmpty()) {
	        throw new IllegalArgumentException("O telefone do adotante não pode ser vazio.");
	    }
	    
	    if (email == null || email.trim().isEmpty() || !email.contains("@")) {
	        throw new IllegalArgumentException("E-mail inválido.");
	    }

	    this.nome = nome.trim();
	    this.telefone = telefone.trim();
	    this.email = email.trim();
	}
	
	//para atualizar e listar
	
	public Adotante(int id, String nome, String telefone, String email) {
        
    	if (id <= 0) {
	        throw new IllegalArgumentException("O id do adotante deve ser positivo.");
	    }
	    
    	if (nome == null || nome.trim().isEmpty()) {
	        throw new IllegalArgumentException("O nome do adotante não pode ser vazio.");
	    }
	    
	    if (telefone == null || telefone.trim().isEmpty()) {
	        throw new IllegalArgumentException("O telefone do adotante não pode ser vazio.");
	    }
	    
	    String emailLimpo = (email == null) ? "" : email.trim();
		if (emailLimpo.isEmpty() || !emailLimpo.contains("@")) {
			throw new IllegalArgumentException("E-mail inválido.");
		}


	    this.id = id;
	    this.nome = nome.trim();
	    this.telefone = telefone.trim();
	    this.email = emailLimpo.trim();

    }

	
	public String getNome() {
		return nome;
	}
	
	
	public String getTelefone() {
		return telefone;
	}
	
	
	public String getEmail() {
		return email;
	}
	
	
	// Método para obter o ID
    public int getId() {
        return id;
    }
	
}
