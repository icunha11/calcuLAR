package modelo;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/**
 * Lista oficial de materiais que o profissional monta depois da visita
 * técnica e envia ao cliente pelo WhatsApp (RF07).
 * <p>
 * O envio é feito por um link {@code wa.me}: ao abrir o link, o WhatsApp
 * mostra a conversa com o cliente já com a lista escrita, sem precisar
 * de nenhuma API.
 */
public class ListaMateriais {

	private List<ItemMaterial> itens = new ArrayList<>();

	/**
	 * Adiciona um material à lista.
	 *
	 * @param nome       nome do material
	 * @param quantidade quantidade com a unidade, por exemplo "5 sacos"
	 * @throws IllegalArgumentException se o nome for nulo ou estiver em branco
	 */
	public void adicionarItem(String nome, String quantidade) {
		itens.add(new ItemMaterial(nome, quantidade));
	}

	/**
	 * Monta o texto da lista, com um item por linha.
	 *
	 * @return texto que começa com "Lista de materiais:" seguido dos itens
	 */
	public String gerarTexto() {
		String texto = "Lista de materiais:\n";
		for (ItemMaterial item : itens) {
			texto = texto + item + "\n";
		}
		return texto;
	}

	/**
	 * Gera o link do WhatsApp que abre a conversa com o cliente já com a lista escrita.
	 * <p>
	 * O telefone do cliente pode estar com parênteses, espaços ou traços: só os
	 * dígitos são usados, com o código do Brasil (55) na frente.
	 *
	 * @param cliente cliente que vai receber a lista
	 * @return link no formato {@code https://wa.me/55<telefone>?text=<lista codificada>}
	 * @throws IllegalStateException se a lista estiver vazia
	 */
	public String gerarLinkWhatsApp(Cliente cliente) {
		if (itens.isEmpty()) {
			throw new IllegalStateException("A lista de materiais está vazia");
		}
		String telefone = cliente.getTelefone().replaceAll("[^0-9]", "");
		String textoCodificado = URLEncoder.encode(gerarTexto(), StandardCharsets.UTF_8).replace("+", "%20");
		return "https://wa.me/55" + telefone + "?text=" + textoCodificado;
	}
}
