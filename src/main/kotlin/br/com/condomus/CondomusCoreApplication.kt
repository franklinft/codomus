package br.com.condomus
import org.slf4j.Logger
import org.slf4j.LoggerFactory
import org.springframework.boot.SpringApplication
import org.springframework.boot.autoconfigure.SpringBootApplication

@SpringBootApplication
class CondomusCoreApplication {
    companion object {
        internal val logger: Logger = LoggerFactory.getLogger(CondomusCoreApplication::class.java)
    }
}

fun main(args: Array<String>) {
    CondomusCoreApplication.logger.info("Starting Condomus Core Application...")
    SpringApplication.run(CondomusCoreApplication::class.java, *args)
    CondomusCoreApplication.logger.info("Condomus Core Application started successfully.")
}