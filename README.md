# 🧪 TDD - FizzBuzz

Proyecto desarrollado por **Alejandro Prieto** como ejercicio práctico de **Test-Driven Development (TDD)** en Java, usando JUnit 5 y Maven.

🔗 Repositorio: [github.com/AlejandroPrieto82/TDD-FIZZBUZZ](https://github.com/AlejandroPrieto82/TDD-FIZZBUZZ)

---

## ¿Qué es FizzBuzz?

FizzBuzz es un problema clásico de programación:

- Si el número es múltiplo de **3** → retorna `"Fizz"`
- Si el número es múltiplo de **5** → retorna `"Buzz"`
- Si el número es múltiplo de **3 y 5** → retorna `"FizzBuzz"`
- En cualquier otro caso → retorna el número como `String`

---

## ¿Qué es TDD?

TDD (Test-Driven Development) es una metodología de desarrollo que sigue el ciclo:

```
🔴 Red   → Escribir una prueba que falla
🟢 Green → Implementar el código mínimo para que pase
🔵 Blue  → Refactorizar el código
```

---

## Estructura del proyecto

```
TDD-FIZZBUZZ/
├── src/
│   ├── main/java/
│   │   └── FizzBuzz.java        # Lógica principal
│   └── test/java/
│       └── FizzBuzzTest.java    # Pruebas unitarias
├── Evidencias/                  # Capturas del proceso TDD
├── pom.xml                      # Configuración Maven + JUnit 5
└── README.md
```

---

## Implementación

```java
public class FizzBuzz {
    public static String fizzbuzz(int n) {
        String text = "";
        if (n % 3 == 0) text += "Fizz";
        if (n % 5 == 0) text += "Buzz";
        if (!text.isEmpty()) return text;
        return String.valueOf(n);
    }
}
```

---

## Pruebas implementadas (Patrón AAA)

Las pruebas siguen el patrón **Arrange / Act / Assert**:

| Test | Entrada | Esperado |
|------|---------|----------|
| Número normal | `1`, `2`, `7` | `"1"`, `"2"`, `"7"` |
| Múltiplo de 3 | `3`, `6`, `9` | `"Fizz"` |
| Múltiplo de 5 | `5`, `10`, `20` | `"Buzz"` |
| Múltiplo de 3 y 5 | `15`, `30`, `45` | `"FizzBuzz"` |
| Negativos múltiplo de 3 | `-3` | `"Fizz"` |
| Negativos múltiplo de 5 | `-5` | `"Buzz"` |
| Negativos múltiplo de 3 y 5 | `-15` | `"FizzBuzz"` |
| Negativo normal | `-1` | `"-1"` |

Total: **16 pruebas** ✅

---

## Cómo ejecutar

```bash
# Clonar el repositorio
git clone https://github.com/AlejandroPrieto82/TDD-FIZZBUZZ.git
cd TDD-FIZZBUZZ

# Correr las pruebas
mvn test
```

---

## Tecnologías

- Java 11
- JUnit Jupiter 5.10.0
- Apache Maven 3
- GitHub Codespaces