package vn.vti.dtn2504.usermanager.config;


import org.springframework.amqp.core.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SendNotificationRabbitConfig {
    @Value("${queue.notification.routing-key}")
    private String routingKey;
    @Value("${queue.notification.queue}")
    private String queueName;
    @Value("${queue.notification.exchange}")
    private String exchangeName;


    @Bean
    TopicExchange sendEmailExchange() {
        return new TopicExchange (exchangeName);
    }

    @Bean
    public Queue sendEmailQueue() {
        return QueueBuilder.durable(queueName).build();
    }

    @Bean
    Binding bpEventDetailCmpBinding (Queue sendEmailQueue,TopicExchange sendEmailExchange) {
        return BindingBuilder.bind(sendEmailQueue).to(sendEmailExchange).with(routingKey);
    }

}
