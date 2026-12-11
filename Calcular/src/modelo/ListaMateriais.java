package modelo;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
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

                public String gerarLinkWhatsApp(Cliente cliente) {
                        if (itens.isEmpty()) {
                                  throw new IllegalStateException("A lista de materiais está vazia");
                        
                        }
                        String telefone = cliente.getTelefone().replaceAll("[^0-9]", "");
                        String textoCodificado = URLEncoder.encode(gerarTexto(), StandardCharsets.UTF_8).replace("+", "%20");
                        return "https://wa.me/55" + telefone + "?text=" + textoCodificado;
                    }
                }                
