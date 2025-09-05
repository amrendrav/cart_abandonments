# Project Structure: Cart Abandonments Agent

This document describes the structure and key components of the Cart Abandonments agent project.

## Directory Layout

```
cart_abandonments/
├── CODE_OF_CONDUCT.md
├── LICENSE
├── mvnw, mvnw.cmd
├── pom.xml
├── README.md
├── PROJECT_STRUCTURE.md
├── scripts/
│   ├── README.md
│   ├── shell.cmd, shell.sh
│   └── support/
│       ├── agent.bat, agent.sh
│       └── check_env.bat, check_env.sh
├── src/
│   ├── main/
│   │   ├── kotlin/
│   │   │   └── com/retail/
│   │   │       ├── Cart_abandonmentsApplication.kt
│   │   │       ├── agent/
│   │   │       │   ├── AchievesGoal.kt
│   │   │       │   ├── CartRecoveryAgent.kt
│   │   │       │   ├── CustomerInsights.kt
│   │   │       │   ├── Incentive.kt
│   │   │       │   ├── PromptRunner.kt
│   │   │       │   ├── RecoveryMessage.kt
│   │   │       │   ├── ToolConfiguration.kt
│   │   │       │   ├── ToolGroup.kt
│   │   │       │   └── WriteAndReviewAgent.kt
│   │   │       ├── domain/
│   │   │       │   ├── AbandonedCart.kt
│   │   │       │   ├── CustomerProfile.kt
│   │   │       │   ├── RecoveryResult.kt
│   │   │       │   └── RecoveryStrategy.kt
│   │   │       └── service/
│   │   │           ├── CampaignService.kt
│   │   │           ├── CartService.kt
│   │   │           ├── CartServiceImpl.kt
│   │   │           ├── CustomerService.kt
│   │   │           └── CustomerServiceImpl.kt
│   │   └── resources/
│   │       ├── application.properties
│   │       └── prompts/
│   │           └── README.md
│   └── test/
│       ├── kotlin/
│       │   └── com/retail/agent/
│       │       ├── CartRecoveryAgentTest.kt
│       │       └── WriteAndReviewAgentTest.kt
│       └── resources/
├── target/
│   ├── Cart_abandonments-0.1.0-SNAPSHOT.jar
│   └── ...
└── wrapper/
    └── maven-wrapper.properties
```

## Key Components

### Agents
- **CartRecoveryAgent.kt**: Main agent for cart abandonment recovery, orchestrates detection, analysis, personalization, and campaign execution.
- **WriteAndReviewAgent.kt**: Example agent for story generation and review, demonstrates Embabel agent patterns.

### Domain Models
- **AbandonedCart.kt**: Represents an abandoned cart and its context.
- **CustomerProfile.kt**: Customer data and preferences.
- **RecoveryResult.kt, RecoveryStrategy.kt**: Campaign execution results and strategies.

### Services
- **CartService, CustomerService, CampaignService**: Interfaces and implementations for business logic and data access.

### Tool Integration
- **ToolConfiguration.kt**: Spring configuration for Embabel tool groups (Email, SMS, Analytics).
- **ToolGroup.kt**: Tool group definitions for agent actions.

### Testing
- **CartRecoveryAgentTest.kt, WriteAndReviewAgentTest.kt**: Unit tests using Embabel Testing Framework and Mockito.

### Application
- **Cart_abandonmentsApplication.kt**: Spring Boot application entry point.

### Resources
- **application.properties**: Spring Boot and agent configuration.
- **prompts/**: Prompt templates and documentation for LLM interactions.

## Build & Run
- Use Maven (`mvnw`) to build, test, and run the project.
- Main entry point: `Cart_abandonmentsApplication.kt`
- Tests: `mvn test`

## Extending the Project
- Add new agents in `src/main/kotlin/com/retail/agent/`
- Add new domain models in `src/main/kotlin/com/retail/domain/`
- Add new services in `src/main/kotlin/com/retail/service/`
- Add new tool integrations in `ToolConfiguration.kt`
- Add new tests in `src/test/kotlin/com/retail/agent/`

## License
See `LICENSE` for details.

