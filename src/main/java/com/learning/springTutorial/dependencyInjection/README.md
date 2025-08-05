##  Inversion of Control, Dependency Inversion and Bean Scopes

### Inversion of Control

**Inversion of Control** is a principle in software engineering which transfers the control of objects or portions of a program to a container or framework.

The advantages of this architecture are:

* decoupling the execution of a task from its implementation
* making it easier to switch between different implementations
* greater modularity of a program
* greater ease in testing a program by isolating a component or mocking its dependencies, and allowing components to communicate through contracts
___
### Dependency Injection

Dependency injection is a pattern we can use to implement IoC, where the control being inverted is setting an object’s dependencies.


### The Spring IoC Container

An IoC container is a common characteristic of frameworks that implement IoC.

In Spring the interface ApplicationContext represents the IoC container.
* responsible for instantiating, configuring and assembling objects known as beans, 
* as well as managing their life cycles.
* provides several implementations of the ApplicationContext interface: 
    * AnnotationConfigApplicationContext
    * ClassPathXmlApplicationContext 
    * FileSystemXmlApplicationContext 
    * WebApplicationContext for web applications.
___
### Different Type of DI in Spring

#### Constructor Based DI
In CDI the container will invoke a constructor with arguments each representing a dependency we want to set.

```java
@Configuration // indicates that class is a source of bean definations
public class AppConfig {

    @Bean // used to define a method as a bean. If we dont define a custom name item1 will be the default name of bean.
    public Item item1() {
        return new ItemImpl1();
    }

    @Bean
    public Store store() {
        return new Store(item1());
    }
}
```
for a bean with default singleton scope. Spring first check if a cached instance of the bean already exists or not. And creates only if bean doesnt exists.

If we set the prototype scope then the container returns a new bean each time.

Another way to create a bean using XML config
```xml
<bean id="item1" class="org.baeldung.store.ItemImpl1" /> 
<bean id="store" class="org.baeldung.store.Store"> 
    <constructor-arg type="ItemImpl1" index="0" name="item" ref="item1" /> 
</bean>
```

#### Setter Based DI
the container will call setter methods of our class after invoking a no-argument constructor or no-argument static factory method to instantiate the bean.

```java
@Bean
public Store store() {
    Store store = new Store(); 
    store.setItem(item1()); // setter method after Store constructor invokation
    return store;
}
```
```xml
<bean id="store" class="org.baeldung.store.Store">
    <property name="item" ref="item1" />
</bean>
```

we can use constructor-based and setter-based injection on the same bean.

### Field-Based DI

In case of Field-Based DI, we can inject the dependencies by marking them with an `@Autowired` annotation:


```java
public class Store {
    @Autowired
    private Item item; 
}
```

While constructing the Store object, if there’s no constructor or setter method to inject the Item bean, the container will use reflection to inject Item into Store.

This approach might look simpler and cleaner, but we don’t recommend using it because it has a few drawbacks such as:
* This method uses reflection to inject the dependencies, which is costlier than constructor-based or setter-based injection.
* It’s really easy to keep adding multiple dependencies using this approach. If we were using constructor injection, having multiple arguments would make us think that the class does more than one thing, which can violate the Single Responsibility Principle.
___
### Autowiring Dependencies

Wiring allows the Spring container to automatically resolve dependencies between collaborating beans by inspecting the beans that have been defined.

There are four modes of autowiring a bean using an XML configuration:
* *no*: the default value – this means no autowiring is used for the bean and we have to explicitly name the dependencies.
* *byName*: autowiring is done based on the name of the property, therefore Spring will look for a bean with the same name as the property that needs to be set.
* *byType*: similar to the byName autowiring, only based on the type of the property. This means Spring will look for a bean with the same type of the property to set. If there’s more than one bean of that type, the framework throws an exception.
* *constructor*: autowiring is done based on constructor arguments, meaning Spring will look for beans with the same type as the constructor arguments.
___

### Bean Scopes

The scope of a bean defines the life cycle and visibility of that bean in the contexts we use it.

The latest version of the Spring framework defines 6 types of scopes:

* singleton:
    * the container creates a single instance of that bean; 
    * all requests for that bean name will return the same object, which is cached.
    ```java
    @Bean
    @Scope("singleton")// to define singleton scope
    @Scope(value = ConfigurableBeanFactory.SCOPE_SINGLETON) // we can also use constant
    public Person personSingleton() {
        return new Person();
    }
    ```
* prototype
    * the prototype scope will return a different instance every time
    ```java
    @Bean
    @Scope("prototype")
    @Scope(value = ConfigurableBeanFactory.SCOPE_PROTOTYPE)
    public Person personPrototype() {
        return new Person();
    }
    ```
* Web aware scopes: are only available in a web-aware application.
    * request:
    ```java
    @Bean
    @Scope(value = WebApplicationContext.SCOPE_REQUEST, proxyMode = ScopedProxyMode.TARGET_CLASS)
    @RequestScope // this can also be used inplace of above 
    public HelloMessageGenerator requestScopedBean() {
        return new HelloMessageGenerator();
    }
    ```
    * session
    ```java
    @Bean
    @Scope(value = WebApplicationContext.SCOPE_SESSION, proxyMode = ScopedProxyMode.TARGET_CLASS)
    @SessionScope
    public HelloMessageGenerator sessionScopedBean() {
        return new HelloMessageGenerator();
    }
    ```
    * application : creates the bean instance for the lifecycle of a ServletContext.
    ```java
    @Bean
    @Scope(
    value = WebApplicationContext.SCOPE_APPLICATION, proxyMode = ScopedProxyMode.TARGET_CLASS)
    @ApplicationScope
    public HelloMessageGenerator applicationScopedBean() {
        return new HelloMessageGenerator();
    }
    ```
    * websocket
    ```java
    @Bean
    @Scope(scopeName = "websocket", proxyMode = ScopedProxyMode.TARGET_CLASS)
    public HelloMessageGenerator websocketScopedBean() {
        return new HelloMessageGenerator();
    }
    ```
___

### Annotations used

DI Related Annotations

* @Autowired: mark a dependency which Spring is going to resolve and inject
* @Bean: marks a factory method which instantiates a Spring bean
* @Qualifier: to provide the bean id or bean name.
* @Value: 
* @DependsOn
* @Lazy
* @Lookup
* @Primary
* @Scope


We can configure the application context with the annotations described in this section.

1. @Profile
2. @Import
3. @ImportResource
4. @PropertySource
5. @PropertySources
