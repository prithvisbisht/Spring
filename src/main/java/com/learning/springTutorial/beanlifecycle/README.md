## Lifecycle of Spring Beans

### The Spring Boot Lifecycle
1. Bean Creation: Spring Boot initializes the IoC container and creates beans based on configurations provided by `@Bean`, `@Component`, and other annotations.
2. Bean Scanning: Spring Boot scans for classes annotated with @Component, @Service, @Repository, and @Controller.
3. Dependency Injection:  After creating beans, Spring Boot performs dependency injection based on annotations like @Autowired and @Qualifier.
4. Bean Initialiation:The application context is refreshed, making the application ready to handle requests or perform tasks.
5. Bean Used: Beans are then used in business logic.
6. Bean Destroyed: When the application context is closed, Spring Boot handles the destruction of beans. Beans with @PreDestroy methods or those implementing DisposableBean are invoked for cleanup.

### Spring Bean Lifecycle methods

When a Spring Container creates a bean, it provides two methods to every bean by default. These are:

1) public void init(): 
    * Called after bean creation. 
    * Can be used for db connectoin, config load etc.
2) public void destroy(): Called just before bean destuction.
    * closing file/db connection
    * garbage cleanerC
___