# language: pt

  Funcionalidade: Busca cadastro de usuário por ID

    Cenario: : Buscar usuário por ID com sucesso
      Dado que possuo um usuário com o ID "1"
      Quando eu solicitar a busca deste usuário
      Entao o usuário deve ser retornado com sucesso
      E o nome do usuário deve ser "Emily"

