# Java Course Homework

## Design Patterns

Implementation of six design patterns in Java:

- Strategy
- Chain of Responsibility
- Builder
- Proxy
- Decorator
- Adapter

Each pattern is implemented in a separate package and demonstrated in `Main.java`.

## Implemented Patterns

### Strategy
Allows changing an object's behavior algorithm at runtime.

In this project, it is used to select a payment method:
- card payment;
- cash payment.

### Chain of Responsibility
Passes a request through a sequence of handlers.

The implemented chain includes:
- authentication;
- authorization;
- validation.

### Builder
Allows step-by-step construction of an object with multiple parameters.

In this project, it is used to create a `User` object.

### Proxy
Provides a surrogate object that controls access to another object.

In this project, it demonstrates lazy image loading.

### Decorator
Allows adding additional behavior to an object dynamically.

The basic notification is extended with:
- SMS notifications;
- Telegram notifications.

### Adapter
Allows classes with incompatible interfaces to work together.

In this project, `PrinterAdapter` adapts `LegacyPrinter` to the `Printer` interface.