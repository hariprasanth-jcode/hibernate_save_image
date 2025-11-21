package com;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;

public class RetriveIamge {

	public static void main(String[] args) throws IOException {
		EntityManager em = ConnectionUtil.getEntityManager();
		EntityTransaction et = em.getTransaction();

		em.clear();
		ImageEntity img = em.createQuery("SELECT i FROM ImageEntity i WHERE i.id = :id", ImageEntity.class)
			    .setParameter("id", 3L).getSingleResult();
		Files.write(Paths.get("output.jpg"), img.getData());

		em.close();

	}
}
