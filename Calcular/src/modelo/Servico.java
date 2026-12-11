package modelo;

/**
 * Serviço de obra que pode ser orçado, como revestimento ou rodapé.
 * <p>
 * Esta classe é abstrata: cada serviço concreto define a sua própria
 * forma de calcular o preço a partir das medidas do ambiente.
 */
public abstract class Servico {

	private String nome;
	private double precoPorM2;

	/**
	 * Constrói um serviço base com nome e valor unitário.
	 *
	 * @param nome       Nome descritivo do serviço.
	 * @param precoPorM2 Preço cobrado por unidade de medida (metro quadrado ou linear), em reais.
	 */
	public Servico(String nome, double precoPorM2) {
		this.nome = nome;
		this.precoPorM2 = precoPorM2;
	}

	/**
	 * Calcula o preço do serviço para o ambiente informado.
	 * Cada serviço concreto define como as medidas viram quantidade cobrada.
	 *
	 * @param largura     Largura do ambiente, em metros.
	 * @param comprimento Comprimento do ambiente, em metros.
	 * @return Preço total da mão de obra, em reais.
	 */
	public abstract double calcularPreco(double largura, double comprimento);

	/**
	 * Obtém o nome do serviço.
	 *
	 * @return O nome do serviço.
	 */
	public String getNome() {
		return nome;
	}

	/**
	 * Define ou atualiza o nome do serviço.
	 *
	 * @param nome Novo nome do serviço.
	 */
	public void setNome(String nome) {
		this.nome = nome;
	}

	/**
	 * Obtém o preço unitário cobrado pelo serviço.
	 *
	 * @return Valor unitário em reais.
	 */
	public double getPrecoPorM2() {
		return precoPorM2;
	}

	/**
	 * Define ou atualiza o preço unitário cobrado pelo serviço.
	 *
	 * @param precoPorM2 Novo valor unitário em reais.
	 */
	public void setPrecoPorM2(double precoPorM2) {
		this.precoPorM2 = precoPorM2;
	}
}