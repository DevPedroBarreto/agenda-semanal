# 📅 Agenda Semanal · Web

> Interface web da **Agenda Semanal**: veja a sua semana em colunas, cadastre e apague compromissos e acompanhe quantas horas você dedica a cada área da vida: profissional, espiritual, atividade física e estudos.

![Status](https://img.shields.io/badge/status-online-brightgreen)
![Angular](https://img.shields.io/badge/Angular-22-DD0031?logo=angular&logoColor=white)
![TypeScript](https://img.shields.io/badge/TypeScript-3178C6?logo=typescript&logoColor=white)
![Vercel](https://img.shields.io/badge/deploy-Vercel-000000?logo=vercel&logoColor=white)

## 🌐 Acesse online

| | Link |
|---|---|
| 🖥️ **Aplicação** | https://agenda-semanal-web.vercel.app |
| ⚙️ **API (back-end em Java + Spring Boot)** | https://github.com/DevPedroBarreto/agenda-semanal |
| 📖 **Documentação da API (Swagger)** | https://agenda-semanal-szpw.onrender.com/swagger-ui.html |

> ⏳ A API está no plano gratuito do Render, que "dorme" após 15 minutos sem uso. Se a agenda mostrar um erro ao abrir, aguarde cerca de 1 minuto e recarregue a página.

---

## 💡 Sobre o projeto

Este é o front-end de um projeto **full stack** construído do zero: a API REST em Java com Spring Boot e PostgreSQL fica no repositório [agenda-semanal](https://github.com/DevPedroBarreto/agenda-semanal), e esta aplicação Angular consome essa API.

```
Vercel (este projeto, Angular)  ──HTTPS──►  Render (API Spring Boot)  ──►  Neon (PostgreSQL)
```

## ✨ Funcionalidades

- [x] Grade da semana em 7 colunas, de segunda a domingo, com os compromissos ordenados por horário
- [x] Cadastro de compromissos por formulário
- [x] Exclusão de compromissos com confirmação
- [x] **Mensagens de erro da API exibidas na tela**, como conflitos de horário e campos obrigatórios
- [x] **Resumo de horas por categoria**, com o total da semana, atualizado automaticamente
- [x] Cores por categoria nos cards e no resumo
- [x] Dias e categorias exibidos em português ("Terça", "Atividade Física"), enviados à API no formato dos enums (`TERCA`, `ATIVIDADE_FISICA`)
- [x] Avisos de carregamento e de API indisponível
- [ ] Edição de compromissos pela interface *(a API já oferece o `PUT`)*

## 🛠️ Tecnologias

| Recurso | Uso no projeto |
|---|---|
| **Angular 22** | componentes standalone e o novo controle de fluxo (`@if`, `@for`, `@empty`) |
| **Signals** | estado da tela com `signal()` e valores derivados com `computed()` (o total de horas) |
| **HttpClient + RxJS** | comunicação com a API REST (`GET`, `POST`, `DELETE`) via `Observable` |
| **FormsModule** | formulário com `[(ngModel)]` (two-way binding) |
| **TypeScript** | tipos e interfaces espelhando os DTOs da API (`Compromisso`, `CompromissoRequest`, `ErroResponse`) |
| **Environments** | a URL da API muda entre desenvolvimento e produção sem alterar o código |
| **Vercel** | deploy automático a cada `push` na branch `main` |

## 🏗️ Estrutura

```
src/
├── environments/
│   ├── environment.ts               → URL da API em produção
│   └── environment.development.ts   → URL da API local (usada pelo ng serve)
└── app/
    ├── models/
    │   ├── compromisso.ts           → tipos Dia e Categoria, interfaces da API
    │   └── rotulos.ts               → nomes em português dos dias e categorias
    ├── services/
    │   └── compromisso-service.ts   → chamadas HTTP: listar, criar, deletar, resumo
    └── components/
        └── grade-semana/            → a tela: formulário, resumo e grade da semana
```

O componente nunca fala com a API diretamente: ele pede os dados ao **service**, que concentra as chamadas HTTP. Quando a API recusa um cadastro, o corpo do erro (o `ErroResponse` do back-end) é lido e as mensagens aparecem acima da grade.

## 🚀 Como executar localmente

### Pré-requisitos

- [Node.js](https://nodejs.org/) (versão LTS)
- [Angular CLI](https://angular.dev/tools/cli): `npm install -g @angular/cli`
- A [API da Agenda Semanal](https://github.com/DevPedroBarreto/agenda-semanal) rodando em `http://localhost:8080` (veja as instruções no README dela)

### Passos

```bash
git clone https://github.com/DevPedroBarreto/agenda-semanal-web.git
cd agenda-semanal-web
npm install
ng serve
```

Abra `http://localhost:4200`. Em desenvolvimento, a aplicação usa a API local definida em `src/environments/environment.development.ts`.

### Build de produção

```bash
ng build
```

Os arquivos são gerados em `dist/agenda-semanal-web/browser`, usando a URL da API de `src/environments/environment.ts`.

## 🗺️ Roadmap

- [x] Grade da semana com dados da API
- [x] Cadastro e exclusão pela tela, com os erros da API
- [x] Cores por categoria e resumo de horas
- [x] Deploy na Vercel conectado à API no Render
- [ ] Edição de compromissos pela interface
- [ ] Layout responsivo para celular

## 👨‍💻 Autor

**Pedro Barreto**

[![GitHub](https://img.shields.io/badge/GitHub-DevPedroBarreto-181717?logo=github)](https://github.com/DevPedroBarreto)