> **Modelagem histórica de 11/11/2026.** A execução atual de Maven, as regras de negócio e os testes aprovados estão documentados no README e em `docs/PLANO_TESTES.md`. Os estados antigos de testes neste arquivo não são resultados atuais.

# Histórico de documentos — Dio.Bootcamp.BancoPan.DesafioRestfulJPA

## Identificação do aluno · 02/01/2027

- O Jackson rejeita IDs decimais antes de chegar aos serviços de matrícula e avaliação física. A leitura de peso e altura mantém a precisão decimal.
- Requisitos e arquitetura 1.2.1 registram a regra RF10. O plano 1.3.1 inclui os casos API-11 e API-12 com MockMvc e H2.

## Runtime das ações do CI · 11/12/2026

- Checkout 7.0.1 e setup-java 6.3.0 executam em Node.js 24. O job continua instalando Temurin 11 e rodando a suíte Maven com H2.
- O cache Maven continua associado ao POM do módulo. As anotações do compilador Java permanecem habilitadas com `problem-matcher: true`.

## Datas de nascimento · 11/12/2026

- A leitura JSON e o filtro de alunos compartilham a validação estrita de calendário. O formato público permanece `dd/MM/yyyy`.
- O plano de testes 1.3.0 registra API-09 e API-10 com `MockMvc` e H2, incluindo datas impossíveis e um dia bissexto válido.

Versão **1.0.0** · 11/11/2026 · código `b365a931a65b00519d0297ddf1d2581ad07b4dbd`.

| Artefato | ID | Versão |
|---|---|---|
| [Especificação](../projeto/ESPECIFICACAO.md) | PROJ-Dio.Bootcamp.BancoPan.DesafioRestfulJPA | 1.0.0 |
| [UML](../uml/README.md) | UML-Dio.Bootcamp.BancoPan.DesafioRestfulJPA | 1.0.0 |
| [Testes](../testes/PLANO_DE_TESTES.md) | TST-Dio.Bootcamp.BancoPan.DesafioRestfulJPA | 1.0.0 |

MAJOR para mudança de entidade/contrato público, MINOR para novos cenários, PATCH para edição. Atualizar documentos e anexar o SHA ao resultado dos testes.

## Reconciliação de documentação — 14/11/2026

Especificação, matriz de casos e UML preservados da branch original de 11/11, sem alterar o código e os testes já integrados à `main`. Os documentos históricos não são evidência atual de testes; consultar o plano vigente e GitHub Actions.
