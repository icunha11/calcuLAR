package modelo;

import java.util.ArrayList;
import java.util.List;

/**
 * Representa um serviço concluído e avaliado por um cliente no portfólio de um profissional.
 * Armazena a descrição da obra, o tipo de serviço executado, a metragem,
 * os caminhos das fotos de registro e a nota atribuída pelo cliente.
 */
public class TrabalhoRealizado {

	private String descricao;
	private TipoServico tipoServico;
	private double metragem;
	private List<String> caminhoFotos;
	private double notaCliente;

	/**
	 * Constrói um registro de trabalho realizado com validação de metragem e nota.
	 *
	 * @param descricao    Descrição detalhada do serviço executado.
	 * @param tipoServico  Categoria do serviço realizado ({@link TipoServico}).
	 * @param metragem     Metragem total executada, devendo ser maior que zero.
	 * @param caminhoFotos Lista com os caminhos ou URLs das fotos do trabalho (pode ser {@code null}).
	 * @param notaCliente  Avaliação dada pelo cliente, devendo estar no intervalo de 1 a 5.
	 * @throws IllegalArgumentException Se a {@code metragem} for menor ou igual a zero,
	 *                                  ou se a {@code notaCliente} estiver fora do intervalo [1, 5].
	 */
	public TrabalhoRealizado(String descricao, TipoServico tipoServico, double metragem,
			List<String> caminhoFotos, double notaCliente) {
		if (metragem <= 0) {
			throw new IllegalArgumentException("A metragem deve ser maior que 0.");
		}
		if (notaCliente < 1 || notaCliente > 5) {
			throw new IllegalArgumentException("A nota deve estar entre 1 e 5.");
		}

		this.descricao = descricao;
		this.tipoServico = tipoServico;
		this.metragem = metragem;
		if (caminhoFotos != null) {
			this.caminhoFotos = new ArrayList<>(caminhoFotos);
		} else {
			this.caminhoFotos = new ArrayList<>();
		}
		this.notaCliente = notaCliente;
	}

	/**
	 * Obtém a descrição do trabalho realizado.
	 *
	 * @return A descrição do serviço executado.
	 */
	public String getDescricao() {
		return descricao;
	}

	/**
	 * Obtém a categoria do serviço realizado.
	 *
	 * @return O {@link TipoServico} correspondente ao trabalho.
	 */
	public TipoServico getTipoServico() {
		return tipoServico;
	}

	/**
	 * Obtém a metragem total executada no trabalho.
	 *
	 * @return A metragem em metros quadrados ou lineares.
	 */
	public double getMetragem() {
		return metragem;
	}

	/**
	 * Obtém uma cópia da lista de caminhos das fotos do trabalho realizado,
	 * preservando o encapsulamento da lista interna.
	 *
	 * @return Nova {@link List} contendo os caminhos das fotos registradas.
	 */
	public List<String> getCaminhoFotos() {
		return new ArrayList<>(caminhoFotos);
	}

	/**
	 * Obtém a nota de avaliação atribuída pelo cliente ao serviço.
	 *
	 * @return A nota do cliente (de 1.0 a 5.0).
	 */
	public double getNotaCliente() {
		return notaCliente;
	}
}