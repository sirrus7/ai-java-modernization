# ANTLR Code Translation Framework

We can utilize ANTLR to parse java 8 source code, convert to an intermediary representation, and ultimately translate the IR into a target language.

## Process Flow
1. CST generation via ANTLR
2. CST to AST transformation
3. Pattern-based translation
4. Testing/validation 
5. LLM style enforcement

### 1. CST Generation
1. We generate a parser using an ANTLR java 8 grammar from ANTLR's grammars-v4 repository.
2. We parse the source code of a target repository, walking from the root to leaf of the directory.
3. For each file, ANTLR generates a CST and we combine these to form the CST for the entire java repository

### 2. CST to AST Transformation
1. We implement a visitation algorithm to visit each of the nodes in the CST and convert them to abstract nodes for an AST - we remove language specific context but retain constructs and concepts shared between both
2. We store the AST

### 3. Pattern based translation
1. We create a mapping from AST node to target language CST node
2. This is where most of the effort lies. 
3. We walk the AST, and generate a CST from it.
4. We render source code from the target language CST.

### 4. We run tests
1. We will need to generate tests to cover, at least, the entrypoints to public methods
2. We will run these tests (including compilation) post translation to ensure concreteness, validity, and functionality is in parity to pre-migration code. 

### 5. We run generated source code through LLM
1. We prompt the text generation with a code style guide.
2. We run the tests again to ensure concreteness, validity, and functionality.


## Java 8 Grammar Example
```antlr
// Based on grammar-v4/Java8.g4
grammar Java8;

compilationUnit
    : packageDeclaration? importDeclaration* typeDeclaration* EOF
    ;

packageDeclaration
    : packageModifier* 'package' Identifier ('.' Identifier)* ';'
    ;

importDeclaration 
    : 'import' 'static'? Identifier ('.' Identifier)* ('.' '*')? ';'
    ;

typeDeclaration
    : classDeclaration
    | interfaceDeclaration 
    | ';'
    ;
```

## Components

### AST Processing Example
```java
public class TranslationVisitor extends Java8BaseVisitor<String> {
    @Override 
    public String visitCompilationUnit(Java8Parser.CompilationUnitContext ctx) {
        ASTNode root = convertToAST(ctx);
        return translateAST(root); 
    }
}
```

### LLM Style Modification Example Pipeline
1. Compile generated code
2. Run test suite
3. LLM Review with style guide
4. Run test suite again
```python
def style_check(code: str, style_guide: str) -> str:
    prompt = f"Style Guide:\n{style_guide}\n\nCode:\n{code}"
    return llm.generate(prompt)
```

### Translation Example
Input (Java 8)
```java
public class DataProcessor {
    private final List<CompletableFuture<Integer>> tasks = new ArrayList<>();
    private final ExecutorService executor = Executors.newFixedThreadPool(4);

    public Optional<Integer> processData(List<String> inputs) {
        try {
            for (String input : inputs) {
                tasks.add(CompletableFuture.supplyAsync(() -> {
                    try {
                        return Integer.parseInt(input.trim());
                    } catch (NumberFormatException e) {
                        return 0;
                    }
                }, executor));
            }

            List<Integer> results = tasks.stream()
                .map(CompletableFuture::join)
                .collect(Collectors.toList());

            return results.stream()
                .reduce((a, b) -> a + b);
                
        } finally {
            executor.shutdown();
        }
    }
}
```

Output (Java 22 Post-LLM):
```java
public final class DataProcessor {
    public Optional<Integer> processData(List<String> inputs) {
        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
            var results = inputs.stream()
                .map(input -> {
                    return CompletableFuture.supplyAsync(
                        () -> STR."\{input.strip()}"
                            .transform(Integer::parseInt)
                            .catch(NumberFormatException.class, e -> 0),
                        executor
                    );
                })
                .toList();

            return results.parallelStream()
                .map(CompletableFuture::join)
                .reduce(Integer::sum);
        }
    }
}
```