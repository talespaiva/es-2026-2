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

![Janaina e João q1](images/q1_sequencial.png)


# Questão 02

(Enade 2011 — Tecnologia em Análise e Desenvolvimento de Sistemas) O diagrama de atividades é um dos diagramas disponíveis na UML (Linguagem de Modelagem Unificada) para a modelagem de aspectos dinâmicos de sistemas.

![Diagrama de atividades](images/diag_atv_enade_2011.png)

Com relação ao diagrama de atividades apresentado, avalie as afirmações a seguir.

(F) I. A atividade 05 será executada se a atividade 03 ou a atividade 04 for concluída.

(F) II. A ramificação sequencial existente após a atividade 02 significa que, caso o fluxo seja [não], é necessário que sejam executadas novamente as atividades 01 e 02.

(V) III. As atividades 03 e 04 vão ter início ao mesmo tempo, entretanto, não significa que terminarão ao mesmo tempo.

(V) IV. Caso o fluxo da ramificação sequencial existente após a atividade 02 tenha o fluxo [sim], a atividade 02 não será mais executada.

**Indique quais afirmações são verdadeiras e quais são falsas, com justificativa.**
JUSTIFICATIVAS
ITEM 1: A atividade 05 não será executada enquanto as atividades 03 e 04 não forem concluidas, ou seja, enquanto o join não for realizado. 
ITEM 2: Não, a ramificação faz uma recursão para própria função
ITEM 3: Sim, pois as atividades em paralelo podem finalizar em tempos diferentes, porém o join só ocorrerá quando ambas finalizarem.
ITEM 4: Sim, não existe nenhuma recursão de atividade 3,4 ou 5 para atividade 2

# Questão 03

(TCE/TO 2022 — FGV — Analista Técnico / Tecnologia da Informação) O Diagrama de Atividades da UML 2.5.1 é utilizado para modelar a estrutura comportamental de um sistema. Considere o seguinte Diagrama de Atividades do Sistema ABC.

![Diagrama de atividades](images/tceto2022_atividades.png)

a) Qual(is) elemento(s) representa(am) Atividades(s)?
A,B,C,E,F,G,I,J

b) Qual(is) Atividade(s) é(são) executada(s) condicionalmente?
J
c) Quais Atividades são executadas paralelamente e precisam ser sincronizadas?
B,E,C,F,G
