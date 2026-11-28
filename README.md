# 🎓 Sistema de Gerenciamento Escolar em Java (POO)

Projeto desenvolvido para a disciplina de **Programação Orientada a Objetos em Java** (1º semestre de Engenharia de Software — Centro Universitário Fundação Santo André), sob orientação do Prof. Fábio Ribeiro.

---

## 📋 Sobre o Projeto

O sistema simula o controle acadêmico básico de uma instituição de ensino, gerenciando **pessoas** (alunos, professores e funcionários administrativos), **disciplinas**, **turmas** e **matrículas**, com foco na aplicação prática dos pilares da Programação Orientada a Objetos.

### Conceitos de POO Aplicados
* **Abstração (`abstract`):** A superclasse `Pessoa` define o contrato base (`exibirPerfil()`) e impede instanciação direta.
* **Herança (`extends`):** `Aluno`, `Professor` e `FuncionarioAdministrativo` herdam atributos e comportamentos comuns de `Pessoa`.
* **Polimorfismo e Sobrescrita (`@Override`):** Percorrimento de coleções `List<Pessoa>` invocando `exibirPerfil()`, executando em tempo de execução o comportamento específico de cada subclasse.
* **Uso de `this` e `super`:** Invocação de construtores da superclasse (`super(...)`), reaproveitamento de métodos sobrescritos (`super.apresentar()`) e encadeamento de construtores (`this(...)`) na classe `Matricula`.
* **Encapsulamento e Proteção de Coleções:** Atributos privados com validações nos setters e retorno de listas imutáveis via `Collections.unmodifiableList()` para impedir alterações externas sem validação.
* **Sobrecarga de Construtores e Métodos:** Variações de assinatura em `Matricula` e `Aluno.adicionarNota(...)`.
* **Tratamento de Exceções:** Validação de regras de negócio com `IllegalArgumentException` (notas fora do intervalo `0.0` a `10.0`) e `IllegalStateException` (bloqueio de matrícula quando a turma atinge o limite de vagas).

---

## 📐 Diagrama de Classes UML

![Diagrama de Classes UML](docs/uml.png)

---

## 🗂️ Estrutura do Projeto  


```text
src/
├── model/
│   ├── Pessoa.java                     # Superclasse abstrata
│   ├── Aluno.java                      # Subclasse de Pessoa (matrícula, notas, média)
│   ├── Professor.java                  # Subclasse de Pessoa (titulação, salário base)
│   ├── FuncionarioAdministrativo.java  # Subclasse de Pessoa (cargo)
│   ├── Disciplina.java                 # Entidade de disciplina e carga horária
│   ├── Turma.java                      # Associação entre Disciplina, Professor e controle de vagas
│   └── Matricula.java                  # Relacionamento Aluno-Turma, notas e situação acadêmica
├── Main.java                           # Roteiro automatizado cobrindo todos os cenários de teste
└── MenuInterativo.java                 # Interface de console interativa via Scanner

## 🚀 Como Executar

### Pré-requisitos
* **JDK 17** ou superior instalado.

### Compilando e rodando pelo terminal
```bash
# 1. Clonar o repositório
git clone [https://github.com/SEU-USUARIO/sistema-gerenciamento-escolar-java.git](https://github.com/SEU-USUARIO/sistema-gerenciamento-escolar-java.git)

# 2. Acessar a pasta do projeto
cd sistema-gerenciamento-escolar-java

# 3. Compilar os arquivos Java para a pasta bin/
javac -d bin src/model/*.java src/*.java

# 4. Executar o roteiro de testes automatizados
java -cp bin Main

# Ou executar o menu interativo no console
java -cp bin MenuInterativo
```

---

## 🖥️ Demonstração de Execução

### Roteiro de Testes no Console (`Main.java`)
![Saída do Roteiro de Testes](docs/console.jpg)

---
## 📄 Documentação 
**[Acessar Relatório Técnico (PDF)](docs/Relatorio%20Gerenciamento%20Escolar%20em%20Java%20-%20Leonardo%20Schaffer%20Mota%20RA_%20766148.pdf)** | 📐 **[Ver Diagrama UML](docs/Diagrama%20de%20Classes%20UML%20%E2%80%94%20Sistema%20de%20Gerenciamento%20Escolar.drawio.pdf)**

## 👥 Integrantes

* **Leonardo Schaffer Mota** 