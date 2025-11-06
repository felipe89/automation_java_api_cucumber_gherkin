# language: pt

  Funcionalidade: API de usuário
    Como automatizador
    Quero validar o acesso a API de usuário
    Para garantir que o serviço está funcional

    Cenario: Criar um novo usuário
      Dado que eu tenha um payload de usuário valido
      Quando eu envio uma requisição para criar um usuário
      Então o usuário deve ser criado com sucesso



