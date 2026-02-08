package com.nit.view;

public class User {
	private String name;
	private String email;
	private long mobileNon;

	public User(String name, String email, long mobileNon) {
		super();
		this.name = name;
		this.email = email;
		this.mobileNon = mobileNon;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public long getMobileNon() {
		return mobileNon;
	}

	public void setMobileNon(long mobileNon) {
		this.mobileNon = mobileNon;
	}

	@Override
	public String toString() {
		return "User [name=" + name + ", email=" + email + ", mobileNon=" + mobileNon + "]";
	}

}
