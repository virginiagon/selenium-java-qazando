# language: pt

    @newsletter
    Funcionalidade: Acessar página Automation Pratice
        Eu como usuário do e-commerce da automation pratice
        quero me cadastrar na newsletter
        para ficar por dentro das novidades e promoções

    Cenario: Cadastrar e-mail Newsletter
      Dado que estou no site da automation pratice
      Quando eu preencho o e-mail no campo newsletter
      E clico no botão send mail
      Então deve aparecer a mensagem de sucesso