# Especificações JML de bibliotecas

Arquivos `.jml` para classes de bibliotecas que o OpenJML não especifica, como `java.util.UUID`, `java.time.*` e `org.mindrot.jbcrypt.BCrypt`. Sem eles, o OpenJML usa um contrato padrão que permite ao método alterar qualquer estado, lançar `RuntimeException` e retornar `null`. Com esse contrato, não dá para provar nada em quem chama esses métodos.

Cada arquivo segue o caminho do pacote (por exemplo, `java/util/UUID.jml`) e declara só os métodos usados no projeto. O script de verificação passa esta pasta ao OpenJML com `--specs-path`.
