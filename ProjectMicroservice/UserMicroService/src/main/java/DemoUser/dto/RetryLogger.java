package DemoUser.dto;

import org.slf4j.Logger;
import org.springframework.stereotype.Component;

import io.github.resilience4j.retry.RetryRegistry;

@Component
public class RetryLogger {

    private static final Logger logger = org.slf4j.LoggerFactory.getLogger(RetryLogger.class);

    public RetryLogger(RetryRegistry registry) {
        registry.retry("userating-retry")
                .getEventPublisher()
                .onRetry(event -> logger.info("🔁 Retry attempt #{} due to {}",
                        event.getNumberOfRetryAttempts(),
                        event.getLastThrowable() != null ? event.getLastThrowable().toString() : "Unknown error"));
    }
}
