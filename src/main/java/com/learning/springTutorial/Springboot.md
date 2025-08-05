## Spring Boot

* framework designed to simplify the creation of stand-alone, production-grade Spring-based applications.
* part of the larger Spring ecosystem and provides a streamlined way to set up and deploy Spring applications with
  minimal configuration.

**Key Features of Spring Boot**

* _Auto-configuration_
* _Standalone Applications_
* _Production-ready Features_
* _Opinionated Defaults_
* _Starter POMs_

**Advantages of Spring Boot**

* _Reduced Development Time_
* _Simplified Configuration_
* _Embedded Servers_
* _Microservices Architecture_
* _Rich Ecosystem_
* _Externalized Configuration_
* _Production-ready Monitoring_
* _Community and Support_

### Difference between Spring and Spring Boot

| Feature                   | Spring Framework | Spring Boot |
|---------------------------|------------------|-------------|
| Purpose and focus         |||
| Configuration             |||
| Setup and Initialisation  |||
| Embedded Servers          |||
| Production Ready Features |||

### Convention over configuration in Spring Boot.

* aimed at reducing the amount of configuration that developers need to provide to get their applications up and running
* Instead of requiring extensive XML or Java-based configuration, Spring Boot uses sensible defaults and conventions to
  automatically configure most of the components.

### Spring Boot CLI

### What happens inside run() method

The run() method is part of the SpringApplication class and serves as the main
entry point for running the application.

* _Argument Parsing_: The run() method starts by parsing the command-line arguments passed to the application.
* _Application Context Creation_: creates instance of ApplicationContext, which is responsible for managing beans in Spring.
* _Environment Preparation_: prepares the application environment,sets up ConfigurableEnvironment, which
allows access to environment properties,
* _Banner Display_: If configured, the Spring Boot banner is displayed in the console, can be customized or disabled.
* Application Listener Registration: The method registers various application listeners, which can listen for specific
events (e.g., context refresh, application start, or stop events).
* _Context Refresh_: application context is refreshed, which involves loading all the necessary beans, configuring them,
and initializing them, all the @Component, @Service, @Repository, and @Controller annotated classes are
scanned and instantiated.
* _Command Line Runner Execution_: If application has any CommandLineRunner or ApplicationRunner beans, their run()
methods are executed after the application context is fully initialized.
* _Application Start Event_: An ApplicationStartedEvent is published, indicating that the application has started. This
event can be used by other components to react to the application starting.
* _Application Running_: The application runs until it receives a shutdown signal.
* _Shutdown Hook Registration_: Spring Boot registers a shutdown hook with the JVM to ensure a graceful shutdown of the
application context when the application is terminated. 