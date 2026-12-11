package modelo;

/**
 * Um item da lista de materiais que o profissional envia ao cliente,
 * como "Argamassa ACIII: 5 sacos".
 * <p>
 * A quantidade é um texto livre porque cada material tem a sua unidade
 * (sacos, kg, caixas, unidades) e não é usada em cálculos.
 */
public class ItemMaterial {

	private String nome;
	private String quantidade;

	/**
	 * Cria um item da lista de materiais.
	 *
	 * @param nome       nome do material, por exemplo "Rejunte cinza"
	 * @param quantidade quantidade com a unidade, por exemplo "2 kg"
	 * @throws IllegalArgumentException se o nome for nulo ou estiver em branco
	 */
	public ItemMaterial(String nome, String quantidade) {
		if (nome == null || nome.isBlank()) {
			throw new IllegalArgumentException("O nome do material é obrigatório.");
		}
		this.nome = nome;
		this.quantidade = quantidade;
	}

	/**
	 * Devolve o nome do material.
	 *
	 * @return nome do material
	 */
	public String getNome() {
		return nome;
	}

	/**
	 * Devolve a quantidade do material, com a unidade.
	 *
	 * @return quantidade, por exemplo "5 sacos"
	 */
	public String getQuantidade() {
		return quantidade;
	}

	/**
	 * Devolve o item no formato de uma linha da lista, como "- Argamassa ACIII: 5 sacos".
	 *
	 * @return linha do item para a mensagem enviada ao cliente
	 */
	@Override
	public String toString() {
		return "- " + nome + ": " + quantidade;
	}
}
