package modelo;

import java.util.ArrayList;
import java.util.List;

public class ListaMateriais {
         
         private List<ItemMaterial> itens = new ArrayList<>();

         public void adicionarItem(String nome, String quantidade) {
                  itens.add(new ItemMaterial (nome, quantidade));
         }
         
         public String gerarTexto() {
                  String texto = "Lista de materiais:\n";
                  for (ItemMaterial item : itens) {
                           texto = texto + item + "\n";
                  }
                  return texto;

                }
            }
