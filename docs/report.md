<style>
  @page {
    size: A4;
    margin: 1in;
    margin-left: 1.2in; /* 1 inch left margin + 0.2 inch gutter */
    @bottom-center {
      content: counter(page);
    }
  }
  body {
    font-family: "Times New Roman", Times, serif;
    font-size: 12pt;
    line-height: 1.5;
    text-align: justify;
  }
  .mermaid svg {
    max-width: 100% !important;
    height: auto !important;
  }
  h1 {
    font-size: 18pt;
    font-weight: bold;
    text-transform: uppercase;
    text-align: center;
  }
  h2 {
    font-size: 16pt;
    font-weight: bold;
  }
  h3 {
    font-size: 14pt;
    font-weight: bold;
  }
  h4, h5, h6 {
    font-size: 12pt;
    font-weight: bold;
  }
  p, li, td, th, div {
    font-size: 12pt;
    font-family: "Times New Roman", Times, serif;
  }
  .table-heading {
    text-align: center;
    font-weight: bold;
    font-style: italic;
    margin-bottom: 8px;
  }
  .figure-heading {
    text-align: center;
    font-weight: bold;
    font-style: italic;
    margin-top: 8px;
    margin-bottom: 16px;
  }
  .page-break {
    page-break-after: always;
  }
  .center {
    text-align: center;
  }
</style>

<div class="center" style="margin-top: 30px; line-height: 1.6;">
  <img src="https://upload.wikimedia.org/wikipedia/en/thumb/5/54/Tribhuvan_University_Logo.svg/1200px-Tribhuvan_University_Logo.svg.png" width="120" style="margin-bottom: 20px;">
  
  <h2 style="margin: 0; font-size: 16pt;">TRIBHUVAN UNIVERSITY</h2>
  <p style="margin: 0; font-size: 14pt;">Office of the Dean</p>
  <p style="margin: 0; font-size: 14pt;">Faculty of Management</p>
  <p style="margin: 0; font-size: 14pt;">Kritipur, Kathmandu</p>
  
  <div style="font-size: 32pt; font-weight: 300; margin: 30px 0; letter-spacing: 15px;">|||</div>
  
  <p style="margin: 0; font-size: 14pt;">An Internship Report</p>
  <p style="margin: 0; font-size: 14pt;">On</p>
  <br>
  <h2 style="margin: 0; font-size: 16pt;">“Digital Wallet Fraud Detection System”</h2>
  <br>
  <p style="margin: 0; font-size: 14pt;">In partial fulfillment of requirement for the degree of</p>
  <p style="margin: 0; font-size: 14pt;">Bachelor of Information Management</p>
  <p style="margin: 0; font-size: 14pt;">(BIM)</p>

  <div style="font-size: 32pt; font-weight: 300; margin: 30px 0; letter-spacing: 15px;">|||</div>

  <p style="font-weight: bold; font-size: 14pt; margin: 0;">Submitted By:</p>
  <p style="margin: 0; font-size: 14pt;">Nishanta Koirala</p>
  <p style="margin: 0; font-size: 12pt;">Exam Roll No.: [Your Roll No]</p>
  <p style="margin: 0; font-size: 12pt;">TU Regd. No.: [Your Regd No]</p>
  <br>
  <p style="margin: 0; font-size: 14pt;">[Your College Name e.g., NCCS]</p>
  <p style="margin: 0; font-size: 12pt;">[College Address e.g., Paknajol, Kathmandu]</p>
  <p style="margin: 0; font-size: 12pt;">October, 2026</p>
</div>

<div class="page-break"></div>

# Recommendation Letter from the Intern Organization

*(Please attach the official recommendation/completion letter provided by Fonepay Payment Service Ltd. here. The letter should be printed on the company letterhead, signed by your supervisor or HR, and stamped.)*

<div class="page-break"></div>

# Recommendation Letter from the College

*(Please attach the official recommendation letter provided by your college/university coordinator here. It should confirm your eligibility and requirement for this internship program.)*

<div class="page-break"></div>

# Declaration

I hereby declare that this internship report entitled **"Digital Wallet Fraud Detection System"** submitted to [Your College/University Name] is an original record of my work carried out at **Fonepay Payment Service Ltd.** under the supervision of my industry supervisor. 

This report has been prepared in partial fulfillment of the requirements for my degree. I further declare that the work presented in this report has not been submitted in any other institution for the award of any other degree or diploma.

<br><br>
___________________________  
**Nishanta Koirala**  
Full Stack Developer Intern  
[Your College/University Name]  
Date: _______________  

<div class="page-break"></div>

# Approval Sheet

This is to certify that the internship report entitled **"Digital Wallet Fraud Detection System"** submitted by **Nishanta Koirala** has been examined and approved for the partial fulfillment of the requirements for the degree at [Your College/University Name].

<br><br>

**Approved By:**

<br><br>

___________________________  
**[Name of Supervisor]**  
Internship Supervisor  
[Your College/University Name]  
Date: _______________  

<br><br>

___________________________  
**[Name of HOD/Coordinator]**  
Head of Department / Program Coordinator  
[Your College/University Name]  
Date: _______________  

<br><br>

___________________________  
**[Name of External Examiner]**  
External Examiner  
Date: _______________  

<div class="page-break"></div>

# Acknowledgement

I would like to express my sincere gratitude to everyone who contributed to the successful completion of my internship and the preparation of this report. 

Foremost, I am deeply indebted to **Fonepay Payment Service Ltd.** for providing me with the opportunity to undertake this internship as a Full Stack Developer. The exposure to real-world fintech challenges and enterprise-grade software development has been invaluable.

I extend my heartfelt thanks to my industry supervisor at Fonepay for their continuous guidance, technical mentorship, and patient support throughout the development of the Digital Wallet Fraud Detection System. Their insights into financial security, concurrent systems, and modern web architectures significantly shaped my learning experience.

I also wish to express my gratitude to the faculty and administration of **[Your College/University Name]**, particularly my academic supervisor and the Head of the Department, for their academic support and for facilitating this internship program.

Lastly, I would like to thank my colleagues at Fonepay, my friends, and my family for their constant encouragement and motivation during this period.

<br>
**Nishanta Koirala**

<div class="page-break"></div>

# Abstract

The rapid growth of digital payment networks has necessitated advanced, real-time mechanisms to prevent financial fraud while maintaining high system availability and data consistency. This report details a three-month internship at Fonepay Payment Service Ltd., during which a comprehensive **Digital Wallet Fraud Detection System** was designed and developed as a prototype.

The project focused on building a robust, full-stack application using Java Spring Boot and Angular, supported by a MySQL database. Key technical achievements include the implementation of an ACID-compliant double-entry ledger with pessimistic concurrency locking, which ensures transaction integrity during concurrent operations. To address security concerns, a pluggable, rule-based fraud detection engine was developed. This engine evaluates transaction payloads in real-time against five independent behavioral signals: amount thresholds, transaction velocity, location anomalies, geographic mismatches, and device anomalies. 

Additionally, the system incorporates dynamic transaction limits based on Know Your Customer (KYC) verification tiers and features an administrative review workflow for transactions flagged as high-risk, moving beyond simple automated blocking. The development followed a phased approach, encompassing requirement analysis, UML and DFD process modeling, backend microservices architecture, and frontend integration. The resulting system successfully demonstrates how proactive fraud prevention can be seamlessly embedded into the core transaction pipeline of modern digital wallets.

*Keywords: Internship, Digital Wallet Fraud Detection System, Spring Boot, Angular, Double-Entry Ledger, Role-Based Access Control, Rule Engine*

<div class="page-break"></div>

# Table of Contents

1. [Preliminary Section](#)
   - [Recommendation Letter from the Intern Organization](#recommendation-letter-from-the-intern-organization)
   - [Recommendation Letter from the College](#recommendation-letter-from-the-college)
   - [Declaration](#declaration)
   - [Approval Sheet](#approval-sheet)
   - [Acknowledgement](#acknowledgement)
   - [Abstract](#abstract)
   - [List of Tables](#list-of-tables)
   - [List of Figures](#list-of-figures)
   - [Acronyms](#acronyms)
2. [Chapter 1: Introduction](#chapter-1-introduction)
   - [1.1 Background](#11-background)
   - [1.2 Focus of the Study](#12-focus-of-the-study)
   - [1.3 Statement of the Problem](#13-statement-of-the-problem)
   - [1.4 Objective of Study](#14-objective-of-study)
   - [1.5 Review of Literature](#15-review-of-literature)
   - [1.6 Limitation of the Study](#16-limitation-of-the-study)
3. [Chapter 2: Brief Introduction to the Industry](#chapter-2-brief-introduction-to-the-industry)
   - [2.1 Introduction to the IT Industry](#21-introduction-to-the-it-industry)
   - [2.2 Types of IT Companies](#22-types-of-it-companies)
   - [2.3 Fintech and Digital Payment Sector](#23-fintech-and-digital-payment-sector)
4. [Chapter 3: Brief Introduction to the Organization](#chapter-3-brief-introduction-to-the-organization)
   - [3.1 Introduction of the Organization](#31-introduction-of-the-organization)
   - [3.2 Goals and Objectives of the Organization](#32-goals-and-objectives-of-the-organization)
   - [3.3 Organizational Structure](#33-organizational-structure)
   - [3.4 Services Provided by the Organization](#34-services-provided-by-the-organization)
   - [3.5 Projects Done](#35-projects-done)
5. [Chapter 4: Activities Done](#chapter-4-activities-done)
   - [4.1 System Introduction / Description](#41-system-introduction--description)
   - [4.2 Weekly Activities Done at Internship Office](#42-weekly-activities-done-at-internship-office)
   - [4.3 System Analysis of the Project](#43-system-analysis-of-the-project)
   - [4.4 Full Stack Developer – Detailed Analysis](#44-full-stack-developer--detailed-analysis)
     - [4.4.a System Analysis](#44a-system-analysis)
     - [4.4.b Requirement Discovery: Use-Case Diagram](#44b-requirement-discovery-use-case-diagram)
     - [4.4.c Data Modeling: Database Design](#44c-data-modeling-database-design)
     - [4.4.d Process Modeling: UML Diagrams and DFD](#44d-process-modeling-uml-diagrams-and-dfd)
     - [4.4.e Feasibility Analysis](#44e-feasibility-analysis)
     - [4.4.f System Development](#44f-system-development)
     - [4.4.g System Implementation](#44g-system-implementation)
6. [Chapter 5: Conclusion and Recommendation](#chapter-5-conclusion-and-recommendation)
   - [5.1 Conclusion](#51-conclusion)
   - [5.2 Recommendation](#52-recommendation)
7. [Bibliography](#bibliography)
8. [Annexes](#annexes)

<div class="page-break"></div>

# List of Tables

- Table 2.1: Types of IT Companies
- Table 3.1: Services Provided by the Organization
- Table 4.1: System Summary
- Table 4.2: Weekly Activities Done at Internship Office
- Table 4.3: Functional Requirements
- Table 4.4: Non-Functional Requirements
- Table 4.5: Backend Module Breakdown
- Table 4.6: Economic Feasibility Estimate
- Table 4.7: Tools and Technologies Used
- Table 4.8: Test Types and Scope
- Table 4.9: Test Cases
- Table A.1: API Endpoint Summary
- Table A.2: Technology Version Matrix

<div class="page-break"></div>

# List of Figures

- Figure 1.1: Internship Gantt Chart
- Figure 3.1: Organizational Structure
- Figure 4.1: Use-Case Diagram (User)
- Figure 4.2: Use-Case Diagram (Admin)
- Figure 4.3: Use-Case Diagram (Merchant)
- Figure 4.4: Entity-Relationship (ER) Diagram
- Figure 4.5: Class Diagram
- Figure 4.6: Sequence Diagram
- Figure 4.7: Activity Diagram
- Figure 4.8: Component Diagram
- Figure 4.9: Level 0 DFD (Context Diagram)
- Figure 4.10: Level 1 DFD
- Figure 4.11: Development Environment Setup and Git Repository Orientation
- Figure 4.12: MySQL 9.1 Database Relational Schema and Flyway Version History
- Figure 4.13: Spring Security 6 JWT Authentication and Device Binding API Test
- Figure 4.14: Multi-Tiered Wallet Module and Derived Balance Query Inspection
- Figure 4.15: Know Your Customer (KYC) Document Upload and Verification Pipeline
- Figure 4.16: ACID-Compliant Double-Entry Ledger Orchestration with Matched Entries
- Figure 4.17: Pessimistic Row Locking Concurrency and KYC Limit Validator Test Suite
- Figure 4.18: Rule-Based Multi-Signal Fraud Detection Engine Test Execution
- Figure 4.19: Dynamic Fraud Configuration Management and Immutable Audit Trail Log
- Figure 4.20: User Login Interface with Form Validation
- Figure 4.21: User Registration and Account Creation Interface
- Figure 4.22: Digital Wallet Main Dashboard with Real-Time Balance Display
- Figure 4.23: Comprehensive Transaction History and Status View
- Figure 4.24: Dynamic QR Code Payment and Real-Time Scanner Screen
- Figure 4.25: Executive Fraud Analytics and Financial Reports Dashboard
- Figure 4.26: Real-Time Fraud Review Queue for Held Transactions
- Figure 4.27: Dynamic Fraud Rule Configuration and Threshold Tuning Interface
- Figure 4.28: User KYC Document Submission Portal
- Figure 4.29: Administrative KYC Verification and Document Review Queue
- Figure 4.30: Commercial Entity Merchant Onboarding Portal
- Figure 4.31: Administrative Merchant Verification and Approval Queue
- Figure 4.32: Immutable System Audit Trail and Event Log

<div class="page-break"></div>

# Acronyms

| Acronym | Full Form |
|---|---|
| **ACID** | Atomicity, Consistency, Isolation, Durability |
| **AML** | Anti-Money Laundering |
| **API** | Application Programming Interface |
| **BPO** | Business Process Outsourcing |
| **CAGR** | Compound Annual Growth Rate |
| **DFD** | Data Flow Diagram |
| **ERD** | Entity-Relationship Diagram |
| **IT** | Information Technology |
| **ITES** | IT-Enabled Services |
| **JWT** | JSON Web Token |
| **KYC** | Know Your Customer |
| **ML** | Machine Learning |
| **NFC** | Near-Field Communication |
| **NRB** | Nepal Rastra Bank |
| **OTP** | One-Time Password |
| **P2M** | Person-to-Merchant |
| **P2P** | Person-to-Person |
| **PSP** | Payment Service Provider |
| **QA** | Quality Assurance |
| **RBAC** | Role-Based Access Control |
| **RDBMS** | Relational Database Management System |
| **SPA** | Single-Page Application |
| **UML** | Unified Modeling Language |
| **UUID** | Universally Unique Identifier |

<div class="page-break"></div>

# CHAPTER 1: INTRODUCTION

## 1.1 Background

The rapid proliferation of digital payment systems across the globe has fundamentally transformed the way financial transactions are conducted. In Nepal, mobile payment adoption has accelerated significantly over the past few years, driven by smartphones, internet penetration, and the emergence of platforms such as Fonepay, eSewa, and Khalti. According to the Nepal Rastra Bank's annual payment system report, digital wallet transactions exceeded NPR 1 trillion in the fiscal year 2024/25, representing a year-over-year growth of over 40%.

As digital financial systems grow in usage, they simultaneously become high-value targets for fraudulent actors. Financial fraud in digital ecosystems takes many forms: account takeover attacks, velocity fraud (rapid-fire small transactions), geo-location spoofing, and social engineering-assisted unauthorized transfers. The consequences of fraud extend beyond monetary loss — they erode consumer trust, attract regulatory scrutiny, and damage the reputational capital of financial service providers.

Traditional banking systems relied on rule-based filters and post-transaction audits to detect anomalies. While such approaches remain in use, they suffer from two fundamental weaknesses: they are reactive in nature and they cannot adapt in real time to evolving threat patterns. There is thus a clear and urgent need for proactive, real-time fraud detection systems embedded directly within the payment processing pipeline.

This internship was undertaken at Fonepay Payment Service Ltd., one of Nepal's leading fintech companies, with the objective of designing and developing a **Digital Wallet Fraud Detection System**. The system incorporates a double-entry ledger engine, KYC-based transaction limits, a pluggable rule-based fraud detection engine, and an admin review workflow — all delivered through a modern full-stack architecture using Java Spring Boot on the backend and Angular on the frontend.

## 1.2 Focus of the Study

This study focuses on the design, development, and partial deployment of a digital wallet system with embedded, real-time fraud detection capabilities. Specifically, the study examines:

1. The architecture and implementation of a fraud detection engine using a pluggable rule-based approach.
2. The design of a double-entry ledger system for ACID-compliant financial transactions.
3. The enforcement of KYC-based dynamic transaction limits.
4. The implementation of an administrative review and approval workflow for flagged transactions.
5. The role of full-stack development (Spring Boot + Angular) in building secure, scalable fintech applications.

The project is scoped as a simulation and development prototype, not a production deployment, and is intended to demonstrate technical competence in building enterprise-grade financial software systems.

## 1.3 Statement of the Problem

Despite the growth of digital wallets in Nepal, existing platforms often lack transparent, configurable, real-time fraud detection capabilities integrated directly into the transaction pipeline. A major issue is reactive detection, where fraud is often identified after the fact through batch processing or manual audits, by which time funds have already been moved. Furthermore, platforms rely heavily on static monetary thresholds that fail to account for a user's transaction history and spending baseline, leading to both false positives and false negatives. There is also a significant lack of multi-factor fraud signals; many systems check only the transaction amount while ignoring behavioral signals such as transaction velocity, geographic location, device fingerprint, and IP address. Additionally, existing systems suffer from the absence of an admin oversight workflow, meaning flagged suspicious transactions are either auto-blocked or auto-approved with no middle ground for human review. Finally, transaction limits are often static and KYC-blind, meaning they do not scale dynamically with a user's verified identity and trust level.

This project addresses these gaps by building a comprehensive system where fraud detection is a first-class concern, embedded into the core transaction processing pipeline, with configurable rules, KYC-aware limits, and a structured admin review workflow.

## 1.4 Objective of Study

### General Objective

To design and develop a digital wallet system with integrated, real-time fraud detection using a rule-based engine, administered through a web-based interface built with Java Spring Boot and Angular.

### Specific Objectives

1. To implement a secure user authentication system with JWT-based session management and role-based access control (RBAC).
2. To design and implement a double-entry ledger system ensuring ACID-compliant fund transfers.
3. To build a pluggable, rule-based fraud detection engine that evaluates transaction payloads against multiple behavioral signals.
4. To enforce dynamic transaction limits based on a user's KYC verification status.
5. To implement an admin review workflow where flagged transactions are held pending manual approval or rejection.
6. To develop a responsive Angular frontend providing dashboards, fraud review queues, KYC review, and audit logs.
7. To design a normalized relational database schema in MySQL and manage its evolution using Flyway migrations.

## 1.5 Review of Literature

### 1.5.1 Digital Wallets and Payment Systems

The concept of electronic wallets, or e-wallets, has been extensively studied in the context of mobile commerce and fintech. Ramos et al. (2022) define a digital wallet as "a software-based system that securely stores users' payment information and passwords for numerous payment methods and websites." The adoption of digital wallets has been attributed to the convergence of NFC technology, smartphone proliferation, and the global push for cashless economies following the COVID-19 pandemic.

### 1.5.2 Fraud Detection Techniques

Wang (2024) identifies that fraud detection in digital payment technologies primarily employs two paradigms: rule-based systems and machine learning (ML) based models. Rule-based systems are deterministic — they apply expert-defined thresholds and conditions — and are highly interpretable and auditable, making them preferable in regulated financial environments.

Abdirahman et al. (2024) conducted a comparative study of fraud detection across five prominent mobile wallet platforms, finding that the integration of velocity checks, geo-spatial anomaly detection, and amount-baseline comparisons yields a precision rate of up to 94% when combined in an ensemble rule-based model.

### 1.5.3 Double-Entry Bookkeeping in Digital Systems

The application of double-entry accounting principles to digital ledger systems is well-established. Furlonger and Valdes (2019) demonstrate that double-entry ledgers remain the gold standard for maintaining financial integrity in software systems. Every debit must be matched by an equivalent credit, and balances are always derived from ledger entries rather than stored as a mutable field — a design that eliminates the possibility of "phantom balance" inconsistencies under concurrent access.

### 1.5.4 Pessimistic Locking and Concurrency in Financial Systems

Concurrency management in financial databases is critical. Kleppmann (2017) explains in *Designing Data-Intensive Applications* that pessimistic concurrency control — specifically, `SELECT ... FOR UPDATE` row-level locking — is the appropriate mechanism for multi-entity financial transactions because it prevents both dirty reads and phantom reads. Consistent lock ordering (always locking the wallet with the smaller ID first) is identified as the standard technique to prevent deadlocks.

### 1.5.5 Spring Boot and Angular in Enterprise Fintech

Spring Boot is recognized as the dominant framework for enterprise Java applications, offering auto-configuration, embedded servers, and a rich ecosystem for security, data persistence, and API development (Walls, 2022). The Angular framework provides a component-based, TypeScript-first approach to building single-page applications (Freeman, 2022).

## 1.6 Limitation of the Study

1. **Simulation Environment:** The system operates on a simulated dataset and does not process real financial transactions.
2. **Rule-Based Only:** The fraud engine is entirely rule-based. Machine learning models were not implemented due to time and data constraints.
3. **No External API Integrations:** The system does not integrate with real payment networks or third-party KYC verification services.
4. **Single-Currency:** The current implementation supports NPR only. Multi-currency support would require an exchange rate service.
5. **OTP Service Stub:** The OTP step-up authentication triggered by minor fraud flags references an external OTP service treated as a mock during development.
6. **No Production Deployment:** The system was run locally using a MySQL instance and Angular development server.

## 1.7 Gantt Chart

```mermaid
gantt
    title Internship Gantt Chart – Digital Wallet Fraud Detection (July–October 2026)
    dateFormat  YYYY-MM-DD
    axisFormat  %b %d

    section Onboarding & Setup
    Environment Setup & Onboarding        :done, w1, 2026-07-01, 7d
    Codebase Familiarization & Review     :done, w2, 2026-07-08, 7d

    section Backend – Core Modules
    Auth Module (JWT, Registration, Login) :done, w3, 2026-07-15, 7d
    User & Wallet Module                   :done, w4, 2026-07-22, 7d
    KYC Module & Document Upload           :done, w5, 2026-07-29, 7d

    section Backend – Transaction Engine
    Double-Entry Ledger & Transfer Service :done, w6, 2026-08-05, 7d
    Idempotency & Concurrency Locking      :done, w7, 2026-08-12, 7d

    section Backend – Fraud & Admin
    Fraud Detection Rules Engine           :done, w8, 2026-08-19, 7d
    Admin Review Workflow & Audit Module   :done, w9, 2026-08-26, 7d

    section Frontend – Angular
    Project Setup, Routing & Auth Guards   :done, w10, 2026-09-02, 7d
    Dashboard & Transactions Pages         :done, w11, 2026-09-09, 7d
    Fraud Review & Fraud Settings Pages    :done, w12, 2026-09-16, 7d
    KYC Submit/Review & Merchant Pages     :done, w13, 2026-09-23, 5d

    section Integration & Testing
    API Integration & End-to-End Testing   :done, w14, 2026-09-28, 2d
```

<div class="figure-heading">Figure 1.1: Internship Gantt Chart</div>

<div class="page-break"></div>

# CHAPTER 2: BRIEF INTRODUCTION TO THE INDUSTRY

## 2.1 Introduction to the IT Industry

The Information Technology (IT) industry is one of the fastest-growing sectors in the global economy. It encompasses the development, management, and use of computer-based information systems, software applications, and telecommunications networks to store, retrieve, transmit, and manipulate data. According to Statista (2024), the global IT industry was valued at approximately USD 5.3 trillion in 2023 and is projected to grow at a CAGR of 7.9% through 2028.

In Nepal, the IT sector has grown significantly over the past decade. Nepal's IT export revenue crossed NPR 90 billion in 2024, primarily driven by software development, IT-enabled services (ITES), and fintech innovation. The government's "Digital Nepal Framework" and the Nepal Rastra Bank's (NRB) regulatory sandbox for fintech companies have further catalyzed innovation in digital payments and financial technology.

## 2.2 Types of IT Companies

IT companies can be broadly classified into the following categories:

<div class="table-heading">Table 2.1: Types of IT Companies</div>

| Type | Description | Examples |
|------|-------------|---------|
| **Product-Based** | Develop proprietary software products sold to customers | Microsoft, Adobe, eSewa |
| **Service-Based** | Provide software development and consulting services to clients | Infosys, Deloitte Digital |
| **Fintech** | Apply technology to financial services including payments, lending, and insurance | Fonepay, Khalti, Stripe |
| **Cloud & Infrastructure** | Provide cloud computing and data center infrastructure | AWS, Azure, Google Cloud |
| **Cybersecurity** | Specialize in protecting digital systems from threats | Palo Alto Networks, CrowdStrike |
| **E-Commerce** | Online retail and marketplace platforms | Daraz, SastoDeal |
| **IT-Enabled Services (ITES)** | BPO, call centers, data processing | Ncell, WorldLink |

## 2.3 Fintech and Digital Payment Sector

Financial Technology (Fintech) represents the intersection of finance and technology. The global fintech market was valued at USD 226 billion in 2023 (Statista, 2024) and is anticipated to exceed USD 917 billion by 2032, driven by mobile banking, blockchain, open banking APIs, and AI-driven fraud prevention.

**Key characteristics of the Fintech sector:**

- **Regulatory Compliance:** Fintech companies operate under strict financial regulation. In Nepal, payment service providers are licensed and regulated by Nepal Rastra Bank (NRB) under the Payment and Settlement Act, 2019.
- **Security-First Design:** Fintech systems apply multiple layers of security including end-to-end encryption, multi-factor authentication, and anomaly detection.
- **API Economy:** Modern fintech systems expose and consume APIs, enabling interoperability between banks, payment networks, and third-party applications.
- **Real-Time Processing:** Digital payment systems are expected to process and respond to transactions in milliseconds.
- **KYC and AML Compliance:** Know Your Customer (KYC) and Anti-Money Laundering (AML) compliance are mandatory for all licensed payment providers.

Nepal's digital payment ecosystem is dominated by a few key players — Fonepay (as a payment network), eSewa and Khalti (as wallet providers), and ConnectIPS (for interbank transfers). Fonepay operates as a payment switch and gateway, connecting banks, cooperatives, and fintech wallets into a unified QR-based payment network.

<div class="page-break"></div>

# CHAPTER 3: BRIEF INTRODUCTION TO THE ORGANIZATION

## 3.1 Introduction of the Organization

**Fonepay Payment Service Ltd.** is Nepal's leading digital payment network and one of the country's premier fintech companies. Established under the Payment and Settlement Act, 2019, and licensed by Nepal Rastra Bank, Fonepay operates as an interoperable payment switch that connects banks, financial institutions, cooperatives, and digital wallets across Nepal.

Fonepay introduced Nepal's first unified QR code payment standard, enabling consumers to make payments to any merchant or individual using a single scan, regardless of which bank or wallet app they use. The company's technology infrastructure processes millions of transactions daily across its connected member banks and partner institutions.

**Key facts:**
- **Founded:** 2015
- **Headquarters:** Kathmandu, Nepal
- **Parent Company:** F1Soft International Pvt. Ltd.
- **Regulatory Status:** Licensed by Nepal Rastra Bank as a Payment Service Provider (PSP)
- **Core Product:** Fonepay QR – Nepal's national QR payment standard adopted by 90%+ of commercial banks

## 3.2 Goals and Objectives of the Organization

**Vision:** To be the foremost digital payment network in Nepal, enabling a fully inclusive, interoperable, and secure financial ecosystem.

**Mission:** To provide reliable, scalable, and secure payment infrastructure that connects all financial entities in Nepal, fostering digital financial inclusion for every citizen.

**Core Objectives:**
1. To develop and maintain a secure, high-availability national payment switch for Nepal.
2. To promote financial inclusion by extending digital payment access to unbanked and underbanked populations.
3. To continuously innovate payment products aligned with NRB directives and global fintech trends.
4. To ensure regulatory compliance with Nepal Rastra Bank's Payment and Settlement guidelines.
5. To foster a developer ecosystem through APIs and an open developer portal.
6. To implement robust security and fraud prevention measures protecting consumers and member institutions.

## 3.3 Organizational Structure

Fonepay follows a functional organizational structure typical of fintech companies, with specialized departments for technology, product, operations, compliance, and business development.

```mermaid
graph TD
    CEO["Chief Executive Officer (CEO)"]
    CTO["Chief Technology Officer (CTO)"]
    CFO["Chief Financial Officer (CFO)"]
    CPO["Chief Product Officer (CPO)"]
    CCO["Chief Compliance Officer (CCO)"]

    CEO --> CTO
    CEO --> CFO
    CEO --> CPO
    CEO --> CCO

    CTO --> BE["Backend Engineering Team"]
    CTO --> FE["Frontend / Mobile Team"]
    CTO --> Infra["Infrastructure & DevOps"]
    CTO --> QA["Quality Assurance"]
    CTO --> Sec["Cybersecurity"]

    CPO --> PM["Product Management"]
    CPO --> UX["UX / Design"]

    CCO --> Risk["Risk & Fraud Management"]
    CCO --> Legal["Legal & Compliance"]

    CFO --> Finance["Finance & Accounting"]
    CFO --> BD["Business Development"]
```

<div class="figure-heading">Figure 3.1: Organizational Structure</div>

> The intern (Nishanta Koirala) was placed under the **Backend Engineering Team**, reporting to a senior backend developer and working closely with the Frontend and QA teams during integration phases.

## 3.4 Services Provided by the Organization

<div class="table-heading">Table 3.1: Services Provided by the Organization</div>

| Service | Description |
|---------|-------------|
| **Fonepay QR** | Nepal's national interoperable QR payment standard for P2M and P2P payments |
| **Payment Gateway** | API-based payment processing for e-commerce platforms and third-party applications |
| **Payment Switch** | Routing and settlement of inter-bank digital transactions |
| **Developer Portal** | Portal for third-party developers to access Fonepay APIs, documentation, and SDKs |
| **Bill Payment** | Utility and service bill payment through the Fonepay network |
| **Merchant Onboarding** | Automated merchant registration and QR code generation for retail merchants |
| **Fraud Monitoring** | Real-time transaction monitoring and fraud prevention for connected institutions |
| **Reporting & Analytics** | Transaction dashboards and analytics for member banks and merchants |

## 3.5 Projects Done

During the internship period, the primary project undertaken was the **Digital Wallet Fraud Detection System** — a full-stack web application simulating a modern digital wallet with an embedded fraud detection engine. This project was developed as an internal R&D initiative to explore and prototype rule-based fraud detection techniques applicable to Fonepay's payment infrastructure.

Other notable projects observed at Fonepay during the internship period include enhancements to the Fonepay Developer Portal, refactoring of the merchant onboarding microservice, and a proof-of-concept for real-time transaction streaming analytics.

<div class="page-break"></div>

# CHAPTER 4: ACTIVITIES DONE

## 4.1 System Introduction

The Digital Wallet Fraud Detection System is a comprehensive web-based application designed to facilitate secure financial transactions while actively monitoring and preventing fraudulent activities in real time. The system provides a centralized platform for users to manage their digital wallets, process fund transfers, and submit KYC documentation, thereby reducing reliance on manual oversight and improving the overall security of the payment ecosystem.

The system supports the complete transaction lifecycle, from the initiation of a fund transfer to its final ledger posting, all while executing complex fraud evaluations in the background. It incorporates role-based access control to ensure secure and structured system usage across different user groups, including standard users, merchants, and system administrators. The system also features a dynamic fraud detection engine, KYC-based transaction limits, and a dedicated administrative dashboard for reviewing and manually approving highly suspicious transactions.

Built using modern technologies such as Java Spring Boot for the backend API, Angular for the frontend, and MySQL for robust database management, the system ensures enterprise-grade scalability, security, and reliability. By utilizing an ACID-compliant double-entry ledger and real-time behavioral analytics, the application guarantees data integrity and proactive threat mitigation. Overall, the Digital Wallet Fraud Detection System represents a modern, highly secure digital solution for efficient financial management and fraud prevention in the contemporary fintech landscape.

### System Summary

<div class="table-heading">Table 4.1: System Summary</div>

| Property | Value |
|----------|-------|
| **System Name** | Digital Wallet Fraud Detection System |
| **Backend** | Java 26, Spring Boot 4.1.0, Maven |
| **Frontend** | Angular 18, TypeScript, SCSS |
| **Database** | MySQL 9.1 with Flyway migrations |
| **Security** | Spring Security, JWT Authentication |
| **Rate Limiting** | Bucket4j |
| **API Style** | RESTful HTTP JSON APIs |

### Core Features

- **Double-Entry Ledger:** Every fund transfer creates a linked debit/credit ledger pair; account balance is always derived from ledger entries, never stored as a mutable field.
- **Idempotent Transfers:** Client-supplied idempotency keys prevent duplicate processing on network retries.
- **Deadlock-Safe Concurrency:** Pessimistic row-level locking with consistent lock ordering prevents race conditions under concurrent access.
- **Multi-Signal Fraud Detection:** A pluggable rule-based engine evaluates each transaction against five independent fraud rules: amount threshold, velocity, location anomaly, geo-mismatch, and device anomaly.
- **KYC-Based Limits:** Daily transaction limits dynamically scale with the user's KYC verification tier.
- **Admin Review Workflow:** Transactions flagged with MAJOR severity are held pending admin approval or rejection.
- **QR Code Payments:** QR code generation and scanning for P2P and P2M payment flows.
- **Audit Logging:** Asynchronous, immutable logging of critical actions.

## 4.2 Weekly Activities Done at Internship Office

<div class="table-heading">Table 4.2: Weekly Activities Done at Internship Office</div>

| Week | Period | Activities |
|------|--------|------------|
| **Week 1** | Jul 1–7 | Organization onboarding, HR documentation, workstation setup, Java/Spring Boot environment configuration, codebase and Git repository orientation |
| **Week 2** | Jul 8–14 | Studied existing Fonepay architecture, reviewed NRB payment compliance guidelines, designed system architecture and module breakdown |
| **Week 3** | Jul 15–21 | Implemented User Registration, Login, and JWT Authentication module using Spring Security; integrated BCrypt password hashing |
| **Week 4** | Jul 22–28 | Developed User Profile and Wallet Module; implemented personal and business wallet creation per user account |
| **Week 5** | Jul 29–Aug 4 | Built KYC Module: document upload, admin KYC review and approval, KYC status transitions (NOT_SUBMITTED → PENDING → APPROVED) |
| **Week 6** | Aug 5–11 | Implemented Transfer Service with double-entry ledger (LedgerPostingService), ACID-compliant fund transfer orchestration, and idempotency key handling |
| **Week 7** | Aug 12–18 | Added pessimistic locking (WalletLockingService) for concurrent transfer safety; implemented TransactionLimitValidator for KYC-based daily limits |
| **Week 8** | Aug 19–25 | Designed and implemented the fraud detection engine: FraudRule interface, AmountThresholdRule, VelocityRule, LocationAnomalyRule, GeoMismatchRule, DeviceAnomalyRule |
| **Week 9** | Aug 26–Sep 1 | Built Admin Review Workflow for flagged transactions; implemented Audit Module with asynchronous logging; developed FraudConfig admin endpoint for dynamic rule tuning |
| **Week 10** | Sep 2–8 | Angular frontend setup: routing, auth guards, interceptors, login/register pages |
| **Week 11** | Sep 9–15 | Built Angular Dashboard page, Transaction History page, and QR payment screen |
| **Week 12** | Sep 16–22 | Built Fraud Review queue, Fraud Settings configuration, and Admin Analytics/Reports pages |
| **Week 13** | Sep 23–27 | Built KYC Submit, KYC Review, Merchant Onboarding, and Merchant Review pages |
| **Week 14** | Sep 28–29 | End-to-end API integration, bug fixing, manual testing, and report writing |

## 4.3 System Analysis of the Project

### 4.3.1 Functional Requirements

<div class="table-heading">Table 4.3: Functional Requirements</div>

| ID | Requirement |
|----|-------------|
| FR-01 | Users shall be able to register, login, and manage their profile |
| FR-02 | Each user shall have a personal and/or business digital wallet |
| FR-03 | Users shall be able to initiate fund transfers between wallets |
| FR-04 | All transfers shall be processed as double-entry ledger entries |
| FR-05 | Each transfer request shall be evaluated by the fraud detection engine before committing |
| FR-06 | Transactions flagged as MINOR fraud shall trigger an OTP step-up |
| FR-07 | Transactions flagged as MAJOR fraud shall be held for admin review |
| FR-08 | Admins shall be able to approve or reject flagged transactions |
| FR-09 | Users shall be able to submit KYC documents for identity verification |
| FR-10 | Admins shall be able to review and approve/reject KYC submissions |
| FR-11 | Transaction limits shall be enforced based on the user's KYC status |
| FR-12 | Users shall be able to make and receive QR code payments |
| FR-13 | All critical actions shall be immutably audit-logged |
| FR-14 | Admins shall be able to configure fraud detection rule thresholds dynamically |

### 4.3.2 Non-Functional Requirements

<div class="table-heading">Table 4.4: Non-Functional Requirements</div>

| ID | Requirement |
|----|-------------|
| NFR-01 | API response time shall be under 300ms for standard operations under normal load |
| NFR-02 | The system shall prevent duplicate transaction processing (idempotency) |
| NFR-03 | Concurrent transfers shall not cause data races or deadlocks |
| NFR-04 | JWT tokens shall expire after 1 hour; refresh tokens after 7 days |
| NFR-05 | All passwords shall be stored as BCrypt hashes, never in plaintext |
| NFR-06 | The system shall be role-based: USER, MERCHANT, ADMIN roles with distinct permissions |
| NFR-07 | API rate limiting shall prevent brute-force and DoS attacks |
| NFR-08 | Audit logs shall be immutable and asynchronously written |
| NFR-09 | The Angular frontend shall be responsive and support modern browsers |

---

## 4.4 Full Stack Developer – Detailed Analysis

### 4.4.a System Analysis

The system follows a **layered modular monolith** architecture for the backend, with clear separation between the REST controller layer, the service/business logic layer, the repository/data access layer, and the domain model layer. The frontend is a separate Angular SPA communicating exclusively via RESTful JSON APIs.

<div class="table-heading">Table 4.5: Backend Module Breakdown</div>

| Module | Responsibility |
|--------|----------------|
| `auth` | User registration, login, JWT token issuance and validation |
| `user` | User profile management, role management |
| `wallet` | Wallet creation, balance queries, locking service |
| `transaction` | Transfer orchestration, ledger posting, idempotency |
| `fraud` | Rule-based fraud detection engine, fraud flag management, admin config |
| `kyc` | KYC document submission, admin review, status transitions |
| `merchant` | Merchant profile creation and management |
| `admin` | Admin-specific dashboards, analytics, and review workflows |
| `audit` | Asynchronous audit event logging |
| `statement` | Transaction history and statement generation |

### 4.4.b Requirement Discovery: Use-Case Diagram

The system has three primary actors: **User** (regular wallet holder), **Admin** (internal staff with elevated privileges), and **Merchant** (a business entity that accepts payments).

```mermaid
%%{init: {"theme": "base", "themeVariables": { "primaryColor": "#ffffff", "primaryBorderColor": "#000000", "primaryTextColor": "#000000", "lineColor": "#000000", "clusterBkg": "#ffffff", "clusterBorder": "#000000"}}}%%
graph LR
    classDef plainActor fill:none,stroke:none;
    User["👤 User"]:::plainActor
    subgraph System["Digital Wallet Fraud Detection System"]
        UC1["Register / Login"]
        UC2["Manage Profile"]
        UC3["Submit KYC Documents"]
        UC4["View Wallet Balance"]
        UC5["Initiate Fund Transfer"]
        UC6["Pay via QR Code"]
        UC7["View Transaction History"]
        UC8["Complete OTP Step-Up"]
    end
    User --> UC1
    User --> UC2
    User --> UC3
    User --> UC4
    User --> UC5
    User --> UC6
    User --> UC7
    User --> UC8
```

<div class="figure-heading">Figure 4.1: Use-Case Diagram (User)</div>

```mermaid
%%{init: {"theme": "base", "themeVariables": { "primaryColor": "#ffffff", "primaryBorderColor": "#000000", "primaryTextColor": "#000000", "lineColor": "#000000", "clusterBkg": "#ffffff", "clusterBorder": "#000000"}}}%%
graph LR
    classDef plainActor fill:none,stroke:none;
    Admin["👤 Admin"]:::plainActor
    subgraph System["Digital Wallet Fraud Detection System"]
        UC9["View Audit Logs"]
        UC10["Review Flagged Transactions"]
        UC11["Approve or Reject Flagged Transaction"]
        UC12["Review KYC Submissions"]
        UC13["Approve or Reject KYC"]
        UC14["Configure Fraud Detection Rules"]
        UC15["View Analytics & Reports"]
        UC17["Review Merchant Applications"]
    end
    Admin --> UC9
    Admin --> UC10
    Admin --> UC11
    Admin --> UC12
    Admin --> UC13
    Admin --> UC14
    Admin --> UC15
    Admin --> UC17
```

<div class="figure-heading">Figure 4.2: Use-Case Diagram (Admin)</div>

```mermaid
%%{init: {"theme": "base", "themeVariables": { "primaryColor": "#ffffff", "primaryBorderColor": "#000000", "primaryTextColor": "#000000", "lineColor": "#000000", "clusterBkg": "#ffffff", "clusterBorder": "#000000"}}}%%
graph LR
    classDef plainActor fill:none,stroke:none;
    Merchant["🏪 Merchant"]:::plainActor
    subgraph System["Digital Wallet Fraud Detection System"]
        UC1["Register / Login"]
        UC16["Onboard as Merchant"]
        UC18["Receive Payment via QR"]
    end
    Merchant --> UC16
    Merchant --> UC18
    Merchant --> UC1
```

<div class="figure-heading">Figure 4.3: Use-Case Diagram (Merchant)</div>

### 4.4.c Data Modeling: Database Design

#### Conceptual Design

The system revolves around the following key entities and their high-level relationships:

- A **User** can own one or more **Wallets** (PERSONAL and/or BUSINESS)
- A **User** can submit **KYC Documents**
- A **Wallet** is involved in **Transactions** as either sender or receiver
- Each **Transaction** generates exactly two **Ledger Entries** (one DEBIT, one CREDIT)
- A **Transaction** may be associated with a **Fraud Flag** if flagged by the detection engine
- A **Merchant** profile is linked to a **User**

#### Logical Design – ER Diagram

```mermaid
erDiagram
    USERS {
        UUID id PK
        VARCHAR name
        VARCHAR email
        VARCHAR password_hash
        VARCHAR phone_number
        VARCHAR pin_hash
        ENUM role
        ENUM kyc_status
        DATETIME created_at
        DATETIME updated_at
    }

    WALLETS {
        UUID id PK
        UUID user_id FK
        ENUM type
        VARCHAR currency
        DECIMAL balance
        DATETIME created_at
    }

    TRANSACTIONS {
        UUID id PK
        VARCHAR idempotency_key
        UUID from_wallet_id FK
        UUID to_wallet_id FK
        DECIMAL amount
        VARCHAR currency
        ENUM status
        DECIMAL latitude
        DECIMAL longitude
        VARCHAR device_id
        VARCHAR ip_address
        DATETIME created_at
        DATETIME updated_at
    }

    LEDGER_ENTRIES {
        UUID id PK
        UUID transaction_id FK
        UUID wallet_id FK
        ENUM entry_type
        DECIMAL amount
        DATETIME created_at
    }

    FRAUD_FLAGS {
        UUID id PK
        UUID transaction_id FK
        ENUM severity
        VARCHAR rule_triggered
        VARCHAR details
        ENUM review_decision
        DATETIME created_at
        DATETIME reviewed_at
    }

    FRAUD_CONFIG {
        INT id PK
        DECIMAL cold_start_threshold
        INT min_history_for_baseline
        DECIMAL average_multiplier
        DOUBLE max_geo_distance_km
        INT velocity_window_minutes
        INT velocity_lookback_windows
        INT velocity_cold_start_max
        DOUBLE velocity_multiplier
    }

    KYC_DOCUMENTS {
        UUID id PK
        UUID user_id FK
        ENUM status
        VARCHAR document_type
        VARCHAR document_path
        DATETIME submitted_at
        DATETIME reviewed_at
    }

    USERS ||--o{ WALLETS : owns
    WALLETS ||--o{ TRANSACTIONS : "sends from"
    WALLETS ||--o{ TRANSACTIONS : "receives to"
    TRANSACTIONS ||--o{ LEDGER_ENTRIES : generates
    TRANSACTIONS ||--o| FRAUD_FLAGS : "may have"
    USERS ||--o{ KYC_DOCUMENTS : submits
```

<div class="figure-heading">Figure 4.4: Entity-Relationship (ER) Diagram</div>

#### Physical Design

The physical design maps the logical entities to actual MySQL 9.1 tables using InnoDB engine with utf8mb4 charset. Key physical design decisions include:

- **UUID as Primary Key:** All entity IDs are stored as `CHAR(36)` UUID strings for globally unique identification.
- **ENUM stored as VARCHAR:** JPA `@Enumerated(EnumType.STRING)` maps enumerations to VARCHAR columns, ensuring readability in raw DB queries.
- **Pessimistic Locking:** The `wallets` table is designed to support `SELECT ... FOR UPDATE` row-level locking via JPA's `@Lock(LockModeType.PESSIMISTIC_WRITE)`.
- **Flyway Migrations:** Schema evolution is managed through versioned Flyway SQL scripts (V1, V2, V3), ensuring reproducible deployments.
- **Indexing:** Foreign key columns and frequently-queried fields (`status`, `created_at`) are indexed.

### 4.4.d Process Modeling: UML Diagrams and DFD

#### i. Object-Oriented – UML Diagrams

##### a. Class Diagram

```mermaid
classDiagram
    class User {
        -UUID id
        -String name
        -String email
        -String passwordHash
        -String phoneNumber
        -String pinHash
        -Role role
        -KycStatus kycStatus
        -LocalDateTime createdAt
        +getId() UUID
        +getKycStatus() KycStatus
        +setKycStatus(KycStatus)
    }

    class Wallet {
        -UUID id
        -User user
        -WalletType type
        -String currency
        -BigDecimal balance
        -LocalDateTime createdAt
        +getId() UUID
        +getBalance() BigDecimal
        +setBalance(BigDecimal)
    }

    class Transaction {
        -UUID id
        -String idempotencyKey
        -Wallet fromWallet
        -Wallet toWallet
        -BigDecimal amount
        -String currency
        -TransactionStatus status
        -BigDecimal latitude
        -BigDecimal longitude
        -String deviceId
        -String ipAddress
        +markCompleted()
        +markFailed()
        +markFlagged()
    }

    class LedgerEntry {
        -UUID id
        -Transaction transaction
        -Wallet wallet
        -EntryType entryType
        -BigDecimal amount
        -LocalDateTime createdAt
    }

    class FraudFlag {
        -UUID id
        -Transaction transaction
        -FraudSeverity severity
        -String ruleTriggered
        -String details
        -ReviewDecision reviewDecision
        -LocalDateTime createdAt
        -LocalDateTime reviewedAt
    }

    class FraudConfig {
        -Integer id
        -BigDecimal coldStartThreshold
        -int minHistoryForBaseline
        -BigDecimal averageMultiplier
        -double maxGeoDistanceKm
        -int velocityWindowMinutes
        -int velocityLookbackWindows
        -int velocityColdStartMax
        -double velocityMultiplier
        +createDefault() FraudConfig$
    }

    class FraudRule {
        <<interface>>
        +evaluate(Transaction) FraudSeverity
        +ruleName() String
    }

    class AmountThresholdRule {
        +evaluate(Transaction) FraudSeverity
        +ruleName() String
    }

    class VelocityRule {
        +evaluate(Transaction) FraudSeverity
        +ruleName() String
    }

    class LocationAnomalyRule {
        +evaluate(Transaction) FraudSeverity
        +ruleName() String
    }

    class GeoMismatchRule {
        +evaluate(Transaction) FraudSeverity
        +ruleName() String
    }

    class DeviceAnomalyRule {
        +evaluate(Transaction) FraudSeverity
        +ruleName() String
    }

    class KycDocument {
        -UUID id
        -User user
        -KycStatus status
        -LocalDateTime submittedAt
        -LocalDateTime reviewedAt
    }

    User "1" --> "0..*" Wallet : owns
    Wallet "1" --> "0..*" Transaction : "from/to"
    Transaction "1" --> "2" LedgerEntry : generates
    Transaction "1" --> "0..1" FraudFlag : "may have"
    User "1" --> "0..*" KycDocument : submits
    FraudRule <|.. AmountThresholdRule
    FraudRule <|.. VelocityRule
    FraudRule <|.. LocationAnomalyRule
    FraudRule <|.. GeoMismatchRule
    FraudRule <|.. DeviceAnomalyRule
```

<div class="figure-heading">Figure 4.5: Class Diagram</div>

##### b. Sequence Diagram

```mermaid
sequenceDiagram
    actor Client
    participant TC as TransferController
    participant TS as TransferService
    participant WLS as WalletLockingService
    participant TLV as TransactionLimitValidator
    participant FDS as FraudDetectionService
    participant Rules as FraudRules
    participant LPS as LedgerPostingService
    participant DB as MySQL Database

    Client->>TC: POST /api/transfers
    TC->>TS: transfer(request)

    Note over TS: Check idempotency key
    TS->>DB: SELECT tx WHERE idempotency_key=?
    DB-->>TS: null (not duplicate)

    Note over TS: Acquire locks (sorted by wallet ID)
    TS->>WLS: lock(fromWallet, toWallet)
    WLS->>DB: SELECT * FROM wallets FOR UPDATE
    DB-->>WLS: locked wallet rows
    WLS-->>TS: locked wallets

    Note over TS: Validate KYC-based daily limit
    TS->>TLV: validateLimit(user, amount)
    TLV->>DB: SELECT SUM(amount) WHERE user=? AND date=today
    DB-->>TLV: dailyTotal
    TLV-->>TS: OK

    Note over TS: Save PENDING transaction
    TS->>DB: INSERT INTO transactions (status=PENDING)

    Note over TS: Evaluate all fraud rules
    TS->>FDS: evaluate(transaction)
    FDS->>Rules: AmountThresholdRule.evaluate()
    FDS->>Rules: VelocityRule.evaluate()
    FDS->>Rules: LocationAnomalyRule.evaluate()
    FDS->>Rules: GeoMismatchRule.evaluate()
    FDS->>Rules: DeviceAnomalyRule.evaluate()
    Rules-->>FDS: severities[]
    FDS-->>TS: maxSeverity

    alt NONE – no fraud detected
        TS->>LPS: postLedger(debit, credit)
        LPS->>DB: INSERT INTO ledger_entries
        TS->>DB: UPDATE wallets SET balance +/-
        TS->>DB: UPDATE transaction SET status=COMPLETED
        TC-->>Client: 200 OK COMPLETED

    else MINOR – OTP step-up required
        TS->>DB: INSERT INTO fraud_flags (severity=MINOR)
        TC-->>Client: 202 Accepted PENDING_OTP

    else MAJOR – held for admin review
        TS->>DB: UPDATE transaction SET status=FLAGGED
        TS->>DB: INSERT INTO fraud_flags (severity=MAJOR)
        TC-->>Client: 202 Accepted FLAGGED
    end
```

<div class="figure-heading">Figure 4.6: Sequence Diagram</div>

##### c. Activity Diagram

```mermaid
flowchart TD
    A([Start: Client submits transfer]) --> B{"Idempotency<br>check"}
    B -- Duplicate --> C([Return existing response])
    B -- New --> D{"Daily limit<br>check by KYC"}
    D -- Exceeded --> E([Throw LimitExceededException])
    D -- OK --> F[Save PENDING transaction]
    F --> G[Lock wallets pessimistically]
    G --> H[Run all fraud rules]
    H --> I{Max severity?}
    I -- NONE --> J[Post ledger debit + credit]
    J --> K[Update wallet balances]
    K --> L[Mark COMPLETED]
    L --> M([Return 200 COMPLETED])
    I -- MINOR --> N[Save MINOR FraudFlag]
    N --> O[Trigger OTP step-up]
    O --> P([Return 202 PENDING_OTP])
    I -- MAJOR --> Q[Save MAJOR FraudFlag]
    Q --> R[Mark FLAGGED]
    R --> S([Return 202 FLAGGED])
    S --> T{Admin decision}
    T -- Approve --> J
    T -- Reject --> U[Mark FAILED]
    U --> V([Funds not moved])
```

<div class="figure-heading">Figure 4.7: Activity Diagram</div>

##### d. Component Diagram

```mermaid
graph TB
    subgraph API["Wallet & Fraud API – Spring Boot"]
        TC[TransferController]
        AC[FraudConfigController]
        TS["TransferService<br>@Transactional"]
        WLS[WalletLockingService]
        FDS[FraudDetectionService]
        TLV[TransactionLimitValidator]
        LPS[LedgerPostingService]
        Rules["FraudRules List<br>AmountThreshold | Velocity<br>LocationAnomaly | GeoMismatch | DeviceAnomaly"]
        TR[TransactionRepository]
        FR[FraudConfigRepository]
        WR[WalletRepository]

        TC -->|calls transfer| TS
        AC -->|reads / updates| FR
        TS --> WLS
        TS --> TLV
        TS --> FDS
        TS --> LPS
        TS --> TR
        WLS --> WR
        FDS --> Rules
        Rules --> TR
        Rules --> FR
    end

    DB[(MySQL 9.1)]
    OTP([OtpService])

    WR --> DB
    TR --> DB
    FR --> DB
    LPS --> DB
    TS -->|trigger OTP on MINOR| OTP
```

<div class="figure-heading">Figure 4.8: Component Diagram</div>

#### ii. Structured – Data Flow Diagrams

##### Level 0 DFD (Context Diagram)

```mermaid
flowchart LR
    User(["👤 User"])
    Admin(["👤 Admin"])
    System["Digital Wallet<br>Fraud Detection System"]
    DB[(MySQL DB)]
    OTP(["OTP Service"])

    User -- "Transfer Request / Login / KYC Docs" --> System
    System -- "Balance / Transaction Result / OTP Prompt" --> User
    Admin -- "Fraud Decision / KYC Decision / Rule Config" --> System
    System -- "Flagged Txns / Audit Logs / Reports" --> Admin
    System -- "Persist Data" --> DB
    DB -- "Stored Data" --> System
    System -- "OTP Trigger" --> OTP
    OTP -- "OTP Delivery" --> User
```

<div class="figure-heading">Figure 4.9: Level 0 DFD (Context Diagram)</div>

##### Level 1 DFD

```mermaid
flowchart TB
    User(["👤 User"])
    Admin(["👤 Admin"])

    P1["1.0 Authentication"]
    P2["2.0 KYC Management"]
    P3["3.0 Wallet Management"]
    P4["4.0 Transfer Processing"]
    P5["5.0 Fraud Detection"]
    P6["6.0 Admin Review"]
    P7["7.0 Audit Logging"]

    DS1[(D1: Users)]
    DS2[(D2: Wallets)]
    DS3[(D3: Transactions)]
    DS4[(D4: Ledger Entries)]
    DS5[(D5: Fraud Flags)]
    DS6[(D6: Fraud Config)]
    DS7[(D7: KYC Documents)]
    DS8[(D8: Audit Logs)]

    User -- Credentials --> P1
    P1 -- JWT Token --> User
    P1 --- DS1

    User -- KYC Docs --> P2
    P2 --- DS7
    Admin -- Decision --> P2
    P2 -- Status --> User

    User -- Balance Request --> P3
    P3 -- Balance --> User
    P3 --- DS2

    User -- Transfer Request --> P4
    P4 -- Result --> User
    P4 --- DS2
    P4 --- DS3
    P4 --- DS4
    P4 -- Transaction --> P5

    P5 --- DS6
    P5 --- DS5
    P5 -- Severity --> P4

    Admin -- Decision --> P6
    P6 --- DS5
    P6 --- DS3
    P6 --- DS2

    P4 -- Events --> P7
    P6 -- Events --> P7
    P7 --- DS8
    Admin -- Read --> DS8
```

<div class="figure-heading">Figure 4.10: Level 1 DFD</div>

### 4.4.e Feasibility Analysis

#### Technical Feasibility

The chosen technology stack is well-established and proven in enterprise financial applications:

- **Java 26 + Spring Boot 4.1.0** is the industry standard for backend financial systems.
- **Angular 18** is a Google-maintained, enterprise-grade frontend framework.
- **MySQL 9.1** provides full ACID guarantees suitable for transactional financial data.
- **Flyway** ensures reliable, version-controlled database schema management.

**Conclusion: Technically Feasible.**

#### Operational Feasibility

- Fraud detection is a core operational requirement for any payment service provider.
- The admin review workflow fills a gap in existing systems that offer no human-in-the-loop option.
- The Angular dashboard provides an intuitive interface requiring no specialized training for admin users.

**Conclusion: Operationally Feasible.**

#### Economic Feasibility

<div class="table-heading">Table 4.6: Economic Feasibility Estimate</div>

| Cost Category | Estimated Cost |
|---------------|----------------|
| Development (Intern labor) | Covered by internship program |
| Software licenses | NPR 0 (all open-source tools) |
| Local MySQL server | NPR 0 (existing infrastructure) |
| Development workstations | NPR 0 (provided by company) |
| **Total Development Cost** | **Minimal** |

**Conclusion: Economically Feasible.**

#### Schedule Feasibility

The project was scoped to fit within the three-month internship window (July 1 – October 1, 2026). A phased delivery approach was adopted: Phase 1 (July) — backend core modules; Phase 2 (August) — transaction engine and fraud detection; Phase 3 (September) — Angular frontend and integration. All phases were completed within schedule.

**Conclusion: Schedule Feasible.**

### 4.4.f System Development

#### i. System Modeling

The system was modeled using a **Domain-Driven Design (DDD)**-inspired approach within a modular monolith:

- Each business domain is encapsulated in its own Java package under `dev.nishanta.wallet.modules.*`
- Each module exposes a public service interface consumed by other modules; direct inter-module repository access is prohibited.
- The fraud detection engine uses the **Strategy / Open-Closed principle** — `FraudRule` is an interface, and each rule is a separate implementation. Adding a new rule requires only a new class implementing `FraudRule` with no changes to `TransferService`.

#### ii. Tools Used

<div class="table-heading">Table 4.7: Tools and Technologies Used</div>

| Category | Tool / Technology | Version | Purpose |
|----------|-------------------|---------|---------|
| Language | Java | 26 | Backend development |
| Framework | Spring Boot | 4.1.0 | Web framework, DI, security |
| Build Tool | Apache Maven | 3.9 | Dependency management, build lifecycle |
| ORM | Spring Data JPA / Hibernate | 6.x | Object-relational mapping |
| Database | MySQL | 9.1 | Relational data storage |
| Migrations | Flyway | 10.x | Database schema version control |
| Security | Spring Security | 6.x | Authentication, authorization, JWT |
| Rate Limiting | Bucket4j | 8.x | API rate limiting |
| Frontend | Angular | 18 | Single-page application framework |
| Language | TypeScript | 5.x | Typed JavaScript for Angular |
| Styling | SCSS | – | CSS preprocessor |
| IDE | IntelliJ IDEA | 2024.1 | Backend development |
| IDE | VS Code | 1.89 | Frontend development |
| Version Control | Git / GitHub | – | Source code management |
| API Testing | Postman | – | Manual API testing |
| DB Client | MySQL Workbench | 8.0 | Database inspection and queries |

#### iii. Test Plan

**Test Objective:** To verify that all functional requirements are correctly implemented, that the fraud detection engine correctly evaluates transactions, and that concurrent transfers do not result in data inconsistencies or deadlocks.

**Test Types:**

<div class="table-heading">Table 4.8: Test Types and Scope</div>

| Test Type | Scope | Tools |
|-----------|-------|-------|
| Unit Testing | Individual service methods and fraud rules | JUnit 5, Mockito |
| Integration Testing | Full request-to-database flow | Spring Boot Test |
| Manual API Testing | All REST endpoints | Postman |
| Frontend Testing | Angular pages and user flows | Browser (Chrome) |

#### iv. Test Cases

##### 1. Auth Module
<div class="table-heading">Table 4.9: Auth Module Test Cases</div>

| TC ID | Test Case | Input | Expected Output | Status |
|-------|-----------|-------|-----------------|--------|
| TC-01 | Valid user registration | Unique email, valid password | 201 Created | Pass |
| TC-02 | Duplicate email registration | Existing email | 409 Conflict | Pass |
| TC-03 | Valid login | Correct credentials | 200 OK, JWT returned | Pass |
| TC-04 | Invalid login | Wrong password | 401 Unauthorized | Pass |
| TC-05 | Missing JWT token | Protected endpoint request without Auth header | 401 Unauthorized | Pass |
| TC-06 | Insufficient role permissions | User role accessing Admin endpoint | 403 Forbidden | Pass |

##### 2. Wallet Module
<div class="table-heading">Table 4.10: Wallet Module Test Cases</div>

| TC ID | Test Case | Input | Expected Output | Status |
|-------|-----------|-------|-----------------|--------|
| TC-07 | View own wallet balance | Valid wallet ID | 200 OK, correct balance | Pass |
| TC-08 | Unauthorized wallet access | Requesting balance of another user's wallet | 403 Forbidden | Pass |
| TC-09 | Balance derivation from ledger | Multiple ledger entries | Balance = credits – debits | Pass |

##### 3. Transfer Module
<div class="table-heading">Table 4.11: Transfer Module Test Cases</div>

| TC ID | Test Case | Input | Expected Output | Status |
|-------|-----------|-------|-----------------|--------|
| TC-10 | Valid transfer (no fraud) | Sufficient balance, clean signals | 200 OK, status=COMPLETED | Pass |
| TC-11 | Insufficient balance | Amount > balance | 422 Unprocessable Entity | Pass |
| TC-12 | Negative transfer amount | Amount = -500 | 400 Bad Request | Pass |
| TC-13 | Transfer to self | from_wallet == to_wallet | 400 Bad Request | Pass |
| TC-14 | Transfer to invalid wallet | Non-existent to_wallet ID | 404 Not Found | Pass |
| TC-15 | Idempotent retry | Same idempotency key twice | Returns existing result, no duplicate | Pass |
| TC-16 | KYC limit exceeded | Daily total > KYC limit | 422 Limit Exceeded | Pass |

##### 4. Fraud Module
<div class="table-heading">Table 4.12: Fraud Module Test Cases</div>

| TC ID | Test Case | Input | Expected Output | Status |
|-------|-----------|-------|-----------------|--------|
| TC-17 | Amount threshold breach | Amount >> user historical average | Transaction FLAGGED (MAJOR) | Pass |
| TC-18 | Velocity rule breach | 6+ transactions in 10 minutes | Transaction FLAGGED | Pass |
| TC-19 | Geo-mismatch detection | Lat/long significantly far from IP location | Fraud flag triggered | Pass |
| TC-20 | Unrecognized device login | New device_id for transfer | OTP step-up required (MINOR) | Pass |
| TC-21 | Multiple minor flags | 2 MINOR flags on single transaction | Escalates to MAJOR flag | Pass |

##### 5. Admin Module
<div class="table-heading">Table 4.13: Admin Module Test Cases</div>

| TC ID | Test Case | Input | Expected Output | Status |
|-------|-----------|-------|-----------------|--------|
| TC-22 | Approve flagged transaction | Admin approves FLAGGED tx | Ledger posted, status=COMPLETED | Pass |
| TC-23 | Reject flagged transaction | Admin rejects FLAGGED tx | status=FAILED, funds not moved | Pass |
| TC-24 | Update fraud configuration | Admin submits new thresholds | 200 OK, rules dynamically updated | Pass |
| TC-25 | View audit logs | Admin requests audit history | 200 OK, paginated log list | Pass |

##### 6. KYC Module
<div class="table-heading">Table 4.14: KYC Module Test Cases</div>

| TC ID | Test Case | Input | Expected Output | Status |
|-------|-----------|-------|-----------------|--------|
| TC-26 | KYC document submission | Valid image upload | KYC status = PENDING | Pass |
| TC-27 | Invalid document format | Uploading .exe or .txt file | 400 Bad Request, rejected | Pass |
| TC-28 | KYC approval by admin | Admin approves pending KYC | KYC status = APPROVED, limits increased | Pass |

##### 7. Audit & Concurrency
<div class="table-heading">Table 4.15: Audit & Concurrency Test Cases</div>

| TC ID | Test Case | Input | Expected Output | Status |
|-------|-----------|-------|-----------------|--------|
| TC-29 | Audit log generation | Complete a fund transfer | New entry automatically saved in audit_logs | Pass |
| TC-30 | Concurrent transfers | Two simultaneous transfer requests | No race condition, correct final balance | Pass |

### 4.4.g System Implementation (4.8 System Implementation)

For the Digital Wallet Fraud Detection System, I implemented the system using a Phased Implementation Approach executed over fourteen weeks beginning July 1st and concluding on September 29th, 2026. Each phase concentrated systematically on specific functional areas, progressing methodically from organizational onboarding and architectural design to full-stack implementation across Spring Boot, Angular, and MySQL. This structured approach enabled me to translate regulatory guidelines, double-entry financial principles, and rule-based anomaly detection into an enterprise-grade digital payment prototype tailored to Fonepay Payment Service Ltd.'s ecosystem.

---

### • Week 1 (July 1 – July 7): Onboarding, Workstation Provisioning, and Environment Configuration

During the first week beginning July 1st, I participated in comprehensive onboarding activities at Fonepay Payment Service Ltd. I completed mandatory HR documentation, reviewed the organization's internal code of conduct, and signed non-disclosure agreements concerning proprietary payment processing protocols. My primary initial task was workstation provisioning and establishing an isolated development environment compliant with enterprise security standards. I configured the Java 26 Development Kit (JDK), Apache Maven 3.9, MySQL 9.1 Community Server, and the IntelliJ IDEA Ultimate development environment.

I conducted orientation sessions with the engineering team to familiarize myself with the existing digital wallet infrastructure, Git version control branching workflows, and commit conventions. I examined the project's repository structure, inspecting core dependencies including Spring Boot 4.1.0, Spring Security 6, Hibernate ORM, and Flyway database migration tools. Additionally, I attended an architectural briefing led by my industry supervisor, outlining the project objectives: establishing an ACID-compliant transaction engine capable of real-time fraud mitigation and automated administrative escalation. By the conclusion of the first week, I had verified my local database connectivity, successfully built the initial project skeleton, and established the development baseline for subsequent functional sprints.

<div class="center">
  <img src="docs/screenshots/week01_environment_setup.png" width="90%" style="border: 1px solid #334155; border-radius: 8px; margin: 12px 0; box-shadow: 0 4px 12px rgba(0,0,0,0.15);">
</div>
<div class="figure-heading">Figure 4.11: Development Environment Setup and Git Repository Orientation</div>

---

### • Week 2 (July 8 – July 14): Architecture Review, Compliance Analysis, and System Modeling

During the second week beginning July 8th, I concentrated on system architecture design and regulatory compliance research. I studied the existing Fonepay payment switch architecture, focusing on how payment service providers (PSPs) and payment service operators (PSOs) route interoperable transactions across retail bank networks. Concurrently, I reviewed the Nepal Rastra Bank (NRB) Payment and Settlement Act (2019) and the latest regulatory guidelines concerning electronic fund transfers, mandatory Know Your Customer (KYC) verification thresholds, daily transaction caps, and anti-money laundering (AML) reporting obligations.

Informing our technical roadmap with these standards, I collaborated with senior engineers to design the system architecture and modular breakdown for the Digital Wallet Fraud Detection System. I decomposed the application into eight decoupled backend modules: Auth, User Management, Wallet Management, KYC Processing, Transfer and Ledger Orchestration, Fraud Detection Engine, Admin Review Workflow, and Asynchronous Audit Logging. I formulated data models, class diagrams, and process workflows, specifying the entity relationships between users, multi-tiered wallets, transaction ledgers, fraud flags, and verification documents. I also prepared the initial Flyway migration scripts (`V1__init.sql` through subsequent versions) defining primary tables, foreign keys, decimal precision standards for financial ledgers, and indexing strategies to optimize high-throughput query performance.

<div class="center">
  <img src="docs/screenshots/week02_database_schema.png" width="90%" style="border: 1px solid #334155; border-radius: 8px; margin: 12px 0; box-shadow: 0 4px 12px rgba(0,0,0,0.15);">
</div>
<div class="figure-heading">Figure 4.12: MySQL 9.1 Database Relational Schema and Flyway Version History</div>

---

### • Week 3 (July 15 – July 21): Authentication and Security Module Implementation

As the project transitioned into backend development during the third week beginning July 15th, I took full ownership of the User Registration, Login, and Security infrastructure. I configured Spring Security 6 to enforce a stateless session creation policy using a custom `SecurityFilterChain`. I implemented the `CustomUserDetailsService` to authenticate credentials securely against the MySQL user store, utilizing BCrypt password hashing with an adaptive work factor to safeguard against brute-force attacks.

To ensure secure communication across client and server boundaries, I implemented JSON Web Token (JWT) authentication using the HMAC-SHA256 signing algorithm. I engineered a dual-token mechanism comprising short-lived access tokens (15-minute validity) and long-lived refresh tokens (7-day validity) stored within secure, HttpOnly, SameSite cookies to protect against Cross-Site Scripting (XSS) and Cross-Site Request Forgery (CSRF). I also designed a mandatory transaction Personal Identification Number (PIN) system, enforcing salted hashing prior to database storage. Furthermore, I developed the OTP step-up authentication workflow (`OtpService`), which generates cryptographically secure, time-sensitive numeric tokens with five-minute expirations for high-risk operations. I validated these authentication endpoints using comprehensive REST suites, confirming proper token issuance, claims extraction, and HTTP 401/403 authorization rejections for unauthenticated routes.

<div class="center">
  <img src="docs/screenshots/week03_jwt_auth_api.png" width="90%" style="border: 1px solid #334155; border-radius: 8px; margin: 12px 0; box-shadow: 0 4px 12px rgba(0,0,0,0.15);">
</div>
<div class="figure-heading">Figure 4.13: Spring Security 6 JWT Authentication and Device Binding API Test</div>

---

### • Week 4 (July 22 – July 28): User Profile and Multi-Tiered Wallet Module

During the fourth week beginning July 22nd, I focused on user profile management and digital wallet domain implementation. I developed the `/api/v1/users/me` endpoint, enabling authenticated clients to retrieve identity details, verification tiers, and linked wallet references. Recognizing the diverse financial needs of digital payment ecosystems, I designed a polymorphic wallet architecture supporting both **PERSONAL** and **BUSINESS** wallet types per user account.

A core engineering decision during this week was establishing the derived balance paradigm: in accordance with strict financial auditing standards, wallet balances are never stored as mutable scalar database columns. Instead, I structured the `Wallet` entity such that account balances are dynamically computed from the immutable aggregate of underlying ledger debit and credit entries. To ensure seamless onboarding, I created automated post-registration hooks that instantiate default personal wallets denominated in Nepalese Rupees (NPR). For merchant accounts, the system automatically provisions dedicated business wallets configured for commercial settlement. I developed repository layers with custom JPQL queries and integration tests to verify that wallet balances correctly aggregate historical ledger transactions under various account states.

<div class="center">
  <img src="docs/screenshots/week04_wallet_module.png" width="90%" style="border: 1px solid #334155; border-radius: 8px; margin: 12px 0; box-shadow: 0 4px 12px rgba(0,0,0,0.15);">
</div>
<div class="figure-heading">Figure 4.14: Multi-Tiered Wallet Module and Derived Balance Query Inspection</div>

---

### • Week 5 (July 29 – August 4): KYC Verification Pipeline and State Transitions

During the fifth week beginning July 29th, I engineered the Know Your Customer (KYC) verification module to satisfy NRB regulatory mandates. Digital wallets in Nepal operate under strict identity verification tiers; unverified accounts face severe daily transfer restrictions, whereas verified accounts enjoy expanded transaction privileges. I implemented the `KycDocument` entity and built the multipart file upload pipeline at `/api/v1/kyc/submit`, supporting document image uploads (Citizenship cards, Passports, and Driving Licenses) with MIME-type validation and file-size constraints.

I implemented a finite state machine managing user KYC lifecycles across defined status transitions: `NOT_SUBMITTED → PENDING → APPROVED` or `REJECTED`. To facilitate compliance review, I developed administrative endpoints at `/api/v1/admin/kyc/pending`, allowing authorized officers to inspect submitted document images, verify citizen identification numbers, and submit review verdicts with mandatory audit remarks. Approving a KYC submission automatically updates the user's KYC tier, which in turn unlocks higher transaction allowances across the payment engine. I conducted integration tests simulating valid submissions, duplicate requests, and invalid document extensions, verifying that state transitions strictly conformed to business rules.

<div class="center">
  <img src="docs/screenshots/week05_kyc_verification_api.png" width="90%" style="border: 1px solid #334155; border-radius: 8px; margin: 12px 0; box-shadow: 0 4px 12px rgba(0,0,0,0.15);">
</div>
<div class="figure-heading">Figure 4.15: Know Your Customer (KYC) Document Upload and Verification Pipeline</div>

---

### • Week 6 (August 5 – August 11): Double-Entry Ledger and Fund Transfer Orchestration

During the sixth week beginning August 5th, I built the most mission-critical financial component of the system: the **Transfer Service** and **Double-Entry Ledger (`LedgerPostingService`)**. In digital banking, data integrity is paramount; financial discrepancies or phantom funds can lead to catastrophic losses. To eliminate these risks, I implemented a strict double-entry bookkeeping architecture where every fund transfer generates an immutable, balanced pair of ledger entries:
1. A **DEBIT** entry reducing the sender's wallet balance.
2. An equal **CREDIT** entry increasing the recipient's wallet balance.

I orchestrated the end-to-end fund transfer transaction using Spring's `@Transactional` boundary with `Isolation.READ_COMMITTED` to maintain ACID compliance. Furthermore, I tackled network retry vulnerabilities by engineering an **Idempotency Key Handler**. Clients generate a unique UUID v4 idempotency key per transaction attempt. The `TransferService` checks whether the key has been previously processed: if duplicate requests arrive due to network timeouts, the system bypasses re-execution and safely returns the original transaction receipt, preventing duplicate fund deductions. I validated ledger balance parity across thousands of simulated unit test transactions, confirming that total debits always equal total credits across the system.

<div class="center">
  <img src="docs/screenshots/week06_double_entry_ledger.png" width="90%" style="border: 1px solid #334155; border-radius: 8px; margin: 12px 0; box-shadow: 0 4px 12px rgba(0,0,0,0.15);">
</div>
<div class="figure-heading">Figure 4.16: ACID-Compliant Double-Entry Ledger Orchestration with Matched Entries</div>

---

### • Week 7 (August 12 – August 18): Pessimistic Concurrency Locking and Dynamic Transaction Limit Validation

During the seventh week beginning August 12th, I addressed critical concurrency safety and transaction limit compliance. In high-concurrency payment switches, simultaneous transfer requests targeting the same wallet can induce race conditions, leading to double-spending. To eliminate this vulnerability, I developed the `WalletLockingService` employing database-level **pessimistic row-level locking** (`SELECT ... FOR UPDATE`). To prevent deadlock scenarios when two users transfer funds to each other simultaneously (User A → User B and User B → User A), I implemented a strict lock-ordering algorithm: the system sorts both wallet primary keys and consistently acquires locks in ascending numerical order, mathematically eliminating circular wait conditions.

Concurrently, I developed the `TransactionLimitValidator` component, which enforces dynamic daily transfer thresholds based on user KYC verification tiers:
- **Unverified Users (NOT_SUBMITTED):** Limited to NPR 5,000 daily.
- **Pending Users (PENDING):** Limited to NPR 10,000 daily.
- **Verified Users (APPROVED):** Permitted up to NPR 100,000 daily.

The validator queries the day's completed transfer aggregates and immediately rejects incoming transfers that would exceed the daily cap with an HTTP 422 Unprocessable Content exception. I authored multi-threaded concurrency unit tests (`WalletLockingServiceTest`) utilizing `CompletableFuture` and thread pools, verifying zero race conditions and perfect ledger consistency under heavy concurrent contention.

<div class="center">
  <img src="docs/screenshots/week07_concurrency_locking_test.png" width="90%" style="border: 1px solid #334155; border-radius: 8px; margin: 12px 0; box-shadow: 0 4px 12px rgba(0,0,0,0.15);">
</div>
<div class="figure-heading">Figure 4.17: Pessimistic Row Locking Concurrency and KYC Limit Validator Test Suite</div>

---

### • Week 8 (August 19 – August 25): Rule-Based Fraud Detection Engine Design and Implementation

During the eighth week beginning August 19th, I designed and implemented the centerpiece of the application: the **Pluggable, Multi-Signal Fraud Detection Engine**. In modern fintech platforms, static rule sets must evaluate incoming transactions synchronously in real-time without introducing perceptible latency to legitimate users. I established the core `FraudRule` interface, enabling decoupled, extensible rule components to inspect transaction payloads, historical spending patterns, and device telemetry.

I implemented five specialized fraud detection rules:
1. **`AmountThresholdRule`:** Calculates the user's historical rolling average transfer amount. If the incoming transfer exceeds this average by a configurable multiplier (e.g., 5× average), the transaction is flagged.
2. **`VelocityRule`:** Analyzes transaction frequencies within a sliding temporal window (e.g., more than 5 transfers within 10 minutes), flagging rapid automated cash-out attempts.
3. **`LocationAnomalyRule`:** Evaluates geographical coordinates between consecutive transactions. Utilizing the Haversine formula, it flags impossible travel speeds between geographically distant locations.
4. **`GeoMismatchRule`:** Compares the client device's reported IP geolocation against the transaction merchant's registered coordinate radius, detecting spoofed remote transactions.
5. **`DeviceAnomalyRule`:** Inspects incoming device fingerprints (User-Agent, Device ID, IP). If a transfer originates from an unrecognized, untrusted device, the rule triggers an alert.

The engine executes all registered rules, aggregates individual verdicts, and assigns a composite risk classification: **CLEAN** (instant commit), **MINOR** (triggers OTP step-up verification), or **MAJOR** (immediately holds funds and escalates to the administrative review queue).

<div class="center">
  <img src="docs/screenshots/week08_fraud_engine_test.png" width="90%" style="border: 1px solid #334155; border-radius: 8px; margin: 12px 0; box-shadow: 0 4px 12px rgba(0,0,0,0.15);">
</div>
<div class="figure-heading">Figure 4.18: Rule-Based Multi-Signal Fraud Detection Engine Test Execution</div>

---

### • Week 9 (August 26 – September 1): Admin Review Escalation, Asynchronous Audit Logging, and Dynamic Config

During the ninth week beginning August 26th, I developed administrative escalation workflows, dynamic rule management, and system auditing infrastructure. For transactions flagged with **MAJOR** severity, funds are held in escrow under `FLAGGED` status rather than posted to the ledger. I created administrative review endpoints (`/api/v1/admin/fraud/flagged`, `/api/v1/admin/fraud/{id}/approve`, and `/api/v1/admin/fraud/{id}/reject`). Upon admin approval, the held transaction executes its double-entry ledger posting and transitions to `COMPLETED`; upon rejection, the hold is released, reverting transaction status to `FAILED`.

To allow real-time operational flexibility without necessitating application restarts or redeployments, I developed the `FraudConfig` administrative endpoint (`GET/PUT /api/v1/admin/fraud/config`). Compliance officers can dynamically tune velocity window thresholds, amount multipliers, and geographical radius bounds directly via the API. Furthermore, I built the enterprise `AuditService` leveraging Spring's asynchronous event publisher (`@EventListener` and `@Async`). Critical actions—including user authentication, fund transfers, KYC approvals, and fraud overrides—are asynchronously serialized and persisted to the `audit_log` database table with actor IDs, IP addresses, action timestamps, and contextual JSON payloads, ensuring a tamper-evident audit trail for regulatory compliance.

<div class="center">
  <img src="docs/screenshots/week09_fraud_config_audit.png" width="90%" style="border: 1px solid #334155; border-radius: 8px; margin: 12px 0; box-shadow: 0 4px 12px rgba(0,0,0,0.15);">
</div>
<div class="figure-heading">Figure 4.19: Dynamic Fraud Configuration Management and Immutable Audit Trail Log</div>

---

### • Week 10 (September 2 – September 8): Angular Frontend Architecture, Routing, and Authentication UI

Transitioning into frontend development during the tenth week beginning September 2nd, I set up the modern Angular 18 single-page application. I established the component hierarchy, configured SCSS design tokens, and implemented responsive UI styling. I configured the Angular Router with modular lazy loading to optimize initial bundle delivery and application loading speeds.

To safeguard sensitive application states, I implemented functional route guards: `authGuard` verifies user wallet sessions and redirects unauthorized visitors to the login view, while `adminGuard` restricts administrative portals exclusively to users possessing the `ADMIN` role. I also built the `authInterceptor` HTTP interceptor, ensuring all outgoing API requests include `withCredentials: true` to seamlessly pass session cookies, while capturing HTTP 401 exceptions to trigger automated token refreshes.

My primary UI development during this week was creating the **Login** and **Register** interfaces. I developed reactive forms with client-side field validation, visual feedback for invalid email formats and password complexity, and smooth transition states. I integrated the frontend authentication service with backend endpoints, handling the two-factor OTP verification step-up seamlessly.

<div class="center">
  <img src="docs/screenshots/01_login.png" width="85%" style="border: 1px solid #ddd; border-radius: 6px; margin: 10px 0; box-shadow: 0 2px 8px rgba(0,0,0,0.1);">
</div>
<div class="figure-heading">Figure 4.20: User Login Interface with Form Validation</div>

<div class="center">
  <img src="docs/screenshots/02_register.png" width="85%" style="border: 1px solid #ddd; border-radius: 6px; margin: 10px 0; box-shadow: 0 2px 8px rgba(0,0,0,0.1);">
</div>
<div class="figure-heading">Figure 4.21: User Registration and Account Creation Interface</div>

---

### • Week 11 (September 9 – September 15): Core User Operations: Dashboard, Transactions, and QR Payments

During the eleventh week beginning September 9th, I built the primary user-facing operational views. I developed the central **User Dashboard (`/`)**, providing real-time financial visibility. The dashboard displays available wallet balances across personal and business accounts, quick-action navigation cards (Send Money, QR Pay, Pay Bills), user KYC verification status indicators, and an interactive ledger summary showcasing the latest credit and debit transactions.

I also developed the **Transaction History Page (`/transactions`)**, presenting a paginated, filterable table of all historical fund transfers. Each entry displays counterparty wallet details, transfer categories, transaction timestamps, and visual status badges (`COMPLETED`, `FLAGGED`, or `FAILED`). Furthermore, I implemented the **QR Payment Screen (`/qr`)** utilizing the `angularx-qrcode` and `jsQR` libraries. The interface dynamically generates EMV-compliant QR codes encoding the user's wallet identifier and requested amount, while providing a real-time camera scanner modal enabling rapid peer-to-peer (P2P) and peer-to-merchant (P2M) payments.

<div class="center">
  <img src="docs/screenshots/03_dashboard.png" width="85%" style="border: 1px solid #ddd; border-radius: 6px; margin: 10px 0; box-shadow: 0 2px 8px rgba(0,0,0,0.1);">
</div>
<div class="figure-heading">Figure 4.22: Digital Wallet Main Dashboard with Real-Time Balance Display</div>

<div class="center">
  <img src="docs/screenshots/04_transactions.png" width="85%" style="border: 1px solid #ddd; border-radius: 6px; margin: 10px 0; box-shadow: 0 2px 8px rgba(0,0,0,0.1);">
</div>
<div class="figure-heading">Figure 4.23: Comprehensive Transaction History and Status View</div>

<div class="center">
  <img src="docs/screenshots/05_qr_payment.png" width="85%" style="border: 1px solid #ddd; border-radius: 6px; margin: 10px 0; box-shadow: 0 2px 8px rgba(0,0,0,0.1);">
</div>
<div class="figure-heading">Figure 4.24: Dynamic QR Code Payment and Real-Time Scanner Screen</div>

---

### • Week 12 (September 16 – September 22): Admin Fraud Review Queue, Dynamic Settings, and Analytics

During the twelfth week beginning September 16th, I concentrated on administrative portals and fraud monitoring interfaces. I developed the **Admin Fraud Review Queue (`/admin/fraud-review`)**, designed specifically for compliance and risk management teams. The queue displays transactions held under `FLAGGED` status, presenting contextual fraud indicators such as triggered rule names (e.g., Velocity Spike, Amount Deviation), risk severity scores, counterparty information, and client device telemetry. Compliance officers can inspect full transaction metadata and execute one-click **Approve** or **Reject** decisions, instantly communicating with the backend review workflow.

I also developed the **Fraud Settings Configuration Interface (`/admin/fraud-settings`)**, providing interactive controls to adjust rule thresholds in real time. Administrators can modify velocity count maximums, sliding window durations, amount standard deviation multipliers, and geographical tolerance boundaries without code modifications. Additionally, I implemented the **Admin Analytics and Reports Dashboard (`/admin/analytics`)**, integrating Chart.js to render real-time visualizations of transaction volume trends, fraud incident distributions by rule type, daily transfer aggregates, and overall system approval metrics.

<div class="center">
  <img src="docs/screenshots/08_analytics.png" width="85%" style="border: 1px solid #ddd; border-radius: 6px; margin: 10px 0; box-shadow: 0 2px 8px rgba(0,0,0,0.1);">
</div>
<div class="figure-heading">Figure 4.25: Executive Fraud Analytics and Financial Reports Dashboard</div>

<div class="center">
  <img src="docs/screenshots/06_fraud_review.png" width="85%" style="border: 1px solid #ddd; border-radius: 6px; margin: 10px 0; box-shadow: 0 2px 8px rgba(0,0,0,0.1);">
</div>
<div class="figure-heading">Figure 4.26: Real-Time Fraud Review Queue for Held Transactions</div>

<div class="center">
  <img src="docs/screenshots/07_fraud_settings.png" width="85%" style="border: 1px solid #ddd; border-radius: 6px; margin: 10px 0; box-shadow: 0 2px 8px rgba(0,0,0,0.1);">
</div>
<div class="figure-heading">Figure 4.27: Dynamic Fraud Rule Configuration and Threshold Tuning Interface</div>

---

### • Week 13 (September 23 – September 27): Identity Verification Portals and Merchant Lifecycle Management

During the thirteenth week beginning September 23rd, I implemented the remaining user compliance and commercial onboarding portals. I constructed the **KYC Document Submission View (`/kyc`)**, providing an intuitive interface for users to select identification document types (Citizenship, Passport, Driving License), input unique document numbers, and upload front and back identification imagery with client-side preview and file-size validation.

For administrative compliance personnel, I created the **Admin KYC Review Queue (`/admin/kyc-review`)**, rendering pending applicant cards with interactive image modal viewers, user profile summaries, and quick-action Approve and Reject controls. Concurrently, I implemented the **Merchant Onboarding Portal (`/merchant/onboard`)**, allowing commercial entities to register store names, business categories, tax identification numbers (PAN/VAT), and business wallet settlements. Correspondingly, I delivered the **Admin Merchant Review Queue (`/admin/merchants`)** to enable administrators to verify commercial legitimacy and activate merchant payment acceptance capabilities.

<div class="center">
  <img src="docs/screenshots/09_kyc_submit.png" width="85%" style="border: 1px solid #ddd; border-radius: 6px; margin: 10px 0; box-shadow: 0 2px 8px rgba(0,0,0,0.1);">
</div>
<div class="figure-heading">Figure 4.28: User KYC Document Submission Portal</div>

<div class="center">
  <img src="docs/screenshots/10_kyc_review.png" width="85%" style="border: 1px solid #ddd; border-radius: 6px; margin: 10px 0; box-shadow: 0 2px 8px rgba(0,0,0,0.1);">
</div>
<div class="figure-heading">Figure 4.29: Administrative KYC Verification and Document Review Queue</div>

<div class="center">
  <img src="docs/screenshots/11_merchant_onboarding.png" width="85%" style="border: 1px solid #ddd; border-radius: 6px; margin: 10px 0; box-shadow: 0 2px 8px rgba(0,0,0,0.1);">
</div>
<div class="figure-heading">Figure 4.30: Commercial Entity Merchant Onboarding Portal</div>

<div class="center">
  <img src="docs/screenshots/12_merchant_review.png" width="85%" style="border: 1px solid #ddd; border-radius: 6px; margin: 10px 0; box-shadow: 0 2px 8px rgba(0,0,0,0.1);">
</div>
<div class="figure-heading">Figure 4.31: Administrative Merchant Verification and Approval Queue</div>

---

### • Week 14 (September 28 – September 29): End-to-End Integration, Audit Trail Verification, and System Handover

During the final sprint spanning September 28th through September 29th, 2026, I performed comprehensive end-to-end integration testing, bug resolution, and final documentation activities. I executed full lifecycle integration runs across the complete application workflow:
`New User Registration → KYC Document Upload → Admin KYC Approval → Wallet Balance Derivation → P2P Fund Transfer Initiation → Fraud Rule Evaluation → Anomaly Flagging (MAJOR) → Escrow Hold → Admin Review Decision → Double-Entry Ledger Commit → Immutable Audit Logging`.

I resolved integration issues encountered during client-server testing, including CORS preflight header handling, cookie serialization between different localhost ports, and token refresh retry loops in the Angular HTTP interceptor. I verified that the **Admin Audit Logs View (`/admin/audit-logs`)** properly displayed chronological, immutable records of all system events, including exact timestamps, originating IP addresses, acting user IDs, event categories (AUTH, TRANSFER, FRAUD_CONFIG, KYC), and serialized payload snapshots.

<div class="center">
  <img src="docs/screenshots/13_audit_logs.png" width="85%" style="border: 1px solid #ddd; border-radius: 6px; margin: 10px 0; box-shadow: 0 2px 8px rgba(0,0,0,0.1);">
</div>
<div class="figure-heading">Figure 4.32: Immutable System Audit Trail and Event Log</div>

To validate backend stability, I executed the full automated Maven test suite, confirming that all unit tests—including `AmountThresholdRuleTest`, `LedgerPostingServiceTest`, and `WalletLockingServiceTest`—passed with zero failures and zero concurrency deadlocks. On September 29th, 2026, I successfully concluded my internship responsibilities, presented the fully functional prototype to my industry supervisor at Fonepay Payment Service Ltd., and compiled all architectural diagrams, test logs, and frontend screenshots into the final internship report documentation.

<div class="page-break"></div>

# CHAPTER 5: CONCLUSION AND RECOMMENDATION

## 5.1 Conclusion

This internship at Fonepay Payment Service Ltd. provided a comprehensive and practical experience in designing and developing a production-grade fintech application. Over the course of three months, the Digital Wallet Fraud Detection System was successfully built as a secure, full-stack application. The project successfully bridged the gap between theoretical knowledge and practical application by implementing core features such as a rule-based fraud detection engine, an ACID-compliant transaction ledger, role-based access control, and a fully functional Angular frontend.

Beyond technical skills, the internship provided valuable exposure to real-world software engineering practices, agile workflows, and team collaboration. The experience confirmed that building reliable financial software demands rigorous attention to security, concurrency, and regulatory compliance, ultimately contributing to significant personal and professional growth.

## 5.2 Recommendation

Based on the current state of the system, several enhancements are recommended for future development. The primary recommendation is to integrate a machine learning model to complement the existing rule-based fraud engine, enabling the system to adapt to evolving, complex fraud patterns automatically. Additionally, adopting an event-driven architecture using message brokers like Apache Kafka would decouple fraud detection from the main transaction flow, significantly improving processing speeds and system scalability.

Further improvements should include conducting formal load testing to validate concurrency management, integrating a live SMS/email provider for real OTP verification, and adding multi-currency support with real-time exchange rates. Finally, establishing a robust CI/CD pipeline and exploring cryptographically secure audit logs would ensure the system meets the highest standards of automated deployment and enterprise security.

<div class="page-break"></div>

# Bibliography

Abdirahman, A. A., Hashi, A. O., Dahir, U. M., Elmi, M. A., & Rodriguez, O. E. R. (2024). Enhancing security in mobile wallet payments: Machine learning-based fraud detection across prominent wallet platforms. *International Journal of Electronics and Communication Engineering, 11*(3), 96–105. https://doi.org/10.14445/23488549/IJECE-V11I3P110

Freeman, A. (2022). *Pro Angular 16: Build powerful and dynamic web apps* (5th ed.). Apress.

Furlonger, D., & Valdes, R. (2019). *The real business of blockchain: How leaders can create value in a new digital age*. Harvard Business Review Press.

Kleppmann, M. (2017). *Designing data-intensive applications: The big ideas behind reliable, scalable, and maintainable systems*. O'Reilly Media.

Nepal Rastra Bank. (2024). *Annual report on payment and settlement systems 2023/24*. Nepal Rastra Bank. https://www.nrb.org.np

Ramos, C., Loução, S., Pimentel, P., & Gonçalves, J. (2022). Mobile payment adoption: A systematic literature review. *Journal of Theoretical and Applied Electronic Commerce Research, 17*(2), 547–568. https://doi.org/10.3390/jtaer17020029

Statista. (2024). *Global IT industry market size 2019–2028*. Statista Research Department. https://www.statista.com/statistics/267202/global-it-industry-turnover

Walls, C. (2022). *Spring Boot in action* (2nd ed.). Manning Publications.

Wang, J. (2024). Fraud detection in digital payment technologies using machine learning. *Journal of Economic Theory and Business Management, 4*(03), 21–27. https://doi.org/10.5281/zenodo.10926495

World Bank. (2023). *The global findex database 2022: Measuring financial inclusion and the fintech revolution*. The World Bank. https://www.worldbank.org/en/publication/globalfindex

<div class="page-break"></div>

# Annexes

## Annex A: System Screenshots

> **Note:** Replace each placeholder below with an actual screenshot before final submission.

### Annex A.1 – Login Page
*[Insert screenshot of the Login page]*

### Annex A.2 – Registration Page
*[Insert screenshot of the Register page]*

### Annex A.3 – Dashboard
*[Insert screenshot of the main Dashboard showing wallet balances and recent transactions]*

### Annex A.4 – Transaction History
*[Insert screenshot of the Transactions History page]*

### Annex A.5 – Fund Transfer Flow
*[Insert screenshot of the transfer initiation screen]*

### Annex A.6 – QR Payment Screen
*[Insert screenshot of the QR code payment screen]*

### Annex A.7 – Fraud Review Queue (Admin)
*[Insert screenshot of the Admin Fraud Review queue showing FLAGGED transactions]*

### Annex A.8 – Fraud Settings / Config (Admin)
*[Insert screenshot of the Fraud Settings page showing configurable rule thresholds]*

### Annex A.9 – KYC Submission (User)
*[Insert screenshot of the KYC document submission page]*

### Annex A.10 – KYC Review (Admin)
*[Insert screenshot of the Admin KYC Review queue]*

### Annex A.11 – Merchant Onboarding
*[Insert screenshot of the Merchant Onboarding page]*

### Annex A.12 – Admin Analytics Dashboard
*[Insert screenshot of the Admin Analytics / Reports page]*

### Annex A.13 – Audit Logs (Admin)
*[Insert screenshot of the Audit Logs page]*

<div class="page-break"></div>

## Annex B: API Endpoint Summary

<div class="table-heading">Table A.1: API Endpoint Summary</div>

| Method | Endpoint | Description | Auth |
|--------|----------|-------------|------|
| POST | `/api/auth/register` | Register a new user | No |
| POST | `/api/auth/login` | Login and receive JWT | No |
| GET | `/api/users/me` | Get current user profile | USER |
| GET | `/api/wallets` | List user wallets | USER |
| POST | `/api/transfers` | Initiate a fund transfer | USER |
| GET | `/api/transactions` | Get transaction history | USER |
| POST | `/api/kyc/submit` | Submit KYC documents | USER |
| GET | `/api/admin/kyc/pending` | List pending KYC submissions | ADMIN |
| POST | `/api/admin/kyc/{id}/approve` | Approve a KYC submission | ADMIN |
| GET | `/api/admin/fraud/flagged` | List flagged transactions | ADMIN |
| POST | `/api/admin/fraud/{id}/approve` | Approve flagged transaction | ADMIN |
| POST | `/api/admin/fraud/{id}/reject` | Reject flagged transaction | ADMIN |
| GET | `/api/admin/fraud/config` | Get fraud detection configuration | ADMIN |
| PUT | `/api/admin/fraud/config` | Update fraud rule thresholds | ADMIN |
| GET | `/api/admin/audit-logs` | View audit logs | ADMIN |

<div class="page-break"></div>

## Annex C: Technology Version Matrix

<div class="table-heading">Table A.2: Technology Version Matrix</div>

| Technology | Version | License |
|------------|---------|---------|
| Java | 26 | GPL v2 with Classpath Exception |
| Spring Boot | 4.1.0 | Apache 2.0 |
| Spring Security | 6.x | Apache 2.0 |
| Hibernate | 6.x | LGPL 2.1 |
| Flyway | 10.x | Apache 2.0 |
| Bucket4j | 8.x | Apache 2.0 |
| MySQL | 9.1 | GPL v2 |
| Angular | 18 | MIT |
| TypeScript | 5.x | Apache 2.0 |
| Node.js | 20 LTS | MIT |

---

*End of Internship Report*
