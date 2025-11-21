package com;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Lob;

//import org.hibernate.annotations.Entity;


@Entity
public class ImageEntity {

	@Id
	private long id;
	
	@Lob
	private byte[] data;
	
	ImageEntity(){
		
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public byte[] getData() {
		return data;
	}

	public void setData(byte[] data) {
		this.data = data;
	}

	public ImageEntity(byte[] data) {
		super();
		this.data = data;
	}
	
	
}
