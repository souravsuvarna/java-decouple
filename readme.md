# Java Decouple
[![Maven Central](https://img.shields.io/maven-central/v/io.github.souravsuvarna/javadecouple.svg?label=Maven%20Central)](https://central.sonatype.com/artifact/io.github.souravsuvarna/javadecouple)

A lightweight and dependency-free Java configuration library inspired by **python-decouple**.  
It helps you cleanly separate configuration from code using **`.env` files** and **environment variables**.

---

##  Features

-  Read environment variables easily
-  Supports `.env` file loading
-  Allows default values
-  Supports type casting (`String`, `int`, `boolean`, `double`, etc.)
-  Fallback order: `.env` → System Env → Default
-  Zero dependencies
-  Thread-safe and lightweight

---

##  Installation
JavaDecouple is available on [Maven Central](https://central.sonatype.com/artifact/io.github.souravsuvarna/javadecouple).

Add the dependency to your project:

### 🧩 Maven
```xml
<dependency>
    <groupId>io.github.souravsuvarna</groupId>
    <artifactId>javadecouple</artifactId>
    <version>1.0.0</version>
</dependency>
```

### 🧩 Gradle
```groovy
implementation("io.github.souravsuvarna:javadecouple:1.0.0")
```

## Usage
1. Create a `.env` file in your project root:
```
DB_HOST=localhost
DB_PORT=5432
DEBUG=true
API_KEY=your_secret_key
```
2. Use in your code:
```
import io.github.souravsuvarna.javadecouple.Decouple;

public class App {
    public static void main(String[] args) {
        // String with default
        String host = Decouple.config("DB_HOST", "localhost");
        
        // Integer with default  
        int port = Decouple.config("DB_PORT", 3306);
        
        // Boolean with default
        boolean debug = Decouple.config("DEBUG", false);
        
        // Without default (returns null if not found)
        String apiKey = Decouple.config("API_KEY");
        
        // Other types
        double version = Decouple.config("APP_VERSION", 1.0);
        long timeout = Decouple.config("TIMEOUT_MS", 5000L);
    }
}
```

##  API Reference

###  `Decouple.config(String key)`
Returns the configuration value or `null` if not found.

---

###  `Decouple.config(String key, String defaultValue)`
Returns the configuration value or `defaultValue` if not found.

---

###  `Decouple.config(String key, T defaultValue)`
Returns the configuration value **cast to the type of** `defaultValue`.

**Supported types:**
- `String`
- `Integer`
- `Boolean`
- `Double`
- `Float`
- `Long`



##  Boolean Support

The library recognizes the following values as **true**:
```
"true", "1", "yes", "on"
```

And the following values as **false**:
```
"false", "0", "no", "off"
```


##  Fallback Order

1. `.env` file in the current working directory
2. System environment variables
3. Default value (if provided)



##  License

**MIT License**
```
MIT License
Copyright (c) 2025 Sourav Suvarna
Permission is hereby granted, free of charge, to any person obtaining a copy
of this software and associated documentation files (the "Software"), to deal
in the Software without restriction, including without limitation the rights
to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
copies of the Software, and to permit persons to whom the Software is
furnished to do so, subject to the following conditions:
The above copyright notice and this permission notice shall be included in all
copies or substantial portions of the Software.
THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
SOFTWARE.
```