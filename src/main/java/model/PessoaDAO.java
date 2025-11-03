package model;

import javax.persistence.EntityManager;

public class PessoaDAO {
	
	
	public static void salvar(Pessoa pessoa) {
		EntityManager em = JPAUtil.createEntityManager();
		em.getTransaction().begin();
		em.persist(pessoa);
		em.getTransaction().commit();
		em.close();
	}

	public static void remover(Pessoa pessoa) {
		EntityManager em = JPAUtil.createEntityManager();
		em.getTransaction().begin();
		pessoa = em.find(Pessoa.class, pessoa.getId());
		em.remove(pessoa);
		em.getTransaction().commit();
		em.close();
	}
	
}
