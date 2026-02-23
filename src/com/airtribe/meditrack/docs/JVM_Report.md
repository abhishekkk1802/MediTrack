## 3. Class Loader Subsystem

The **Class Loader** loads `.class` files into memory at runtime.

### Types of Class Loaders

1. **Bootstrap Class Loader**
    - Loads core Java classes (`java.lang`, `java.util`)
    - Written in native code

2. **Platform Class Loader**
    - Loads platform-specific libraries

3. **Application Class Loader**
    - Loads user-defined classes from classpath

### Class Loading Phases
- Loading
- Linking (Verification, Preparation, Resolution)
- Initialization

---

## 4. Runtime Data Areas

These are memory areas created when JVM starts.

### 4.1 Heap
- Stores objects and class instances
- Shared across threads
- Managed by Garbage Collector

### 4.2 Stack 
- stores method calls and local variables
- Each thread has its own stack
- Stack frame is created per method call

### 4.3 Method Area
- Stores class-level data:
- Static variables 
- Method bytecode 
- Runtime constant pool

### 4.4 Program Counter (PC) Register
- Stores address of the current instruction
- Each thread has its own PC register

### 5. Execution Engine
- The Execution Engine executes bytecode instructions.

**It contains**:

### 5.1 Interpreter
- Reads bytecode line by line
- Slower execution
- Good for quick startup

### 5.2 JIT Compiler (Just-In-Time Compiler)
- Converts frequently used bytecode into native machine code
- Improves performance
- Uses runtime profiling

### 5.3 Garbage Collector
- Automatically removes unused objects
- Frees heap memory
- Prevents memory leaks

### 6. JIT Compiler vs Interpreter
   Feature	Interpreter	JIT Compiler
   Speed	Slow	Fast
   Execution	Line by line	Compiled native code
   Startup	Faster	Slight delay
   Optimization	None	Runtime optimization
### 7. Write Once, Run Anywhere (WORA)

**Java follows the principle:**
- Write Once, Run Anywhere
**Explanation:**
- Java code is compiled into platform-independent bytecode
- JVM implementations exist for different OS
- Same bytecode runs on any system with JVM
