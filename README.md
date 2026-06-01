# Desafio DIO - Modelagem e Diagramação de um Componente iPhone

## Descrição

Projeto desenvolvido para o desafio da DIO 
Modelando o iPhone com UML: Funções de Músicas, Chamadas e Internet

## Diagrama UML

```mermaid
classDiagram

class ReprodutorMusical {
    +tocar()
    +pausar()
    +selecionarMusica(String musica)
}

class AparelhoTelefonico {
    +ligar(String numero)
    +atender()
    +iniciarCorreioVoz()
}

class NavegadorInternet {
    +exibirPagina(String url)
    +adicionarNovaAba()
    +atualizarPagina()
}

class IPhone

IPhone ..|> ReprodutorMusical
IPhone ..|> AparelhoTelefonico
IPhone ..|> NavegadorInternet
```