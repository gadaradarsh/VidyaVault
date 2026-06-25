package com.zosh;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import com.zosh.repository.BookRepository;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
class LibraryManagementSystemApplicationTests {

	@Autowired
	private BookRepository bookRepository;

	@Test
	void contextLoads() {
		assertTrue(bookRepository.count() > 0, "Books should be initialized in the database");
	}

}
