package com;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;

public class UtilClass {
	public static void main(String[] args) throws IOException {
    EntityManager em = ConnectionUtil.getEntityManager();
	EntityTransaction et = em.getTransaction();
	byte[] image = Files.readAllBytes(Paths.get("/Users/hariprasanth/Downloads/download.jpeg"));
	
	ImageEntity i = new ImageEntity();
	i.setId(3l);
	i.setData(image);
	
	et.begin();
	em.persist(i);
	et.commit();
	
	}

}
