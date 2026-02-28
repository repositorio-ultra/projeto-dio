# RELATÃ“RIO DE IMPLEMENTAÇÃO DE SERVIÇOS AWS

Data: 2025-11-15
Empresa: Abstergo Industries
Responsável: Ricardo V. da Silva <ricvsweb@gmail.com>

## Introdução
Este relatório apresenta o processo de implementação de ferramentas na empresa Milestone Pharmacies, realizado por Ricardo V. da silva. O objetivo do projeto foi elencar 3 serviços AWS, com a finalidade de realizar diminuição de custos imediatos.

## Descrição do Projeto
O projeto de implementação de ferramentas foi dividido em 3 etapas, cada uma com seus objetivos específicos. A seguir, serão descritas as etapas do projeto:

Etapa 1:
- AWS ECR - serviço que receber a imagem docker da aplicação para disponibilizar para o ECS.
- AWS ECS - serviço que vai hospedar as imagens Docker da Aplicação e escalar de acordo com a Demanda.
- Objetivo: disponibilizar um ambiente em nuvem escalável automaticamente.
- Para atender a demanda, sem desperdiçar recursos de computação em horários ociosos.

Etapa 2:
- RDS - banco de dados MySQL
- Banco de dados de alta performance e baixo custo em rede privada AWS.
- O acesso ao banco em rede privada diminui a latência e aumenta a segurança da aplicação.

Etapa 3:
- SQS - serviço de filas para mensageria
- A aplicação tem um sistema de filas implementado para assincronizar a integração com serviços de email, gateways de pagamento etc.



## Conclusão
A implementaÃ§Ã£o de ferramentas na empresa Milestone Pharmacies tem como esperado otimizar o custo com infraestrutura porque vai disponibilizar a capacidade adequada de acordo com
a demanda e possibilitar que o custo fixo atual com servidores on-premises seja eliminado. A adoção do banco de dados em rede privada, conectado aos servidores de aplicação, diminuirá
a latência e vai aumentar a segurança dos dados. O Serviço de filas vai permitir que os servidores que ficam ativamente ligas para as integrações com terceiro sejam redefinidos para consumir
somente as requisições das filas.

## Anexos

[Elastic Container Services AWS] (https://aws.amazon.com/pt/pm/ecs/?trk=76b136fe-a3cb-4886-b87b-fbaad24e562e&sc_channel=ps&ef_id=Cj0KCQiAwYrNBhDcARIsAGo3u33J--jySLmq0F6iE-y5nFj9BYZnvs_cd66L5lpp0yXLD5eUwc-a1H0aAuxoEALw_wcB:G:s&s_kwcid=AL!4422!3!795924752144!p!!g!!amazon%20container%20service!23528573705!192827514876&gad_campaignid=23528573705&gbraid=0AAAAADjHtp8Y3KIPZ4R5Dmm4tYHlFXs7R&gclid=Cj0KCQiAwYrNBhDcARIsAGo3u33J--jySLmq0F6iE-y5nFj9BYZnvs_cd66L5lpp0yXLD5eUwc-a1H0aAuxoEALw_wcB)
[Cloud Computing Concepts and Architecture](https://ptgmedia.pearsoncmg.com/images/9780133387520/samplepages/9780133387520.pdf)

Assinatura do Responsável pelo Projeto:

Ricardo V. da Silva