
package com.tomato.delivery.config;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.jdbc.core.JdbcTemplate;

@Configuration
public class InfrastructureConfig {

    @Bean
    CommandLineRunner verifyInfrastructure(
            JdbcTemplate jdbcTemplate,
            RedisConnectionFactory redisFactory,
            RabbitTemplate rabbitTemplate) {

        return args -> {

            // PostgreSQL test
            String database = jdbcTemplate.queryForObject(
                    "SELECT current_database()", String.class);

            System.out.println("POSTGRESQL CONNECTED: " + database);

            // Redis test
            String redisResponse = redisFactory
                    .getConnection()
                    .ping();

            System.out.println("REDIS RESPONSE: " + redisResponse);

            // RabbitMQ test
            rabbitTemplate.execute(channel -> {
                System.out.println("RABBITMQ CONNECTED: "
                        + channel.isOpen());
                return null;
            });
        };
    }
}
