package modelo;

public class ItemMaterial {
     
         private String nome;
         private String quantidade;

         public ItemMaterial(String nome, String quantidade) {
                  if (nome == null || nome.isBlank()) {
                            throw new IllegalArgumentException("O nome do material é obrigatório.");
                   
                  }
                  this.nome = nome;
                  this.quantidade = quantidade;

                }

                public String getNome() {
                          return nome;

                }

                public String getQuantidade() {
                          return quantidade;
                }

                @Override

                public String toString() {
                          return "- " + nome + ": " + quantidade;
                }
            }