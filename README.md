# Docker Wrapper Language (Dwrap)

A Domain-Specific Modelling Language (DSML) for defining Docker Compose architectures with design-time validation and automated code generation.

## Overview
In modern software development, orchestrating microservices using tools like Docker Compose can be highly repetitive and prone to structural errors. **Dwrap** simplifies this process by providing a high-level, declarative abstraction. It allows developers to focus on the architecture and relationships between services rather than the low-level, heavily nested YAML syntax. 

By shifting error detection from runtime to design time, Dwrap provides real-time feedback in the IDE, ensuring the infrastructure is logically sound before the YAML file is ever generated.

## Syntax Example
Dwrap replaces nested YAML blocks with a flattened, English-like structure featuring strict cross-referencing. Create a `.dwrap` file (e.g., `example.dwrap`) with the following syntax:

```dwrap
Service Backend type: NodeApp exposing port: 8080
Service Database type: Postgres exposing port: 5432

Backend depends on Database
Backend maps to host port 80
```

## Features

### 1. Static Semantic Validations
The Xtext-based editor provides real-time validation to catch common infrastructure errors instantly:
* **Name Uniqueness:** Ensures all services have unique identifiers, preventing silent overwriting issues common in standard YAML.
* **Host Port Conflicts:** Analyses all mapping statements to prevent multiple distinct services from attempting to bind to the same host port.
* **Self-Reference Prevention:** A foundational check ensuring a service cannot logically depend on itself.
* **Cyclic Dependencies:** Uses depth-first search to traverse the dependency tree and detect circular loops (e.g., A -> B -> A), preventing Docker boot hangs.
* **Reachability Analysis:** Flags isolated services with a warning if they are not connected to the wider architecture via dependencies or active port mappings.

### 2. Automated Code Generation
Dwrap utilises an Xtend-based Model-to-Text (M2T) compiler. When you save a valid `.dwrap` file, the generator dynamically aggregates the flattened statements and automatically produces a standard `docker-compose-<filename>.yml` configuration file in the `src-gen` folder.

Generated `docker-compose.yml` structure for the example above:
```yaml
version: '3'
services:
  backend:
    image: nodeapp
    ports:
      - "80:8080"
    depends_on:
      - database
  database:
    image: postgres
```

## How to Run
1. Launch the secondary **Eclipse Runtime instance** (`Run As -> Eclipse Application`).
2. Create a new **General Project** in the runtime workspace.
3. Create a new file with the `.dwrap` extension.
4. Define your container architecture using the Dwrap syntax.
5. Upon saving, check the `src-gen` folder for your automatically generated `docker-compose.yml` file, ready to be deployed with `docker-compose up`.

## How to Run Tests
1. In the main Eclipse IDE (not the runtime instance), open the **Project Explorer** and locate the `org.xtext.example.dockerwrapper.tests` project.
2. Navigate through the `src/` folder to find the test classes (e.g., inside the `org.xtext.example.dockerwrapper.tests` package).
3. Right-click on a specific test class (or right-click the entire `tests` project).
4. Select **Run As** -> **JUnit Plg-in Test **.
5. The **JUnit** view will open automatically, displaying the execution progress and a green bar if all test cases pass successfully.
