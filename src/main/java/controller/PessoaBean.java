package controller;

import java.util.ArrayList;
import java.util.List;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;

import model.Pessoa;
import model.PessoaDAO;


@ManagedBean(name = "pessoaBean")
@ViewScoped
public class PessoaBean {
	private Pessoa pessoa = new Pessoa();
	private List<Pessoa> listaPessoas;
	private Integer filtroNumero;
	
	public void salvar() {
		PessoaDAO.salvar(pessoa);
		System.out.println(pessoa.getNome() + " salvo com sucesso!");
		pessoa = new Pessoa();
		}
	
	public void remover(Pessoa pessoa) {
		PessoaDAO.remover(pessoa);
		listaPessoas = null;
	}
	
	
	public void filtrarMaiorIdade() {
		List<Pessoa>listaFiltrada = PessoaDAO.listarMaiorParametro(filtroNumero);
		this.listaPessoas = listaFiltrada;
		
	}
	
	
	public Pessoa getPessoa() {
		return pessoa;
	}

	public void setPessoa(Pessoa pessoa) {
		this.pessoa = pessoa;
	}

	public List<Pessoa> getListaPessoas() {
		if(listaPessoas == null) {
			listaPessoas = PessoaDAO.listarPessoas(); 
		}
		return listaPessoas;
	}
	

	public void setListaPessoas(List<Pessoa> listaPessoas) {
		this.listaPessoas = listaPessoas;
	}

	public Integer getFiltroNumero() {
		return filtroNumero;
	}

	public void setFiltroNumero(Integer filtroNumero) {
		this.filtroNumero = filtroNumero;
	}
	
	
	
	
}
