# Cart Abandonments Agent

## Overview
This project implements an intelligent agent for recovering abandoned shopping carts using Embabel's annotation-based agent framework and Spring Boot. The agent detects abandoned carts, analyzes customer behavior, generates personalized recovery messages, and orchestrates multi-channel campaign delivery (email, SMS, etc.).

## Features
- **Detection:** Queries abandoned carts from the cart service.
- **Analysis:** Uses LLMs to understand abandonment patterns and customer context.
- **Personalization:** Generates targeted recovery messages for each customer.
- **Execution:** Orchestrates campaign delivery using tool integrations (Email, SMS, Analytics).
- **Extensible:** Easily add new agents, services, and tool integrations.
- **Tested:** Includes unit tests using Embabel Testing Framework and Mockito.

## Technologies
- Kotlin
- Spring Boot
- Embabel Agent Framework
- JUnit & Mockito
- Maven

## Getting Started
1. **Clone the repository:**
   ```sh
   git clone https://github.com/amrendrav/cart_abandonments.git
   cd cart_abandonments
   ```
2. **Build the project:**
   ```sh
   ./mvnw clean install
   ```
3. **Run the application:**
   ```sh
   ./mvnw spring-boot:run
   ```
4. **Run tests:**
   ```sh
   ./mvnw test
   ```

## Project Structure
See [PROJECT_STRUCTURE.md](PROJECT_STRUCTURE.md) for a detailed breakdown of the directory layout and key files.

## How It Works
- **Agents** are defined in `src/main/kotlin/com/retail/agent/` using Embabel annotations.
- **Services** provide business logic and data access.
- **Tool integrations** (Email, SMS, Analytics) are configured in `ToolConfiguration.kt`.
- **Domain models** represent carts, customers, and campaign results.
- **Tests** validate agent actions and integrations.

## Extending the Agent
- Add new agent actions using Embabel's `@Action` annotation.
- Integrate new tools by adding beans to `ToolConfiguration.kt`.
- Add new domain models and services as needed.
- Write tests in `src/test/kotlin/com/retail/agent/`.

## License
See [LICENSE](LICENSE) for details.

## Contact
For questions or contributions, open an issue or pull request on GitHub.

