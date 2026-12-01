# Exercícios de Diagrama de Classes

## Sistema de Pagamentos
```mermaid
classDiagram
    class ESituacao {
        <<enumeration>>
        ANÁLISE,
        EFETIVADA,
        TRANSITO,
        ENTREGUE
    }
    
    class Produtos {
        nome : String,
        valor : int
    }
    
    class FormaPagamento {
        <<abstract>>
        taxaFixa : int
        tempoFaturamento : int
        taxaPercentual : double
        + calcularCustoPagamento() double
        
    }
    
    class Venda {
        id int,
        itens ArrayList~itensDeVenda~
        addItem() boolean
        removeItem() boolean
    }
    
    class ItensDeVenda {
        id int,
        produto Produto,
        valor int,
        desconto int
    }
    
    class Pessoa {
        <<abstract>>
        id int,
        nome String
    }
    
    class PessoaFisica {
        cpf string
    }
    
    class PessoaJuridica {
        cnpj string
    }
        
    Venda "1" *--> "1" ESituacao
    Venda "1..*" *--> "1" ItensDeVenda
    Produtos "1" <--o "1" ItensDeVenda
    Pessoa <|-- PessoaFisica
    Pessoa <|-- PessoaJuridica
    Pessoa "1" --> "0..*" Venda
    Venda "1" --> "1" FormaPagamento
    
    FormaPagamento <|-- CartaoDebito
    FormaPagamento <|-- CartaoCredito
    FormaPagamento <|-- Pix
    FormaPagamento <|-- Bitcoin
    FormaPagamento <|-- Boleto
    
    
```

## Sistema de Persistência de Dados

```mermaid
classDiagram
    
    class Agenda {
        persistencia : Persistencia
    }
    
    class Persistencia {
        <<abstract>>
        create () boolean
        retrieve () boolean
        update () boolean
        delete () boolean
    }
    
    class Memoria {
        - base : ArrayList~Contatos~
    }
    
    class Arquivos {
        nomeDoArquivo : string
    }
    
    class BancoDeDados {
        - hostname : string
    }
    
    Agenda *--> Persistencia
    Persistencia <|-- Memoria
    Persistencia <|-- Arquivos
    Persistencia <|-- BancoDeDados
    
    
```