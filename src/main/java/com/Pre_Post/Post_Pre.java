package com.Pre_Post;

import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

@Component
public class Post_Pre {
	Post_Pre() {
		System.out.println("Constructor is called...");
	}

	// PostConstruct
	@PostConstruct
	public void init() {
		System.out.println("@PostConstruct called - initilize resourses");
	}

	// pre-destroy
	@PreDestroy
	public void destroy() {
		System.out.println("@Pre Destroy called - release/cleanUp resourses");
	}

}
