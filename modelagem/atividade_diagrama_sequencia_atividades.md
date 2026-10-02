
> Instruções: Crie um arquivo nesta pasta chamado `caseX_seq_atv.md` onde `X` é número do sistema que você trabalhou nas últimas aulas. Adicione as questões abaixo e as responda. Você pode incluir imagens dos diagramas na pasta `modelagem/images` e utilizar a seguinte sintaxe:

```markdown
![Descrição da imagem](images/nome_da_imagem.png)
```

# Questão 01

Mostre o diagrama de sequência relativo ao seguinte código. O diagrama deve começar com a seguinte chamada `a.m5()`.

```
A a = new A(); // variáveis globais
B b = new B();
C c = new C();

class C { 
   void m1() { ... } 
}

class B { 
   void m2() { ... c.m1(); ... this.m3(); ... }
   void m3() { ... c.m1(); ... }
   void m4() { ... }
}

class A { 
   void m5() { ... b.m2(); ... b.m3(); ... b.m4(); ...  }
}
```   

# Questão 02

(Enade 2011 — Tecnologia em Análise e Desenvolvimento de Sistemas) O diagrama de atividades é um dos diagramas disponíveis na UML (Linguagem de Modelagem Unificada) para a modelagem de aspectos dinâmicos de sistemas.

![Diagrama de atividades](images/diag_atv_enade_2011.png)

Com relação ao diagrama de atividades apresentado, avalie as afirmações a seguir.

I. A atividade 05 será executada se a atividade 03 ou a atividade 04 for concluída.

II. A ramificação sequencial existente após a atividade 02 significa que, caso o fluxo seja [não], é necessário que sejam executadas novamente as atividades 01 e 02.

III. As atividades 03 e 04 vão ter início ao mesmo tempo, entretanto, não significa que terminarão ao mesmo tempo.

IV. Caso o fluxo da ramificação sequencial existente após a atividade 02 tenha o fluxo [sim], a atividade 02 não será mais executada.

**Indique quais afirmações são verdadeiras e quais são falsas, com justificativa.**

# Questão 03

(TCE/TO 2022 — FGV — Analista Técnico / Tecnologia da Informação) O Diagrama de Atividades da UML 2.5.1 é utilizado para modelar a estrutura comportamental de um sistema. Considere o seguinte Diagrama de Atividades do Sistema ABC.

![Diagrama de atividades](images/tceto2022_atividades.png)

a) Qual(is) elemento(s) representa(am) Atividades(s)?

b) Qual(is) Atividade(s) é(são) executada(s) condicionalmente?

c) Quais Atividades são executadas paralelamente e precisam ser sincronizadas?
