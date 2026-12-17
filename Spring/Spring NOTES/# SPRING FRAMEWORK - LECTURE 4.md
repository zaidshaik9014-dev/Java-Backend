\# SPRING FRAMEWORK - LECTURE 4

\## Dependency Injection (DI) and Inversion of Control (IoC)



\### 1. DEPENDENCY



A dependency is an object that another class needs to perform its operations.



Example:



Consider two classes:

\- OrderService – Handles customer orders.

\- EmailService – Sends email notifications.



If OrderService needs EmailService to send an order confirmation, then EmailService is a dependency of OrderService.



Remember: When one class needs another class to perform its work, a dependency exists.



\---



\### 2. TIGHT COUPLING



Tight coupling occurs when a class directly creates and depends on another concrete class.



Example:



class EmailService {

&#x20;   void sendEmail() {

&#x20;       System.out.println("Email sent!");

&#x20;   }

}



class OrderService {

&#x20;   EmailService email = new EmailService();



&#x20;   void placeOrder() {

&#x20;       System.out.println("Order placed!");

&#x20;       email.sendEmail();

&#x20;   }

}



Explanation:



Here, OrderService creates its own EmailService object using the new keyword.



Problems with Tight Coupling:



1\. Difficult to replace EmailService with SmsService.

2\. Changes in one class may affect another class.

3\. Difficult to perform unit testing.

4\. Makes code less flexible and harder to maintain.



Main drawback: A class becomes heavily dependent on a particular implementation.



\---



\### 3. LOOSE COUPLING



Loose coupling means reducing direct dependency between classes.



Instead of depending on a specific class, we depend on an interface.



Example:



First, create an interface:



interface NotificationService {

&#x20;   void sendNotification();

}



Implement it using different classes:



class EmailService implements NotificationService {

&#x20;   public void sendNotification() {

&#x20;       System.out.println("Email sent!");

&#x20;   }

}



class SmsService implements NotificationService {

&#x20;   public void sendNotification() {

&#x20;       System.out.println("SMS sent!");

&#x20;   }

}



Now, OrderService depends on the interface:



class OrderService {



&#x20;   NotificationService notification;



&#x20;   OrderService(NotificationService notification) {

&#x20;       this.notification = notification;

&#x20;   }



&#x20;   void placeOrder() {

&#x20;       System.out.println("Order placed!");

&#x20;       notification.sendNotification();

&#x20;   }

}



Explanation:



OrderService does not depend directly on EmailService or SmsService. It depends on the NotificationService interface.



We can pass any class that implements this interface.



Benefits of Loose Coupling:



1\. Easy to change implementations.

2\. Better code flexibility.

3\. Easier testing.

4\. Easier maintenance.

5\. Supports extensibility.



Remember:



\- Tight Coupling: Depends on concrete classes.

\- Loose Coupling: Prefers interfaces and abstractions.



\---



\### 4. DEPENDENCY INJECTION (DI)



Dependency Injection is a technique in which a class receives its required dependencies from outside instead of creating them internally.



Without Dependency Injection:



EmailService email = new EmailService();



The class creates its own dependency.



With Dependency Injection:



OrderService order = new OrderService(new EmailService());



The dependency is created externally and passed to the class.



Definition:



Dependency Injection is a technique of providing required objects (dependencies) to a class from an external source.



Benefits of Dependency Injection:



1\. Reduces tight coupling.

2\. Improves code reusability.

3\. Makes testing easier.

4\. Allows easy replacement of implementations.

5\. Improves maintainability.



Practical Example:



During testing, instead of injecting a real EmailService, we can inject a FakeEmailService to avoid sending actual emails.



Key Idea:



"Don't create your own dependencies. Get your dependencies."



\---



\### 5. TYPES OF DEPENDENCY INJECTION



There are three main types of Dependency Injection.



\#### A. Constructor Injection (Recommended)



Dependencies are provided through the class constructor.



Example:



class OrderService {



&#x20;   NotificationService notification;



&#x20;   OrderService(NotificationService notification) {

&#x20;       this.notification = notification;

&#x20;   }

}



Advantages:



1\. Recommended approach.

2\. Ensures required dependencies are provided.

3\. Makes dependencies clear.

4\. Supports immutable fields using the final keyword.



\#### B. Setter Injection



Dependencies are provided using setter methods.



Example:



class OrderService {



&#x20;   NotificationService notification;



&#x20;   public void setNotification(NotificationService notification) {

&#x20;       this.notification = notification;

&#x20;   }

}



Explanation:



The dependency is supplied after the object is created using a setter method.



Useful when a dependency is optional or needs to be changed after object creation.



\#### C. Field Injection



Dependencies are directly injected into class fields, generally using Spring annotations.



Example:



@Autowired

NotificationService notification;



Explanation:



Spring injects the required dependency directly into the field.



It requires less code, but constructor injection is generally preferred because it makes dependencies explicit and improves testability.



\---



\### 6. INVERSION OF CONTROL (IoC)



IoC stands for Inversion of Control.



It is a principle in which the responsibility for creating and managing objects is transferred from the class itself to an external system or container.



Let's understand the difference.



Before IoC:



OrderService

&#x20;    |

&#x20;    | Creates

&#x20;    |

&#x20;    v

EmailService



Here, OrderService controls the creation of its dependency.



After IoC:



&#x20;      Main Program

&#x20;       /       \\

&#x20;  Creates     Creates

&#x20;     |           |

&#x20;     v           v

&#x20;EmailService  OrderService

&#x20;                  |

&#x20;                  v

&#x20;             Dependency

&#x20;              Injected



Now, object creation and dependency management happen outside OrderService.



Definition:



IoC is a design principle in which the control of object creation and dependency management is transferred from individual classes to an external system.



Main Idea:



Instead of a class controlling the creation of its dependencies, an external system takes responsibility for managing them.



\---



\### 7. RELATIONSHIP BETWEEN IoC AND DI



IoC and DI are closely related but are not the same.



IoC (Inversion of Control):

\- It is a design principle.

\- Represents the idea of transferring control of object management.

\- Defines who should control object creation and dependency management.



DI (Dependency Injection):

\- It is an implementation technique.

\- Provides dependencies from outside a class.

\- Helps implement the IoC principle.



Important Point:



Dependency Injection is one of the ways to achieve Inversion of Control.



In simple terms:



\- IoC = What should happen?

\- DI = How can we achieve it?



\---



\### 8. SPRING IoC CONTAINER



In normal Java applications, developers manually create objects using the new keyword and pass dependencies between classes.



Spring simplifies this process using the IoC Container.



The Spring IoC Container is responsible for:



1\. Creating objects.

2\. Managing their lifecycle.

3\. Injecting dependencies.

4\. Connecting different objects together (Wiring).



Example:



Without Spring:



EmailService email = new EmailService();



OrderService order = new OrderService(email);



Explanation:



We manually create the objects and connect them by passing the dependency.



With Spring:



Spring's IoC Container creates the required objects and injects dependencies automatically based on the configuration.



This reduces manual object management.



Main Responsibilities of Spring IoC Container:



1\. Create objects.

2\. Manage objects.

3\. Connect (wire) objects together.

4\. Manage their lifecycle.

5\. Inject required dependencies.



\---



\### 9. SPRING BEANS



A Bean is simply an object that is created, configured and managed by the Spring IoC Container.



Example:



@Component

class EmailService {

}



Explanation:



When Spring detects and registers this component, it creates and manages an instance of EmailService as a Spring Bean.



Important Points:



1\. Every Bean is an object.

2\. Not every Java object is a Bean.

3\. Beans are managed by the Spring IoC Container.

4\. Spring manages their lifecycle and dependencies.



Remember:



Bean = Object managed by the Spring IoC Container.



\---



\### 10. QUICK REVISION – IMPORTANT DIFFERENCES



1\. Dependency:

An object required by another class to perform its operations.



2\. Tight Coupling:

A class directly creates and depends on its own dependency.



3\. Loose Coupling:

A class depends on abstractions rather than specific implementations.



4\. Dependency Injection (DI):

Providing dependencies to a class from outside instead of creating them internally.



5\. Inversion of Control (IoC):

Transferring control of object creation and dependency management to an external system.



6\. IoC Container:

The Spring component responsible for creating, managing and connecting objects.



7\. Bean:

An object managed by the Spring IoC Container.



\---



\### 11. IMPORTANT COMPARISONS



\#### Tight Coupling vs Loose Coupling



Tight Coupling:

\- Direct dependency on concrete classes.

\- Difficult to change implementations.

\- Harder to test and maintain.

\- Less flexible.



Loose Coupling:

\- Depends on interfaces and abstractions.

\- Easy to change implementations.

\- Easier to test and maintain.

\- More flexible.



\#### IoC vs DI



IoC:

\- Design principle.

\- Transfers control of object management.

\- Defines the overall idea.



DI:

\- Implementation technique.

\- Supplies dependencies externally.

\- Helps achieve IoC.



\#### Normal Java vs Spring IoC Container



Normal Java:

\- Developers create objects manually using new.

\- Developers connect dependencies manually.

\- Developers manage object creation themselves.



Spring:

\- IoC Container creates objects.

\- IoC Container injects dependencies.

\- Spring manages the lifecycle of its Beans.



\---



\### 12. COMPLETE CONCEPT FLOW



TIGHT COUPLING

&#x20;      |

&#x20;      v

Class creates its own dependency

&#x20;      |

&#x20;      v

LOOSE COUPLING

&#x20;      |

&#x20;      v

Use interfaces and abstractions

&#x20;      |

&#x20;      v

DEPENDENCY INJECTION

&#x20;      |

&#x20;      v

Pass dependencies externally

&#x20;      |

&#x20;      v

INVERSION OF CONTROL

&#x20;      |

&#x20;      v

Control moves outside individual classes

&#x20;      |

&#x20;      v

SPRING IoC CONTAINER

&#x20;      |

&#x20;      v

Creates, manages and connects objects

&#x20;      |

&#x20;      v

SPRING BEANS



\---



\### 13. IMPORTANT QUESTIONS FOR REVISION



Make sure you can answer these questions without looking at your notes:



1\. What is a dependency in Java?

2\. What is tight coupling? Explain with an example.

3\. What problems are caused by tight coupling?

4\. What is loose coupling?

5\. How do interfaces help achieve loose coupling?

6\. What is Dependency Injection?

7\. What are the advantages of Dependency Injection?

8\. What are the three types of Dependency Injection?

9\. Why is constructor injection preferred?

10\. What is Inversion of Control (IoC)?

11\. What is the difference between IoC and DI?

12\. What is the Spring IoC Container?

13\. What are the main responsibilities of the Spring IoC Container?

14\. What is a Spring Bean?

15\. What is the difference between a normal Java object and a Spring Bean?



\---



\### 14. IMPORTANT TAKEAWAY



Dependency Injection is not exclusive to Spring. It is a general programming technique that can be implemented using plain Java.



Spring simply automates much of the object creation, dependency injection and object lifecycle management through its IoC Container.



Understanding DI and IoC is essential before moving to Spring annotations such as:



\- @Component

\- @Autowired

\- @Service

\- @Repository

\- @Configuration

\- @Bean



These annotations help Spring identify, configure and manage application objects.

