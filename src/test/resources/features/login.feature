# language: en

    @login
    Feature: Login Page
    Eu como usuário do automation pratice
    quero realizar o login na aplicação
    para poder realizar um pedido

    Scenario: Validate empty email
        Given that I am on the automation practice website
        And I access the login page
        When I click in Login button
        Then I see message invalid email

    Scenario: Validate incorrect email
        Given that I am on the automation practice website
        And I access the login page
        And I fill incorrect email
        When I click in Login button
        Then I see message invalid email

    Scenario: Validate empty password
        Given that I am on the automation practice website
        And I access the login page
        And I fill email
        When I click in Login button
        Then I see message invalid password

    Scenario: Validate inccorect password
        Given that I am on the automation practice website
        And I access the login page
        And I fill email
        And I fill incorrect password
        When I click in Login button
        Then I see message invalid password

    Scenario: Login with success
        Given that I am on the automation practice website
        And I access the login page
        And I fill email
        And I fill password
        When I click in Login button
        Then I see success login message