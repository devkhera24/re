# ReArc Enterprise Architecture - Microservices with gRPC

## Architecture Overview

ReArc is designed as a **distributed microservices architecture** with **gRPC communication**, **event-driven orchestration**, and **pluggable components** for maximum flexibility and scalability.

```
┌─────────────────────────────────────────────────────────────────────────────────┐
│                            API Gateway Layer                                    │
│  [REST API] [GraphQL] [WebSocket] [gRPC Gateway]                                │
└──────────────────────────┬──────────────────────────────────────────────────────┘
                           │
┌──────────────────────────▼──────────────────────────────────────────────────────┐
│                    Orchestration Service                                        │
│  ┌─────────────────────────────────────────────────────────────────────────────┐│
│  │ NarrativeWorkflowOrchestrator                                               ││
│  │ • Async Task Coordination • Timeout Management • Error Handling             ││
│  │ • SLA Monitoring (10-min deadline) • Circuit Breaker • Retry Logic          ││
│  └─────────────────────────────────────────────────────────────────────────────┘│
└────┬─────────────┬─────────────┬─────────────┬─────────────┬──────────────────────┘
     │ gRPC        │ gRPC        │ gRPC        │ gRPC        │ Events
┌────▼────┐  ┌─────▼────┐  ┌─────▼────┐  ┌─────▼────┐  ┌─────▼─────┐
│Citation │  │LLM       │  │Chain     │  │Aggregator│  │Persistence│
│Service  │  │Service   │  │Processor │  │Service   │  │Service    │
└─────────┘  └──────────┘  └──────────┘  └──────────┘  └───────────┘
```

---

## Core Services Architecture

### 1. **Citation Service** (Microservice)
**Responsibility:** Fetch citation URLs from Perplexity API

```
┌─────────────────────────────────────────────────────────────┐
│                    Citation Service                         │
├─────────────────────────────────────────────────────────────┤
│ gRPC Endpoints:                                             │
│ • FetchCitations(topic) → CitationsList                     │
│ • ValidateCitation(url) → ValidationResult                  │
├─────────────────────────────────────────────────────────────┤
│ Internal Components:                                        │
│ ┌──────────────────┐ ┌─────────────────┐                   │
│ │PerplexityAdapter │ │UrlValidator     │                   │
│ │• Rate Limiting   │ │• Content Check  │                   │
│ │• API Resilience  │ │• Relevance Score│                   │
│ └──────────────────┘ └─────────────────┘                   │
│                                                             │
│ ┌──────────────────┐ ┌─────────────────┐                   │
│ │CitationRepository│ │ Cache Layer     │                   │
│ │• Store metadata  │ │• Redis Cache    │                   │
│ │• Deduplication   │ │• TTL Management │                   │
│ └──────────────────┘ └─────────────────┘                   │
└─────────────────────────────────────────────────────────────┘
```

### 2. **LLM Service** (Microservice)
**Responsibility:** Unified LLM interaction layer with provider abstraction

```
┌─────────────────────────────────────────────────────────────┐
│                      LLM Service                            │
├─────────────────────────────────────────────────────────────┤
│ gRPC Endpoints:                                             │
│ • GenerateContext(citation) → ContextResponse              │
│ • EnhanceContent(content) → EnhancedContent                 │
│ • GenerateCode(description) → CodeBlock                     │
│ • SummarizePoints(points) → Summary                         │
├─────────────────────────────────────────────────────────────┤
│ LLM Provider Abstraction Layer:                             │
│ ┌─────────────────────────────────────────────────────────┐ │
│ │              LLMClientInterface                         │ │
│ │                       │                                 │ │
│ │  ┌─────────────────┐  │  ┌─────────────────┐           │ │
│ │  │PerplexityClient │  │  │  LLaMA3Client   │           │ │
│ │  │• HTTP REST      │  │  │• gRPC/vLLM      │           │ │
│ │  │• Langchain4j    │  │  │• Langchain4j    │           │ │
│ │  └─────────────────┘  │  └─────────────────┘           │ │
│ └─────────────────────────────────────────────────────────┘ │
│                                                             │
│ Strategy & Routing:                                         │
│ ┌─────────────────┐ ┌─────────────────┐                    │
│ │LLMRouter        │ │PromptOptimizer  │                    │
│ │• Load Balancing │ │• Template Mgmt  │                    │
│ │• A/B Testing    │ │• Context Window │                    │
│ │• Fallback Logic │ │• Token Counting │                    │
│ └─────────────────┘ └─────────────────┘                    │
└─────────────────────────────────────────────────────────────┘
```

### 3. **Chain Processor Service** (Microservice)
**Responsibility:** Chain-of-Table processing with pluggable stages

```
┌─────────────────────────────────────────────────────────────┐
│                 Chain Processor Service                     │
├─────────────────────────────────────────────────────────────┤
│ gRPC Endpoints:                                             │
│ • ProcessCitation(citation) → ProcessedCitation            │
│ • ExecuteChain(citation, stages) → ChainResult             │
├─────────────────────────────────────────────────────────────┤
│ Chain-of-Table Pipeline:                                    │
│ ┌─────────────────────────────────────────────────────────┐ │
│ │                TableStage Interface                     │ │
│ │         process(Citation) → Citation                    │ │
│ │                     │                                   │ │
│ │ ┌─────────────┐ ┌─────────────┐ ┌─────────────┐        │ │
│ │ │ContextGen   │ │ContentEnrich│ │CodeEnhancer │        │ │
│ │ │ Stage       │ │ Stage       │ │ Stage       │        │ │
│ │ └─────────────┘ └─────────────┘ └─────────────┘        │ │
│ │                     │                                   │ │
│ │ ┌─────────────┐ ┌─────────────┐ ┌─────────────┐        │ │
│ │ │Summarizer   │ │PointRefiner │ │CustomStage  │        │ │
│ │ │Stage        │ │ Stage       │ │(Pluggable)  │        │ │
│ │ └─────────────┘ └─────────────┘ └─────────────┘        │ │
│ └─────────────────────────────────────────────────────────┘ │
│                                                             │
│ Pipeline Engine:                                            │
│ ┌─────────────────┐ ┌─────────────────┐                    │
│ │ChainExecutor    │ │StageRegistry    │                    │
│ │• Async Execution│ │• Dynamic Loading│                    │
│ │• Error Recovery │ │• Version Control│                    │
│ │• Progress Track │ │• A/B Testing    │                    │
│ └─────────────────┘ └─────────────────┘                    │
└─────────────────────────────────────────────────────────────┘
```

### 4. **Aggregator Service** (Microservice)
**Responsibility:** Combine 3 citations per subtopic into narrative articles

```
┌─────────────────────────────────────────────────────────────┐
│                   Aggregator Service                        │
├─────────────────────────────────────────────────────────────┤
│ gRPC Endpoints:                                             │
│ • AggregateSubtopic(citations[3]) → NarrativeArticle       │
│ • GenerateStoryNarrative(content) → StoryFormat            │
│ • AddCodeSamples(article) → EnhancedArticle                │
├─────────────────────────────────────────────────────────────┤
│ Aggregation Engine:                                         │
│ ┌─────────────────────────────────────────────────────────┐ │
│ │              SubtopicAggregator                         │ │
│ │                       │                                 │ │
│ │ ┌─────────────────┐ ┌─────────────────┐                │ │
│ │ │ContentMerger    │ │NarrativeBuilder │                │ │
│ │ │• Deduplication  │ │• Story Flow     │                │ │
│ │ │• Conflict Resolu│ │• Transition Mgmt│                │ │
│ │ └─────────────────┘ └─────────────────┘                │ │
│ │                       │                                 │ │
│ │ ┌─────────────────┐ ┌─────────────────┐                │ │
│ │ │CodeSampleGen    │ │QualityAssurance │                │ │
│ │ │• Syntax Highlight│ │• Readability    │                │ │
│ │ │• Best Practices │ │• Coherence Check│                │ │
│ │ └─────────────────┘ └─────────────────┘                │ │
│ └─────────────────────────────────────────────────────────┘ │
│                                                             │
│ Template Engine:                                            │
│ ┌─────────────────┐ ┌─────────────────┐                    │
│ │StoryTemplates   │ │OutputFormatters │                    │
│ │• Intro/Body/End │ │• Markdown       │                    │
│ │• Code Blocks    │ │• HTML           │                    │
│ │• Transitions    │ │• JSON           │                    │
│ └─────────────────┘ └─────────────────┘                    │
└─────────────────────────────────────────────────────────────┘
```

### 5. **Persistence Service** (Microservice)
**Responsibility:** Asynchronous data persistence with event-driven updates

```
┌─────────────────────────────────────────────────────────────┐
│                  Persistence Service                        │
├─────────────────────────────────────────────────────────────┤
│ gRPC Endpoints:                                             │
│ • SaveArticle(article) → SaveResult                        │
│ • SaveCitation(citation) → SaveResult                      │
│ • GetProcessingStatus(id) → Status                         │
├─────────────────────────────────────────────────────────────┤
│ Event Handlers:                                             │
│ ┌─────────────────────────────────────────────────────────┐ │
│ │            Event-Driven Persistence                     │ │
│ │ • ArticleGenerated → Save to DB                         │ │
│ │ • CitationProcessed → Update Status                     │ │
│ │ • ProcessingFailed → Save Error Log                     │ │
│ └─────────────────────────────────────────────────────────┘ │
│                                                             │
│ Storage Layer:                                              │
│ ┌─────────────────┐ ┌─────────────────┐                    │
│ │Primary Database │ │Cache Layer      │                    │
│ │• PostgreSQL     │ │• Redis          │                    │
│ │• Document Store │ │• Session Cache  │                    │
│ │• Time Series    │ │• Query Cache    │                    │
│ └─────────────────┘ └─────────────────┘                    │
│                                                             │
│ ┌─────────────────┐ ┌─────────────────┐                    │
│ │File Storage     │ │Search Index     │                    │
│ │• Generated Docs │ │• ElasticSearch  │                    │
│ │• Code Samples   │ │• Full Text      │                    │
│ │• Artifacts      │ │• Faceted Search │                    │
│ └─────────────────┘ └─────────────────┘                    │
└─────────────────────────────────────────────────────────────┘
```

---

## Orchestration & Event Flow

### **Workflow Orchestrator Service**
**Central coordination with async task management**

```
┌─────────────────────────────────────────────────────────────┐
│              Workflow Orchestrator Service                  │
├─────────────────────────────────────────────────────────────┤
│ Core Responsibilities:                                      │
│ • Topic Request Processing                                  │
│ • Async Task Coordination                                   │
│ • 10-minute SLA Enforcement                                 │
│ • Error Handling & Retry Logic                             │
│ • Progress Tracking & Monitoring                           │
├─────────────────────────────────────────────────────────────┤
│ Workflow Engine:                                            │
│ ┌─────────────────────────────────────────────────────────┐ │
│ │                WorkflowDefinition                       │ │
│ │                                                         │ │
│ │ 1. Fetch Citations (Parallel)                           │ │
│ │    └─► Citation Service (gRPC)                          │ │
│ │                                                         │ │
│ │ 2. Process Citations (Parallel per citation)            │ │
│ │    └─► Chain Processor Service (gRPC)                   │ │
│ │         └─► LLM Service (gRPC)                          │ │
│ │                                                         │ │
│ │ 3. Group by Subtopics (Auto-grouping)                   │ │
│ │    └─► Internal Logic                                   │ │
│ │                                                         │ │
│ │ 4. Aggregate Subtopics (Parallel per group)             │ │
│ │    └─► Aggregator Service (gRPC)                        │ │
│ │         └─► LLM Service (gRPC)                          │ │
│ │                                                         │ │
│ │ 5. Persist Results (Async Event)                        │ │
│ │    └─► Event Bus → Persistence Service                  │ │
│ └─────────────────────────────────────────────────────────┘ │
│                                                             │
│ Execution Management:                                       │
│ ┌─────────────────┐ ┌─────────────────┐                    │
│ │TimeoutManager   │ │ProgressTracker │                    │
│ │• 10-min deadline│ │• Real-time stats│                    │
│ │• Auto-cleanup   │ │• WebSocket push │                    │
│ │• Circuit Breaker│ │• Metrics export │                    │
│ └─────────────────┘ └─────────────────┘                    │
└─────────────────────────────────────────────────────────────┘
```

### **Async Execution Flow**

```mermaid
graph TD
    A[Topic Request] --> B[Orchestrator]
    B --> C[Fetch Citations]
    B --> D[Start Timeout Timer]
    
    C --> E[Citation 1]
    C --> F[Citation 2]
    C --> G[Citation N]
    
    E --> H[Chain Process 1]
    F --> I[Chain Process 2]
    G --> J[Chain Process N]
    
    H --> K[Group by Subtopic]
    I --> K
    J --> K
    
    K --> L[Subtopic 1<br/>3 citations]
    K --> M[Subtopic 2<br/>3 citations]
    K --> N[Subtopic N<br/>3 citations]
    
    L --> O[Aggregate 1]
    M --> P[Aggregate 2]
    N --> Q[Aggregate N]
    
    O --> R[Final Article]
    P --> R
    Q --> R
    
    R --> S[Persist to DB]
    R --> T[Notify Client]
    
    D --> U{Timeout?}
    U -->|Yes| V[Cleanup & Return Partial]
    U -->|No| W[Continue Processing]
```

---

## 🔌 Integration & Extensibility Design

### **Plugin Architecture**
```
┌─────────────────────────────────────────────────────────────┐
│                   Plugin Registry                           │
├─────────────────────────────────────────────────────────────┤
│ LLM Providers:                                              │
│ • PerplexityPlugin (HTTP REST)                              │
│ • LLaMAPlugin (gRPC/vLLM)                                   │
│ • OpenAIPlugin (HTTP REST) [Future]                        │
│ • ClaudePlugin (HTTP REST) [Future]                        │
├─────────────────────────────────────────────────────────────┤
│ Citation Sources:                                           │
│ • PerplexityCitationFetcher                                 │
│ • GoogleScholarFetcher [Future]                             │
│ • ArxivFetcher [Future]                                     │
│ • PubMedFetcher [Future]                                    │
├─────────────────────────────────────────────────────────────┤
│ Table Stages:                                               │
│ • ContextGenerationStage                                    │
│ • ContentEnhancementStage                                   │
│ • CodeEnhancementStage                                      │
│ • SummarizationStage                                        │
│ • CustomStageInterface [Extensible]                         │
├─────────────────────────────────────────────────────────────┤
│ Output Formats:                                             │
│ • MarkdownFormatter                                         │
│ • HTMLFormatter                                             │
│ • JSONFormatter                                             │
│ • PDFFormatter [Future]                                     │
└─────────────────────────────────────────────────────────────┘
```

### **Configuration Management**
```yaml
# application.yml - Service Configuration
rearc:
  orchestrator:
    timeout: 600000  # 10 minutes
    parallelism: 10
    retries: 3
    
  llm:
    default_provider: "llama3"
    providers:
      perplexity:
        endpoint: "https://api.perplexity.ai"
        model: "llama-3.1-sonar-huge-128k-online"
        timeout: 30000
      llama3:
        endpoint: "grpc://llama-service:9090"
        model: "meta-llama/Llama-3.1-405B"
        timeout: 45000
        
  chain:
    stages:
      - context_generation
      - content_enhancement
      - code_enhancement
      - summarization
    parallel_execution: true
    
  aggregation:
    citations_per_subtopic: 3
    story_mode: true
    include_code_samples: true
```

---

## Technology Stack & Dependencies

### **Core Technologies**
| Component | Technology | Version | Purpose |
|-----------|------------|---------|---------|
| Framework | Spring Boot | 3.2+ | Core application framework |
| LLM Integration | Langchain4j | Latest | LLM abstraction and chains |
| gRPC | Spring Boot gRPC | 2.15+ | Inter-service communication |
| Async Processing | Spring Async | Built-in | Parallel task execution |
| Event Bus | Spring Events | Built-in | Event-driven architecture |
| Database | PostgreSQL | 15+ | Primary data storage |
| Cache | Redis | 7+ | Caching and session storage |
| Search | Elasticsearch | 8+ | Full-text search capabilities |
| Monitoring | Micrometer | Built-in | Metrics and observability |
| Resilience | Resilience4j | 2.0+ | Circuit breaker and retries |

### **Deployment Architecture**
```
┌─────────────────────────────────────────────────────────────┐
│                    Container Orchestration                  │
│  ┌─────────────┐ ┌─────────────┐ ┌─────────────┐           │
│  │Kubernetes   │ │Docker       │ │Helm Charts  │           │
│  │• Auto-scale │ │• Containers │ │• Deployment │           │
│  │• Discovery  │ │• Multi-arch │ │• Config Mgmt│           │
│  └─────────────┘ └─────────────┘ └─────────────┘           │
├─────────────────────────────────────────────────────────────┤
│                    Service Mesh                             │
│  ┌─────────────┐ ┌─────────────┐ ┌─────────────┐           │
│  │Istio/Linkerd│ │Load Balancer│ │API Gateway  │           │
│  │• Traffic Mgmt│ │• gRPC LB    │ │• Rate Limit │           │
│  │• Security   │ │• Health Chk │ │• Auth       │           │
│  └─────────────┘ └─────────────┘ └─────────────┘           │
├─────────────────────────────────────────────────────────────┤
│                  Observability Stack                       │
│  ┌─────────────┐ ┌─────────────┐ ┌─────────────┐           │
│  │Prometheus   │ │Grafana      │ │Jaeger       │           │
│  │• Metrics    │ │• Dashboards │ │• Tracing    │           │
│  │• Alerting   │ │• Monitoring │ │• Debug      │           │
│  └─────────────┘ └─────────────┘ └─────────────┘           │
└─────────────────────────────────────────────────────────────┘
```

---

## gRPC Service Contracts

### **Core .proto Definitions**

```protobuf
// citation_service.proto
syntax = "proto3";
package rearc.citation;

service CitationService {
  rpc FetchCitations(CitationRequest) returns (CitationsResponse);
  rpc ValidateCitation(ValidateRequest) returns (ValidationResponse);
}

message CitationRequest {
  string topic = 1;
  int32 max_results = 2;
  repeated string domains = 3;
}

message CitationsResponse {
  repeated Citation citations = 1;
  string request_id = 2;
  int64 timestamp = 3;
}

message Citation {
  string url = 1;
  string title = 2;
  string summary = 3;
  double relevance_score = 4;
  string domain = 5;
}
```

```protobuf
// llm_service.proto
syntax = "proto3";
package rearc.llm;

service LLMService {
  rpc GenerateContext(ContextRequest) returns (ContextResponse);
  rpc EnhanceContent(EnhanceRequest) returns (EnhanceResponse);
  rpc GenerateCode(CodeRequest) returns (CodeResponse);
  rpc SummarizePoints(SummaryRequest) returns (SummaryResponse);
}

message ContextRequest {
  Citation citation = 1;
  string provider = 2;
  map<string, string> parameters = 3;
}

message ContextResponse {
  string context = 1;
  repeated string key_points = 2;
  string provider_used = 3;
  int32 tokens_used = 4;
}
```

```protobuf
// aggregator_service.proto
syntax = "proto3";
package rearc.aggregator;

service AggregatorService {
  rpc AggregateSubtopic(AggregationRequest) returns (NarrativeResponse);
  rpc GenerateStoryNarrative(StoryRequest) returns (StoryResponse);
}

message AggregationRequest {
  repeated ProcessedCitation citations = 1;
  string subtopic = 2;
  bool include_code_samples = 3;
  string narrative_style = 4;
}

message NarrativeResponse {
  string title = 1;
  string content = 2;
  repeated CodeBlock code_samples = 3;
  string subtopic = 4;
  double quality_score = 5;
}
```

---

## Key Benefits of This Architecture

### **1. Maximum Decoupling**
- Each service has a single responsibility
- Services communicate only through well-defined gRPC contracts
- Easy to swap implementations (LLM providers, databases, etc.)

### **2. Horizontal Scalability**
- Each service can be scaled independently
- gRPC supports load balancing and service discovery
- Kubernetes-native deployment

### **3. Extensibility**
- Plugin architecture for LLM providers
- Pluggable Chain-of-Table stages
- Easy to add new citation sources
- Multiple output formats supported

### **4. Reliability**
- Circuit breakers and retries built-in
- Timeout management with SLA enforcement
- Event-driven persistence prevents data loss
- Comprehensive monitoring and alerting

### **5. Developer Experience**
- Strong typing with Protocol Buffers
- Auto-generated client code
- Comprehensive testing capabilities
- Clear separation of concerns

---

##  Getting Started

### **1. Project Structure**
```
rearc-platform/
├── rearc-orchestrator/          # Main workflow orchestrator
├── rearc-citation-service/      # Citation fetching service
├── rearc-llm-service/          # LLM abstraction service
├── rearc-chain-processor/      # Chain-of-Table processing
├── rearc-aggregator-service/   # Narrative aggregation
├── rearc-persistence-service/  # Data persistence
├── rearc-api-gateway/          # External API gateway
├── rearc-proto/                # Shared protobuf definitions
├── rearc-common/               # Shared utilities
└── deployment/                 # Kubernetes manifests
```

### **2. Development Workflow**
1. **Define .proto contracts** in `rearc-proto/`
2. **Generate client stubs** for all services
3. **Implement service logic** using Spring Boot + Langchain4j
4. **Test individual services** with gRPC testing tools
5. **Integration testing** with all services running
6. **Deploy to Kubernetes** using Helm charts

This architecture ensures that ReArc is not just functional but also maintainable, scalable, and ready for enterprise deployment with maximum flexibility for future enhancements.