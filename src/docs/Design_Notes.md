# DESIGN NOTES

## Why did you use ArrayList instead of an array?

Using an array would work, but it’s restrictive.

Key reasons for choosing ArrayList:

Dynamic size
Arrays are fixed in size (new Student[100]). If you exceed that, you’re stuck.
ArrayList grows automatically as you add elements.
Ease of operations
With arrays, you manually handle:
shifting elements on delete
tracking current size
ArrayList already provides:
add()
remove()
get()

Choosing ArrayList for flexibility, maintainability, and less manual work.

## Where did you use static members and why?

Utility class IdGenerator, Constants

No need to create object every time
Stateless behavior → same for all users
Shared across all objects
Memory efficient (single copy)

data/behavior is common to all objects and doesn’t depend on instance state.

## Where did you use inheritance and what did you gain?

Code Reusability
name and age reused in Student
Avoid duplication
A Student is a Person
Makes design more logical and scalable
Change in Person reflects in all subclasses
Inheritance helped in achieveing:
Reusability
Cleaner design
Scalability