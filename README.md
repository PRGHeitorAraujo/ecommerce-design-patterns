# 🛒 E-commerce API — Design Patterns com Spring Boot

API REST de pedidos desenvolvida como projeto de portfólio para demonstrar a aplicação prática de **6 Padrões de Projeto do GoF** em um cenário real de e-commerce, utilizando **Java 17** e **Spring Boot 3**.

---

## 📐 Padrões de Projeto Aplicados

### 1. Strategy — Métodos de Pagamento
**Localização:** `patterns/strategy/payment/`

Permite trocar o algoritmo de pagamento em tempo de execução sem alterar o código cliente. Cada método de pagamento (PIX, Cartão de Crédito, Boleto) é uma implementação independente da interface `PaymentStrategy`.

```
PaymentStrategy (interface)
├── PixPaymentStrategy       → gera QR Code, pagamento instantâneo
├── CreditCardPaymentStrategy → envia para gateway de autorização
└── BoletoPaymentStrategy    → gera boleto com vencimento em 7 dias
```

O `PaymentContext` recebe todas as implementações via injeção de dependência do Spring e seleciona a correta em tempo de execução.

---

### 2. Strategy — Descontos
**Localização:** `patterns/strategy/discount/`

Mesma estrutura, aplicada ao cálculo de descontos. A estratégia é escolhida com base no método de pagamento ou cupom informado.

```
DiscountStrategy (interface)
├── NoDiscountStrategy          → sem desconto
├── PercentageDiscountStrategy  → 5% para pagamentos via PIX
└── CouponDiscountStrategy      → valor fixo via cupom (PROMO10, PROMO20, PROMO50)
```

---

### 3. Observer — Eventos de Pedido
**Localização:** `patterns/observer/`

Quando o status de um pedido muda, o `OrderEventPublisher` notifica todos os observadores registrados automaticamente, sem acoplamento direto entre eles.

```
OrderObserver (interface)
├── EmailNotificationObserver → loga o envio de e-mail ao cliente
└── StockUpdateObserver       → deduz do estoque ao confirmar o pedido
```

> Para adicionar um novo comportamento (ex: notificação por SMS), basta criar uma nova classe que implemente `OrderObserver` e anotá-la com `@Component`. Nenhum código existente precisa ser alterado.

---

### 4. Facade — Pipeline de Processamento
**Localização:** `patterns/facade/OrderFacade.java`

Esconde a complexidade do fluxo de processamento de um pedido atrás de um único método `processOrder()`. O `OrderService` não precisa conhecer os detalhes de validação, desconto, pagamento ou notificação.

```
OrderFacade.processOrder()
  ├── 1. Chain of Responsibility → valida o pedido
  ├── 2. Strategy (Discount)     → calcula e aplica desconto
  ├── 3. Strategy (Payment)      → processa o pagamento
  └── 4. Observer                → notifica os observadores
```

---

### 5. Chain of Responsibility — Validação
**Localização:** `patterns/chain/`

A validação do pedido passa por uma cadeia de handlers em sequência. Se qualquer validação falhar, uma exceção é lançada e a cadeia para. Se passar em todas, o pedido segue para processamento.

```
CustomerValidationHandler → StockValidationHandler → PaymentValidationHandler
```

| Handler | O que valida |
|---------|-------------|
| `CustomerValidationHandler` | Cliente existe e está ativo |
| `StockValidationHandler` | Quantidade disponível em estoque para cada item |
| `PaymentValidationHandler` | Método de pagamento informado e valor maior que zero |

---

### 6. Builder — Construção de Pedidos
**Localização:** `patterns/builder/OrderBuilder.java`

Constrói objetos `Order` complexos de forma fluente e legível, sem expor um construtor com muitos parâmetros.

```java
Order order = OrderBuilder.newOrder()
    .forCustomer(customer)
    .withPaymentMethod(PaymentMethod.PIX)
    .withCoupon("PROMO10")
    .addItem(item1)
    .addItem(item2)
    .build();
```

---

### 7. Singleton — Beans Spring
Todos os `@Service`, `@Component` e `@Repository` são gerenciados pelo container do Spring com escopo singleton por padrão — uma única instância compartilhada durante todo o ciclo de vida da aplicação.

---

## 🚀 Como Executar

### Pré-requisitos
- **Java 17+** — [Download Adoptium](https://adoptium.net)
- **Maven 3.8+** ou abrir direto no **IntelliJ IDEA** (que gerencia Maven automaticamente)

### Rodando com IntelliJ IDEA
1. Clone o repositório
2. Abra a pasta `ecommerce-patterns` no IntelliJ IDEA
3. Aguarde o download das dependências Maven
4. Execute a classe `EcommerceApplication`
5. Acesse `http://localhost:8080`

### Rodando com Maven
```bash
git clone https://github.com/PRGHeitorAraujo/ecommerce-design-patterns.git
cd ecommerce-design-patterns
mvn spring-boot:run
```

---

## 🗄️ Banco de Dados

A aplicação usa **H2 (in-memory)** — sem configuração necessária. O banco é criado e populado automaticamente ao iniciar.

**Console H2:** `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:ecommercedb`
- Usuário: `sa` | Senha: *(vazia)*

### Dados pré-carregados

| ID | Produto | Preço | Estoque |
|----|---------|-------|---------|
| 1 | Notebook Dell Inspiron | R$ 3.499,99 | 10 |
| 2 | Mouse Logitech MX Master 3 | R$ 399,90 | 25 |
| 3 | Teclado Mecânico Redragon | R$ 299,90 | 15 |

| ID | Cliente | E-mail |
|----|---------|--------|
| 1 | João Silva | joao.silva@email.com |
| 2 | Maria Santos | maria.santos@email.com |

---

## 📡 Endpoints da API

### Produtos
| Método | Endpoint | Descrição |
|--------|----------|-----------|
| `GET` | `/api/products` | Lista todos os produtos |
| `GET` | `/api/products/{id}` | Busca produto por ID |
| `POST` | `/api/products` | Cadastra novo produto |

### Clientes
| Método | Endpoint | Descrição |
|--------|----------|-----------|
| `GET` | `/api/customers` | Lista todos os clientes |
| `GET` | `/api/customers/{id}` | Busca cliente por ID |
| `POST` | `/api/customers` | Cadastra novo cliente |

### Pedidos
| Método | Endpoint | Descrição |
|--------|----------|-----------|
| `POST` | `/api/orders` | Cria e processa um pedido |
| `GET` | `/api/orders` | Lista todos os pedidos |
| `GET` | `/api/orders/{id}` | Busca pedido por ID |
| `GET` | `/api/orders/customer/{id}` | Lista pedidos de um cliente |

---

## 🧪 Exemplos de Requisição

### Pedido com PIX (desconto automático de 5%)
```json
POST /api/orders
{
  "customerId": 1,
  "paymentMethod": "PIX",
  "items": [
    { "productId": 1, "quantity": 1 },
    { "productId": 2, "quantity": 2 }
  ]
}
```

### Pedido com Cupom de Desconto
```json
POST /api/orders
{
  "customerId": 2,
  "paymentMethod": "CREDIT_CARD",
  "couponCode": "PROMO20",
  "items": [
    { "productId": 3, "quantity": 1 }
  ]
}
```

### Cupons disponíveis
| Cupom | Desconto |
|-------|----------|
| `PROMO10` | R$ 10,00 |
| `PROMO20` | R$ 20,00 |
| `PROMO50` | R$ 50,00 |

---

### Exemplo de Resposta
```json
{
  "id": 1,
  "customerName": "João Silva",
  "items": [
    {
      "productName": "Notebook Dell Inspiron",
      "quantity": 1,
      "unitPrice": 3499.99,
      "subtotal": 3499.99
    }
  ],
  "status": "CONFIRMED",
  "paymentMethod": "PIX",
  "totalAmount": 3499.99,
  "discountAmount": 175.00,
  "finalAmount": 3324.99,
  "couponCode": null,
  "createdAt": "2026-06-26T10:00:00"
}
```

---

## 🏗️ Estrutura do Projeto

```
src/main/java/com/portfolio/ecommerce/
├── config/          # DataInitializer — dados de exemplo
├── controller/      # Endpoints REST
├── dto/             # Request e Response records
├── exception/       # BusinessException + GlobalExceptionHandler
├── model/           # Entidades JPA (Order, Customer, Product, OrderItem)
│   └── enums/       # OrderStatus, PaymentMethod
├── patterns/
│   ├── builder/     # OrderBuilder
│   ├── chain/       # Cadeia de validação
│   ├── facade/      # OrderFacade
│   ├── observer/    # Notificações por evento
│   └── strategy/
│       ├── discount/  # Estratégias de desconto
│       └── payment/   # Estratégias de pagamento
├── repository/      # Spring Data JPA
└── service/         # Regras de negócio
```

---

## 🛠️ Tecnologias

- **Java 17**
- **Spring Boot 3.2**
- **Spring Data JPA**
- **H2 Database** (in-memory)
- **Lombok**
- **Bean Validation (Jakarta)**
- **Maven**

---

## 📚 Referências

- [Refactoring Guru — Design Patterns](https://refactoring.guru/design-patterns)
- [GoF — Design Patterns: Elements of Reusable Object-Oriented Software](https://en.wikipedia.org/wiki/Design_Patterns)
- [Spring Boot Documentation](https://docs.spring.io/spring-boot/docs/current/reference/html/)
