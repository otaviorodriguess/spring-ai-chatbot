<h1 align="center">🤖 Spring AI Chatbot</h1>

<p align="center">
  Chatbot moderno construído com <b>Spring Boot 3</b> + <b>Spring AI</b><br>
  Integração com OpenAI e interface web interativa.
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-17-red?style=for-the-badge&logo=java">
  <img src="https://img.shields.io/badge/Spring_Boot-3.2.4-brightgreen?style=for-the-badge&logo=springboot">
  <img src="https://img.shields.io/badge/Spring_AI-LLM-blue?style=for-the-badge">
  <img src="https://img.shields.io/badge/Maven-Build-orange?style=for-the-badge&logo=apachemaven">
</p>

---

## ✨ Sobre o Projeto

Este projeto demonstra como integrar **LLMs (Large Language Models)** em aplicações Java modernas utilizando o ecossistema Spring.

A aplicação permite que usuários conversem com um chatbot alimentado pela API da OpenAI, mantendo o contexto da conversa durante a sessão.

---

## 🧠 Arquitetura


Usuário → Controller → Service → ChatClient (Spring AI) → OpenAI API


✔ Separação clara de responsabilidades  
✔ Estrutura escalável  
✔ Fácil manutenção  
✔ Código limpo  

---

## 🚀 Tecnologias

- ☕ **Java 17**
- 🌱 **Spring Boot 3.2.4**
- 🤖 **Spring AI**
- 💬 **OpenAI API**
- 🎨 **Thymeleaf**
- 📦 **Maven**

---

## 📸 Interface

<p align="center">
  <img src="https://images.unsplash.com/photo-1677442136019-21780ecad995" width="600"/>
</p>

Interface moderna com:

- 💬 Balões de conversa
- 📱 Layout responsivo
- 🎨 Design clean
- 🔁 Atualização dinâmica

---

## ⚙️ Como Executar

### 1️⃣ Clone o repositório

```bash
git clone https://github.com/seu-usuario/spring-ai-chatbot.git
cd spring-ai-chatbot
2️⃣ Configure sua API Key

Arquivo:

src/main/resources/application.properties

Adicione:

spring.ai.openai.api-key=SUA_CHAVE_AQUI
3️⃣ Execute a aplicação
mvn spring-boot:run

Acesse:

http://localhost:8080
📂 Estrutura do Projeto
src
 ├── controller
 ├── service
 ├── config
 └── templates
Camada	Responsabilidade
Controller	Recebe requisições HTTP
Service	Comunicação com a OpenAI
Config	Configuração do ChatClient
Templates	Interface Web
🔮 Melhorias Futuras

🔐 Autenticação de usuários

💾 Persistência em banco de dados

☁ Deploy em nuvem (AWS, Railway, Render)

⚡ Streaming de respostas em tempo real

🧠 Memória persistente com Redis

👨‍💻 Autor

Desenvolvido por Seu Nome

Projeto voltado para estudo e prática de integração com IA utilizando Spring.

<p align="center"> ⭐ Se este projeto te ajudou, deixe uma estrela no repositório! </p> ```
