package com.example.demo;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.kafka.core.KafkaTemplate;

import com.example.demo.infrastructure.adapter.out.persistence.mongo.MongoBookingRepository;
import com.example.demo.infrastructure.adapter.out.persistence.postgres.EventEntityRepository;

@SpringBootTest(properties = {
		"spring.autoconfigure.exclude=" +
			"org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration," +
			"org.springframework.boot.autoconfigure.orm.jpa.HibernateJpaAutoConfiguration," +
			"org.springframework.boot.autoconfigure.data.mongo.MongoDataAutoConfiguration," +
			"org.springframework.boot.autoconfigure.mongo.MongoAutoConfiguration," +
			"org.springframework.boot.autoconfigure.kafka.KafkaAutoConfiguration"
})
class DemoApplicationTests {

	@MockBean
	private EventEntityRepository eventEntityRepository;

	@MockBean
	private MongoBookingRepository mongoBookingRepository;

	@MockBean
	private KafkaTemplate<String, String> kafkaTemplate;

	@Test
	void contextLoads() {
	}

}
