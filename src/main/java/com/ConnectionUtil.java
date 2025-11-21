package com;

import javax.persistence.EntityManager;
import javax.persistence.Persistence;

public class ConnectionUtil {

	public static EntityManager getEntityManager() {
		return Persistence.createEntityManagerFactory("postgres").createEntityManager();
	}
}
