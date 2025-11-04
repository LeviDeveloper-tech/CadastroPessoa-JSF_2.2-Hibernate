package model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.NamedQuery;
import javax.persistence.Table;


@NamedQuery(name = "listarTodos", query = "select p from Pessoa p")
@NamedQuery(name = "listarMaioresIdade", query = "select p from Pessoa p where p.idade > :idadeP")

@Entity
@Table(name = "Pessoa")
public class Pessoa {
	@Column(name = "nome_pessoa")
	private String nome;
	@Column(name = "idade_pessoa")
	private Integer idade;
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_Pessoa")
	private Integer id;
	
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public Integer getIdade() {
		return idade;
	}
	public void setIdade(Integer idade) {
		this.idade = idade;
	}
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	
	
	
}	
