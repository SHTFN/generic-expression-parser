# Expression release

## Structure

- `src/base` - shared course test utilities.
- `src/expression/common` - shared expression test utilities.
- `src/expression` - expression solution and tests.

## Compile

```bash
javac -encoding UTF-8 -d out $(find src -name "*.java")
```

## Run generic tests

```bash
java -ea -cp out expression.generic.GenericTest easy 3233
```

## Clean

```bash
rm -rf out
```
