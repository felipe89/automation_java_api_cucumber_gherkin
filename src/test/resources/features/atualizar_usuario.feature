# language: pt

  Funcionalidade: Atualizar usuário
    Como um cliente da API de usuários
    Quero atualizar os dados de um usuário existente
    Para manter suas informações atualizadas

  Cenario: Atualizar usuário existeste com sucesso
    Dado que possuo dados validos para atualização do usuário
    Quando eu envio uma requisição para atualizar o usuário com o id 1
    Entao o usuário deve ser atualizado com sucesso
