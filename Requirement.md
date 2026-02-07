database
  -noSQl
    -mongoo

frontend
  - react

backend
  - node
[
provider
- 

validator
- 
]

user 1 [linkedin , whatsapp, mail , call]
user 2 [linkedin , whatsapp, call]
user 3 [call]

- decide the mode priority for the system [ priority decision making system ]
  -- user - 
  input - [linkedin , mail , whatsapp, , call]
  output - [linkedin , whatsapp, mail , call]

user - [targeted] { name, email, phone, type:"", what is tone commnunication, sequence of Communication : [] }
  - decide the mode of communication
      - input : 
        1. [linkedin , whatsapp, mail , call] {priority: ""(int), executeAfter:"" (in sec), status:""<new, inProgress, fulfilled>}
      
      user - type
      commnunication - type


      for ( Sequence seq : sequenceOfCommunication) {
        decideTemplate(userTone, platform);

        // Decide based on Execute After condition
        pushToQueue();
        // else
          table
            decide entity will sit - a timestamp to it
      }

      NotificationExecutor () {
        listen to queue and executes it.

        - log for every outrech audit
      }

  - decide template
     - what is tone commnunication input from user object

     - AI useCase to decide template




     - Push to Queue

  - do sending part
    - amazon SQS

-- Under lying Asumption
    - user will set workflow for system


#problem
- we want to send notification to users on linkedin / mail / insta




User 
{
  standard details ,
  toneOfCcomm: ""
}

User_Seq : {
  Squence: [linkedin , whatsapp, mail , call],
  user:
  status:
}


LinkedIn 
{
  template: "body",
}
whatsapp{
body: "",
}
.
.
.




Agent Table
{
  job id:
  job time:
  time to execute
  status
}




worflow
  - agent
    - business logs
    - function logic
    - repositry layer




reachout/
│
├── build.gradle
├── settings.gradle
├── README.md
│
└── src/
    ├── main/
    │   ├── java/com/reachout/
    │   │
    │   │── ReachoutApplication.java
    │   │
    │   ├── config/              # Config classes
    │   │   ├── OpenAIConfig.java
    │   │   ├── DatabaseConfig.java
    │   │   ├── AsyncConfig.java
    │   │   └── SecurityConfig.java (future)
    │   │
    │   ├── controller/          # REST APIs
    │   │   ├── WorkflowController.java
    │   │   └── PredictionController.java
    │   │
    │   ├── service/
    │   │   ├── workflow/
    │   │   │   ├── WorkflowService.java
    │   │   │   └── WorkflowOrchestrator.java
    │   │   │
    │   │   ├── ai/
    │   │   │   ├── OpenAIService.java
    │   │   │   ├── PromptBuilder.java
    │   │   │   └── PredictionService.java
    │   │   │
    │   │   └── common/
    │   │       └── AuditService.java
    │   │
    │   ├── repository/          # DB layer
    │   │   ├── WorkflowRepository.java
    │   │   └── PredictionRepository.java
    │   │
    │   ├── entity/              # JPA entities
    │   │   ├── Workflow.java
    │   │   ├── PredictionLog.java
    │   │   └── UserSession.java
    │   │
    │   ├── dto/
    │   │   ├── request/
    │   │   └── response/
    │   │
    │   ├── client/              # External integrations
    │   │   └── OpenAIClient.java
    │   │
    │   ├── workflow/            # Future workflow engine
    │   │   ├── engine/
    │   │   ├── steps/
    │   │   └── handlers/
    │   │
    │   ├── exception/
    │   │   ├── GlobalExceptionHandler.java
    │   │   └── CustomExceptions.java
    │   │
    │   ├── util/
    │   │   ├── JsonUtil.java
    │   │   └── DateUtil.java
    │   │
    │   └── constants/
    │       └── AppConstants.java
    │
    └── resources/
        ├── application.yml
        ├── application-dev.yml
        ├── application-prod.yml
        └── db/migration/       # Flyway/Liquibase (recommended)
