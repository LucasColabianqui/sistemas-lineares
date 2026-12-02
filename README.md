# 🧮 Sistemas Lineares – Métodos Numéricos em Java

Aplicação em Java com interface gráfica (Swing) que resolve sistemas de equações lineares de qualquer tamanho por três métodos: **Gauss-Jacobi**, **Gauss-Seidel** e **Regra de Cramer**. Desenvolvida na disciplina de Cálculo Numérico do Instituto Federal Fluminense (IFF).

## 📸 Telas

O mesmo sistema 3×3 resolvido pelos três métodos:

```
 4x₁ −  x₂ +  x₃ =  7
  x₁ + 5x₂ − 2x₃ = −7
 2x₁ +  x₂ + 6x₃ =  9
```

| Gauss-Jacobi | Gauss-Seidel |
|---|---|
| ![Gauss-Jacobi](docs/gauss-jacobi.png) | ![Gauss-Seidel](docs/gauss-seidel.png) |

![Regra de Cramer](docs/cramer.png)

| Método | x₁ | x₂ | x₃ |
|---|---|---|---|
| Cramer (exato) | 1,147287 | −1,108527 | 1,302326 |
| Gauss-Jacobi | 1,147261 | −1,108494 | 1,302331 |
| Gauss-Seidel | 1,147293 | −1,108530 | 1,302324 |

Os métodos iterativos chegam à solução exata dentro da tolerância informada (0,0001). Neste exemplo, o Gauss-Seidel converge em 8 iterações.

## ✨ Funcionalidades

- Escolha do número de variáveis e geração automática dos campos da matriz A e do vetor B
- **Gauss-Jacobi** e **Gauss-Seidel** com chute inicial, número máximo de iterações e tolerância configuráveis; no Gauss-Seidel, o erro absoluto e o relativo de cada iteração aparecem no console
- **Regra de Cramer** com cálculo de determinantes, avisando quando o sistema não tem solução única (determinante zero)
- Versão de terminal (`calculos.Main`) com os mesmos três métodos

## 🏗️ Estrutura

```
src/
├── calculos/
│   ├── GaussJacob.java    # método de Gauss-Jacobi
│   ├── GaussSeidel.java   # método de Gauss-Seidel
│   ├── Cramer.java        # regra de Cramer e determinantes
│   └── Main.java          # versão de terminal
└── gui/
    └── SistemaLinearApp.java   # interface gráfica em Swing
```

## ▶️ Como rodar

Requer o JDK 17 ou mais recente.

```bash
cd src
javac -d ../out calculos/*.java gui/*.java
java -cp ../out gui.SistemaLinearApp     # interface gráfica
java -cp ../out calculos.Main            # versão de terminal
```

## 🛠️ Tecnologias

Java · Swing · Métodos numéricos
