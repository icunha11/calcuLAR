package modelo;

import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

/**
 * Representa uma solicitação de visita técnica ou orçamento realizada por um cliente.
 * Armazena os dados do serviço solicitado, dimensões, estimativa de valor,
 * agendamento (data e turno), profissional responsável e status atual do chamado.
 */
public class SolicitacaoVisita {

	private Cliente cliente;
	private Profissional profissional;
	private Servico tipoDeServico;

	private double area;
	private double valorEstimado;
	private LocalDate dataVisita;
	private Turno turno;
	private StatusChamado status;

	/**
	 * Constrói uma nova solicitação de visita com status inicial {@link StatusChamado#PENDENTE}.
	 *
	 * @param cliente       Cliente que solicitou a visita.
	 * @param tipoDeServico Tipo de serviço desejado pelo cliente.
	 * @param area          Área total do serviço em metros quadrados.
	 * @param valorEstimado Valor estimado inicial para a execução do serviço.
	 * @param dataVisita    Data agendada para a visita técnica.
	 * @param turno         Turno escolhido para a realização da visita.
	 */
	public SolicitacaoVisita(Cliente cliente, Servico tipoDeServico, double area,
			double valorEstimado, LocalDate dataVisita, Turno turno) {

		this.cliente = cliente;
		this.tipoDeServico = tipoDeServico;
		this.area = area;
		this.valorEstimado = valorEstimado;
		this.dataVisita = dataVisita;
		this.turno = turno;
		this.status = StatusChamado.PENDENTE;
	}

	/**
	 * Obtém o cliente associado à solicitação de visita.
	 *
	 * @return O objeto {@link Cliente} solicitante.
	 */
	public Cliente getCliente() {
		return cliente;
	}

	/**
	 * Define ou atualiza o cliente associado à solicitação de visita.
	 *
	 * @param cliente Novo {@link Cliente} solicitante.
	 */
	public void setCliente(Cliente cliente) {
		this.cliente = cliente;
	}

	/**
	 * Obtém o profissional atribuído para atender à visita.
	 *
	 * @return O {@link Profissional} responsável, ou {@code null} caso ainda não atribuído.
	 */
	public Profissional getProfissional() {
		return profissional;
	}

	/**
	 * Atribui um profissional para atender à solicitação de visita.
	 *
	 * @param profissional {@link Profissional} que realizará o atendimento.
	 */
	public void setProfissional(Profissional profissional) {
		this.profissional = profissional;
	}

	/**
	 * Obtém o serviço solicitado.
	 *
	 * @return O objeto {@link Servico} correspondente à solicitação.
	 */
	public Servico getTipoDeServico() {
		return tipoDeServico;
	}

	/**
	 * Define o tipo de serviço da solicitação.
	 *
	 * @param tipoDeServico Novo {@link Servico} solicitado.
	 */
	public void setTipoDeServico(Servico tipoDeServico) {
		this.tipoDeServico = tipoDeServico;
	}

	/**
	 * Obtém a área medida para o serviço.
	 *
	 * @return Área em metros quadrados.
	 */
	public double getArea() {
		return area;
	}

	/**
	 * Define a área medida para o serviço.
	 *
	 * @param area Nova área em metros quadrados.
	 */
	public void setArea(double area) {
		this.area = area;
	}

	/**
	 * Obtém o valor estimado do orçamento para a visita.
	 *
	 * @return Valor estimado em reais.
	 */
	public double getValorEstimado() {
		return valorEstimado;
	}

	/**
	 * Define o valor estimado do orçamento para a visita.
	 *
	 * @param valorEstimado Novo valor estimado em reais.
	 */
	public void setValorEstimado(double valorEstimado) {
		this.valorEstimado = valorEstimado;
	}

	/**
	 * Obtém a data agendada para a visita.
	 *
	 * @return Objeto {@link LocalDate} representando a data da visita.
	 */
	public LocalDate getDataVisita() {
		return dataVisita;
	}

	/**
	 * Define uma nova data para a visita.
	 *
	 * @param dataVisita Nova data representada por {@link LocalDate}.
	 */
	public void setDataVisita(LocalDate dataVisita) {
		this.dataVisita = dataVisita;
	}

	/**
	 * Obtém o turno agendado para a visita.
	 *
	 * @return O {@link Turno} da visita (manhã, tarde ou noite).
	 */
	public Turno getTurno() {
		return turno;
	}

	/**
	 * Define o turno agendado para a visita.
	 *
	 * @param turno Novo {@link Turno} para a visita.
	 */
	public void setTurno(Turno turno) {
		this.turno = turno;
	}

	/**
	 * Obtém o status atual do chamado da visita.
	 *
	 * @return O {@link StatusChamado} atual da solicitação.
	 */
	public StatusChamado getStatus() {
		return status;
	}

	/**
	 * Atualiza o status do chamado da visita.
	 *
	 * @param status Novo {@link StatusChamado} da solicitação.
	 */
	public void setStatus(StatusChamado status) {
		this.status = status;
	}

	/**
	 * Gera um resumo textual formatado no padrão brasileiro contendo os detalhes
	 * do agendamento, metragem, estimativa de valor, data, dia da semana e turno.
	 *
	 * @return {@code String} formatada com o relatório da solicitação de visita.
	 */
	public String gerarRelatorio() {

		String valorFormatado, dataFormatada, diaSemana, areaFormatada;
		Locale ptBr = Locale.of("pt", "Br");

		NumberFormat fmtMoeda = NumberFormat.getCurrencyInstance(ptBr);
		valorFormatado = fmtMoeda.format(this.valorEstimado);

		DateTimeFormatter fmtData = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		dataFormatada = this.dataVisita.format(fmtData);

		DateTimeFormatter fmtDiaSemana = DateTimeFormatter.ofPattern("EEEE", ptBr);
		diaSemana = this.dataVisita.format(fmtDiaSemana);

		String textoTurno = "";
		if (this.turno == Turno.MANHA) {
			textoTurno = "pela manhã";
		} else if (this.turno == Turno.TARDE) {
			textoTurno = "pela tarde";
		} else if (this.turno == Turno.NOITE) {
			textoTurno = "pela noite";
		}

		areaFormatada = String.format(ptBr, "%.2f", this.area);

		return String.format("Novo agendamento solicitado: %s, área de %s metros quadrados, estimativa de %s, para %s (%s) $s.",
				this.tipoDeServico.getNome(),
				areaFormatada,
				valorFormatado,
				diaSemana,
				dataFormatada,
				textoTurno);
	}
}