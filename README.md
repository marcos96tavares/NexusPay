# NexusPay – Distributed Payment Orchestration System

## Overview

**NexusPay** is a backend payment orchestration system designed to simulate how modern payment gateways process transactions reliably at scale.

The project focuses on building a **fault-tolerant, event-driven payment pipeline** that prevents duplicate charges, processes asynchronous provider updates, and notifies merchant systems when payment status changes.

The system architecture demonstrates patterns commonly used in modern fintech platforms such as **Stripe**, **Adyen**, and **PayPal**.

The goal of this project is to showcase strong backend engineering practices including:

* Idempotent APIs
* Event-driven architecture
* External payment provider abstraction
* Webhook processing
* Distributed system scalability patterns
* Load testing and performance validation

---

# Architecture

The system follows a layered architecture combined with an **event-driven processing model**.

## High-Level Flow

Client systems initiate payments through a REST API. The payment request is validated, processed, and forwarded to an external payment provider. Provider responses are received asynchronously through webhooks and processed via an event streaming system.

```
Client
  │
  ▼
Payment Controller
  │
  ▼
Idempotency Layer (Redis)
  │
  ▼
Payment Service
  │
  ▼
Database
  │
  ▼
Provider Adapter
  │
  ▼
External Payment Provider
  │
  ▼
Webhook Handler
  │
  ▼
Event Streaming (Kafka)
  │
  ▼
Notification Service
  │
  ▼
Merchant Webhook
```

---

# Core Features

## Payment API

The system exposes a RESTful API for initiating and retrieving payments.

Example endpoints:

```
POST /payments
GET /payments/{paymentId}
```

Payment requests include an **Idempotency Key** to ensure that duplicate requests cannot create duplicate transactions.

---

## Idempotency Protection

The API requires the header:

```
X-Idempotency-Key
```

The idempotency layer stores request fingerprints in **Redis** to prevent duplicate charges.

If the same request is sent multiple times within the allowed window, the previously stored response is returned instead of creating a new transaction.

---

## Provider Adapter Pattern

Payment providers are integrated through a provider abstraction layer.

This makes the system **provider-agnostic**, allowing new providers to be added without changing core business logic.

Example provider implementations:

* Stripe
* PayPal

---

## Webhook Processing

External payment providers send asynchronous status updates through webhooks.

Example events:

* payment_authorized
* payment_captured
* payment_failed

Webhook events are validated, parsed, and published to the event streaming system.

---

## Event-Driven Processing

Webhook events are published to **Apache Kafka** to enable asynchronous processing.

Kafka allows multiple services to react to payment events independently.

Example consumers:

* Payment Event Processor
* Notification Service
* Analytics Service

---

## Merchant Notification System

After a payment status change is processed, merchant systems are notified via outbound webhooks.

Example notification payload:

```
{
  "payment_id": "pay_123",
  "status": "CAPTURED",
  "timestamp": "2026-03-15T12:30:00Z"
}
```

---

# Technology Stack

## Backend

* Java 17
* Spring Boot

## Database

* MySQL

## Caching and Idempotency

* Redis

## Event Streaming

* Apache Kafka

## Containerization

* Docker

## Load Testing

* k6

---

# Project Structure

```
src/main/java/com/nexuspay

controller/
    PaymentController
    WebhookController

service/
    PaymentService
    IdempotencyService
    NotificationService

provider/
    PaymentProviderAdapter
    StripeProviderAdapter

repository/
    PaymentRepository
    IdempotencyRepository

entity/
    PaymentEntity
    IdempotencyKeyEntity

dto/
    CreatePaymentRequest
    PaymentResponse
    WebhookEventDTO
    NotificationEventDTO

kafka/
    PaymentEventProducer
    PaymentEventConsumer

webhook/
    WebhookService

config/
    KafkaConfig
    RedisConfig
    ProviderConfig

exception/
    PaymentException
    ProviderException
    IdempotencyException
```

---

# Payment Lifecycle

Payments move through a defined state machine.

```
PENDING
   │
   ▼
AUTHORIZED
   │
   ▼
CAPTURED
```

Failure states:

```
PENDING → FAILED
AUTHORIZED → FAILED
```

Every state transition is persisted in the database.

---

# Scalability Design

The system architecture is designed to support high traffic volumes through the following mechanisms:

**Stateless API Servers**

Multiple API instances can run behind a load balancer.

**Distributed Cache**

Idempotency checks are handled by **Redis**, which provides low-latency lookups.

**Event Streaming**

Payment events are processed asynchronously using **Apache Kafka**, allowing services to scale independently.

**Provider Abstraction**

External provider integrations are isolated behind adapter interfaces.

---

# Load Testing

To simulate high request volumes, load testing is performed using **k6**.

Example test configuration:

```
Virtual Users: 500
Test Duration: 60 seconds
Endpoint: POST /payments
```

Example results:

```
Total Requests: 30,000
Average Latency: 95ms
Error Rate: 0%
```

These tests validate the system's ability to handle concurrent payment requests.

---

# Running the Project

## Clone the repository

```
git clone https://github.com/marcos96tavares/nexuspay.git
```

## Start dependencies

```
docker-compose up -d
```

Services started:

* MySQL
* Redis
* Kafka

## Run the application

```
./mvnw spring-boot:run
```

---

# Example Payment Request

```
POST /payments
```

Headers

```
X-Idempotency-Key: 8d9f4e6c-b3c2-4a32-9b2d-123456789abc
```

Body

```
{
  "amount": 250.00,
  "currency": "USD",
  "payment_method_token": "tok_visa",
  "merchant_id": "merchant_001"
}
```

---

# Future Improvements

Potential extensions for the system:

* Payment ledger service
* Fraud detection service
* Distributed tracing
* Advanced retry mechanisms
* Multi-provider routing
* Dead-letter queue processing

---

# Learning Goals

This project demonstrates understanding of:

* Distributed system design
* Event-driven architectures
* Payment processing workflows
* Idempotent API design
* Asynchronous processing patterns
* High-throughput backend services

---

