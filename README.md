# Estrutura-de-dados-em-Java
ArrayList e Hashmap

Atividade Prática — Estruturas de Dados em Java (ArrayList e HashMap) 
Nome: Turma: 
Disciplina: Programação / Estruturas de Dados Data: ____ / ____ / 2026 

Instruções iniciais: No terminal do Codespace, crie um arquivo chamado SistemaEscolar.java (ou dois arquivos separados, um para cada parte) e execute o programa utilizando os comandos  javac SistemaEscolar.java e java SistemaEscolar

Parte 1 — Fila de Atendimento com ArrayList 
Você vai desenvolver um sistema simples para controlar a fila de chamada de uma secretaria escolar. 

1.  
Criando e populando a lista: Crie um ArrayList<String> chamado fila e adicione 5 nomes de alunos na ordem de chegada. 

2.  
Consultando posições: Exiba na tela:  
◦  
A fila completa de atendimento. 
◦  
O primeiro aluno da fila. 
◦  
O último aluno da fila (utilizando cálculo dinâmico com o tamanho da lista). ◦  
A quantidade total de pessoas aguardando. 

3.  
Atualizando a fila: 
◦  
O primeiro aluno já foi atendido. Remova-o da lista. 
◦  
Um aluno da fila desistiu e foi embora. Remova-o informando o nome dele. 
◦ 
Exiba a fila atualizada e o novo total de alunos aguardando. 
Parte 2 — Catálogo de Cursos por Código com HashMap 
Agora você vai montar um sistema de busca rápida onde cada curso da escola possui um código numérico único. 

1.  
Criando o mapa: Crie um HashMap<Integer, String> chamado cursos . 2.  
Cadastrando dados: Adicione 5 cursos, associando um código inteiro (ex: 10 , 20 , 30 , 40 , 50 ) ao nome de cada curso. 

3.  
Consultas e validações: 
◦  
Exiba todos os cursos cadastrados no mapa. 
◦  
Busque e imprima o nome de 2 cursos específicos utilizando seus respectivos códigos. ◦  
Faça uma verificação para buscar o código 99 . Caso ele exista, mostre o nome do curso; caso contrário, exiba a mensagem "Código de curso inválido!" . 

4.  
Remoção: 
◦  
Um dos cursos foi encerrado. Remova-o do mapa informando o seu código. 
◦ 
Imprima o mapa atualizado na tela para confirmar a remoção. 
