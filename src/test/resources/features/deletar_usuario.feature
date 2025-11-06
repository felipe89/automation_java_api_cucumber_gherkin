# language: pt

  Funcionalidade: Deletar usuário
    Como um cliente da API de usuários
    Quero excluir um usuário do sistema
    Para manter a base limpa

  Cenario: Deletar usuário existente com sucesso
    Dado que existe um usuario de id 1
    Quando eu envio uma requisição para deletar este usuário
    Então o usuário deve ser deletado com sucesso
