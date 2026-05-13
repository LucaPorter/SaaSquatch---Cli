# SaaSquatch CLI

## Author

Luca Porter: Computer Science Student at UVIC

A basic Java CLI that prints the company name and uses picocli: https://picocli.info/

## Run

Download `picocli-4.7.6.jar` from Maven Central (https://repo1.maven.org/maven2/info/picocli/picocli/4.7.6/picocli-4.7.6.jar) and put it in the same folder as the provided java file. 
Then:

```
javac -cp picocli-4.7.6.jar SaaSquatchNamePrint.java
java -cp .:picocli-4.7.6.jar SaaSquatchNamePrint
```

On Windows, use ";" instead of ":" in the classpath:

```
java -cp .;picocli-4.7.6.jar SaaSquatchNamePrint
```

Output:

```
SaaSquatch (Victoria division of impact.com)
```


