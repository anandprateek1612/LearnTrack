# JVM Basics

## What is JDK, JRE, JVM

- **JDK (Java Development Kit)**: A software development kit used to develop Java applications. It includes tools like the compiler (javac), debugger, and other utilities needed for creating Java programs.

- **JRE (Java Runtime Environment)**: The environment required to run Java applications. It includes the JVM and libraries necessary for executing Java bytecode.

- **JVM (Java Virtual Machine)**: The virtual machine that executes Java bytecode. It provides the runtime environment in which Java programs run.

## What is Bytecode

Bytecode is the intermediate representation of Java source code. When you compile a Java program with javac, it generates bytecode files (.class files) that are platform-independent. This bytecode is then interpreted or compiled just-in-time by the JVM to run on the target machine.

## What does "Write Once, Run Anywhere" Mean

The phrase "write once, run anywhere" refers to Java's ability to run the same compiled bytecode on any platform that has a JVM installed, without needing to recompile the source code for each platform. This is achieved because the JVM acts as an abstraction layer between the Java program and the underlying hardware and operating system.

For example, a Java program written on a Windows machine can be compiled once and then run on Linux, macOS, or any other system with a compatible JVM, making Java highly portable. This portability is one of the key features that makes Java popular for cross-platform development.
