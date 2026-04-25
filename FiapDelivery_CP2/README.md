# FiapDelivery - Check Point 2

Projeto de refatoração do sistema legado FiapDelivery.

## Melhorias aplicadas

- Nomes de classes e atributos corrigidos.
- Encapsulamento com atributos `private`, getters e setters.
- Validações nos construtores e setters.
- Herança com a classe abstrata `Veiculo`.
- Associação flexível: `Rota` recebe qualquer `Veiculo`, não apenas `Caminhao`.
- Documentação com comentários JavaDoc.
- Código mais limpo, organizado e manutenível.

## Como executar

```bash
cd src
javac *.java
java Principal
```

## Saída esperada

```text
Levando pacote BR999 no veículo Caminhão de placa ABC1234
Levando pacote BR100 no veículo Moto de placa XYZ9876
```
