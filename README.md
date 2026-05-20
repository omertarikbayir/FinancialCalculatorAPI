# Financial Calculator API

> **A production-ready Spring Boot microservice for financial calculations**

[![Java](https://img.shields.io/badge/Java-17-blue.svg)](https://openjdk.org/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2-green.svg)](https://spring.io/projects/spring-boot)
[![Redis](https://img.shields.io/badge/Redis-Caching-red.svg)](https://redis.io/)
[![Docker](https://img.shields.io/badge/Docker-Ready-blue.svg)](https://www.docker.com/)
[![Kubernetes](https://img.shields.io/badge/Kubernetes-Ready-blue.svg)](https://kubernetes.io/)
[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg)](https://opensource.org/licenses/MIT)

> 🇹🇷 Türkçe | 🇬🇧 English

---

## 🇬🇧 English

### Project Summary

**Financial Calculator API** is a clean, well-tested, and cloud-native REST API that provides essential financial calculations:

- Loan amortization (monthly payment & total cost)
- Real-time currency conversion (via Frankfurter API)
- Income tax estimation
- Investment future value projection

The project follows **senior-level engineering practices**: layered architecture, Redis caching, comprehensive testing, Swagger documentation, Docker + Kubernetes deployment, and CI/CD with GitHub Actions.

### Use Cases

- Banking and financial applications needing loan calculations
- E-commerce platforms requiring currency conversion
- Personal finance management tools
- Investment advisory services
- Tax estimation systems

### Technology Stack

| Layer | Technology | Purpose |
|-------|------------|---------|
| Framework | Spring Boot 3.2 + Java 17 | Core runtime |
| API Documentation | Springdoc OpenAPI 2.5 | Swagger UI |
| Caching | Redis + Spring Cache | Performance optimization |
| HTTP Client | WebClient (Reactive) | External API calls |
| Testing | JUnit 5 + Mockito + Spring Boot Test | High test coverage |
| Code Coverage | JaCoCo | Quality metrics |
| Containerization | Docker + docker-compose | Portable deployment |
| Orchestration | Kubernetes | Scalable microservice management |
| CI/CD | GitHub Actions | Automated testing & build |

### Project Structure

```
FinancialCalculatorAPI/
│   .gitignore
│   docker-compose.yml
│   Dockerfile
│   k8s-deployment.yaml
│   LICENSE
│   mvnw
│   mvnw.cmd
│   pom.xml
│   README.md
│
├───.github/
│   └───workflows/
│           java-ci.yml
│
├───.mvn/
│   └───wrapper/
│           maven-wrapper.jar
│           maven-wrapper.properties
│           MavenWrapperDownloader.java
│
└───src/
    ├───main/
    │   ├───java/
    │   │   └───com/financial/calculator/
    │   │       │   FinancialCalculatorApplication.java
    │   │       │
    │   │       ├───controller/
    │   │       │       FinancialController.java
    │   │       │
    │   │       ├───exception/
    │   │       │       GlobalExceptionHandler.java
    │   │       │
    │   │       ├───model/
    │   │       │       CalculationResult.java
    │   │       │       LoanRequest.java
    │   │       │
    │   │       └───service/
    │   │               CurrencyService.java
    │   │               InvestmentService.java
    │   │               LoanService.java
    │   │               TaxService.java
    │   │
    │   └───resources/
    │           application.properties
    │
    └───test/
        ├───java/
        │   └───com/financial/calculator/
        │       │   FinancialCalculatorIntegrationTest.java
        │       │
        │       ├───controller/
        │       │       FinancialControllerTest.java
        │       │
        │       └───service/
        │               CurrencyServiceTest.java
        │               InvestmentServiceTest.java
        │               LoanServiceTest.java
        │
        └───resources/
                application.properties
```

### Architecture

```
┌─────────────────┐     ┌──────────────────┐     ┌─────────────────┐
│   Controller    │────▶│     Service      │────▶│   External API  │
│  (REST Layer)   │     │  (Business Logic)│     │ (Frankfurter)   │
└─────────────────┘     └──────────────────┘     └─────────────────┘
                               │
                               ▼
                        ┌──────────────┐
                        │    Redis     │
                        │   (Cache)    │
                        └──────────────┘
```

### Features

| Feature | Description | Status |
|---------|-------------|--------|
| ✅ **Loan Calculations** | Monthly payment & total repayment | Done |
| ✅ **Currency Conversion** | Live FX rates from Frankfurter (ECB) | Done |
| ✅ **Tax Estimation** | Simple flat-rate income tax | Done |
| ✅ **Investment Projection** | Compound growth calculation | Done |
| ✅ **Redis Caching** | High-performance loan calculations | Done |
| ✅ **Swagger Documentation** | Auto-generated OpenAPI spec | Done |
| ✅ **Docker + Kubernetes** | Production-grade containerization | Done |
| ✅ **GitHub Actions CI** | Automated build & test pipeline | Done |
| ✅ **JaCoCo Coverage** | Code coverage reporting | Done |

### API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/v1/loan/monthly-payment` | Monthly loan payment calculation |
| POST | `/api/v1/currency/convert` | Real-time currency conversion |
| GET | `/api/v1/tax/income` | Income tax estimation |
| GET | `/api/v1/investment/future-value` | Investment growth projection |

**Swagger UI:** `http://localhost:8080/swagger-ui.html`

### Getting Started

#### Prerequisites
- Java 17+
- Maven 3.9+
- Docker & Docker Compose (optional)
- Redis (optional - falls back to in-memory)

#### Local Development
```bash
# Clone the repository
git clone https://github.com/omertarikbayir/FinancialCalculatorAPI.git
cd FinancialCalculatorAPI

# Build and run
mvn clean package
java -jar target/calculator-api-1.0.0.jar
```

#### With Docker Compose
```bash
docker-compose up --build
```

#### Kubernetes Deployment
```bash
kubectl apply -f k8s-deployment.yaml
```

### API Usage Examples

#### Loan Monthly Payment
```bash
curl -X POST http://localhost:8080/api/v1/loan/monthly-payment \
  -H "Content-Type: application/json" \
  -d '{
    "principal": 250000,
    "annualRate": 4.5,
    "years": 15
  }'
```

**Response:**
```json
{
  "type": "monthly_payment",
  "value": 1919.47
}
```

#### Currency Conversion
```bash
curl "http://localhost:8080/api/v1/currency/convert?amount=1000&from=USD&to=EUR"
```

#### Income Tax
```bash
curl "http://localhost:8080/api/v1/tax/income?income=120000&rate=25"
```

#### Investment Future Value
```bash
curl "http://localhost:8080/api/v1/investment/future-value?principal=50000&rate=7&years=10"
```

### Testing

```bash
# Run all tests
mvn test

# Generate JaCoCo coverage report
mvn jacoco:report
```

Reports are generated under `target/site/jacoco/`.

### Code Example

```java
@Service
public class LoanService {
    
    @Cacheable(value = "loanCalculations", key = "#request.principal + '_' + #request.annualRate + '_' + #request.years")
    public CalculationResult calculateMonthlyPayment(LoanRequest request) {
        double monthlyRate = request.getAnnualRate() / 100 / 12;
        int months = request.getYears() * 12;
        
        double monthlyPayment = request.getPrincipal() *
            (monthlyRate * Math.pow(1 + monthlyRate, months)) /
            (Math.pow(1 + monthlyRate, months) - 1);
        
        return new CalculationResult("monthly_payment", round(monthlyPayment));
    }
}
```

### Future Roadmap

- [ ] Add Resilience4j circuit breaker for external calls
- [ ] Implement progressive tax brackets
- [ ] Add Testcontainers for integration tests
- [ ] Introduce rate limiting
- [ ] Add OpenTelemetry tracing
- [ ] Add Prometheus metrics

---

## 🇹🇷 Türkçe

### Proje Özeti

**Financial Calculator API**, kredi, döviz, vergi ve yatırım hesaplamalarını yapan, production-ready bir Spring Boot mikro servisidir.

### Özellikler

| Özellik | Açıklama |
|---------|----------|
| ✅ **Kredi Hesaplamaları** | Aylık taksit ve toplam geri ödeme |
| ✅ **Döviz Dönüşümü** | Frankfurter API ile gerçek zamanlı kur |
| ✅ **Vergi Tahmini** | Basit gelir vergisi hesaplama |
| ✅ **Yatırım Projeksiyonu** | Bileşik getiri hesaplama |
| ✅ **Redis Önbellekleme** | Yüksek performanslı hesaplamalar |
| ✅ **Docker + Kubernetes** | Buluta hazır dağıtım |
| ✅ **CI/CD Pipeline** | Otomatik test ve derleme |

### Hızlı Başlangıç

```bash
# Projeyi klonla
git clone https://github.com/omertarikbayir/FinancialCalculatorAPI.git
cd FinancialCalculatorAPI

# Derle ve çalıştır
mvn clean package
java -jar target/calculator-api-1.0.0.jar

# Docker ile
docker-compose up --build
```

### API Kullanımı

| Metot | Endpoint | Açıklama |
|-------|----------|----------|
| POST | `/api/v1/loan/monthly-payment` | Aylık kredi taksiti |
| POST | `/api/v1/currency/convert` | Döviz dönüşümü |
| GET | `/api/v1/tax/income` | Gelir vergisi |
| GET | `/api/v1/investment/future-value` | Yatırım getirisi |

---

## 📝 Notlar | Notes

- Bu proje **production-ready** seviyesinde tasarlanmıştır | This project is designed as **production-ready**
- Redis yoksa uygulama **in-memory cache** ile çalışır | Falls back to in-memory cache if Redis unavailable
- Frankfurter API ücretsizdir ve **günlük 1000 istek** limiti vardır | Frankfurter API is free with **1000 requests/day** limit

---

## 📄 Lisans | License

MIT License - detaylar için [LICENSE](LICENSE) dosyasına bakın | See [LICENSE](LICENSE) file for details.

---

**Made with care by a senior-level engineering mindset.**