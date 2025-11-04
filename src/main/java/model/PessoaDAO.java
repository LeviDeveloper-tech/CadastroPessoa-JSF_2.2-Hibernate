package model;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.Query;

public class PessoaDAO {
	
	
	public static void salvar(Pessoa pessoa) {
		EntityManager em = JPAUtil.getEntityManager();
		em.getTransaction().begin();
		em.persist(pessoa);
		em.getTransaction().commit();
		em.close();
	}

	public static void remover(Pessoa pessoa) {
		EntityManager em = JPAUtil.getEntityManager();
		em.getTransaction().begin();
		pessoa = em.find(Pessoa.class, pessoa.getId());
		em.remove(pessoa);
		em.getTransaction().commit();
		em.close();
	}
	

	public static List<Pessoa>listarPessoas(){
		EntityManager em = JPAUtil.getEntityManager();
		List<Pessoa> listaPessoas;
		try {
			Query query = em.createNamedQuery("listarTodos");
			listaPessoas = query.getResultList();
		}catch(Exception e){
			listaPessoas = new ArrayList<Pessoa>();
			System.out.println("Erro ao retornar lista");
		}finally {
			em.close();			
		}
		
		return listaPessoas;
	}
	
	
	public static List<Pessoa> listarMaiorParametro(Integer idade){
		EntityManager em = JPAUtil.getEntityManager();
		List<Pessoa> listaPessoas;
		try {
		Query query = em.createNamedQuery("listarMaioresIdade");
		query.setParameter("idadeP", idade);
		listaPessoas = query.getResultList();
		}catch (Exception e) {
			listaPessoas = new ArrayList<Pessoa>();
			System.out.println("Erro em listar Maiores que a Idade " + idade);
		}finally {
			em.close();			
		}
		return listaPessoas;
		
		
		
	}
}
