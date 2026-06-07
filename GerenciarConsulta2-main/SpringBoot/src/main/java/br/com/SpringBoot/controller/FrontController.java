package br.com.SpringBoot.controller;

import br.com.SpringBoot.model.Cliente;
import br.com.SpringBoot.service.ClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import java.time.LocalDate;

@Controller
public class FrontController {

    @Autowired
    private ClienteService clienteService;

    @GetMapping("/quem") public String abrirQuem() {return "quem";}

    // Rota da tela de Login
    @GetMapping("/login-cliente")
    public String loginCLiente() {
        return "loginCliente";
    }

    // Rota da tela de Cadastro
    @GetMapping("/cadastro-cliente")
    public String cadastroCliente() {
        return "cadastroCliente";
    }

    // Processamento do Cadastro
    @PostMapping("/cadastro-cliente")
    public String efetuarcadastro(@RequestParam("nome") String nome,
                                  @RequestParam("cpf") String cpf,
                                  @RequestParam("email") String email,
                                  @RequestParam("telefone") String telefone,
                                  @RequestParam("nascimento") String nascimento) {

        Cliente novoCliente = new Cliente();
        novoCliente.setNome(nome);
        novoCliente.setCpf(cpf);
        novoCliente.setEmail(email);
        novoCliente.setTelefone(telefone);
        novoCliente.setNascimento(LocalDate.parse(nascimento));
        clienteService.salvar(novoCliente);

        return "redirect:/login-cliente";
    }

    // Rota da tela principal (Painel de Cards)
    @GetMapping("/agendamentoConsulta")
    public String abrirPaginaAgendamento() {
        return "agendamentoConsulta";
    }
    // Rota da tela login medico
    @GetMapping("/login-medico")
    public String loginMedico() {
        return "loginMedico";}

    // Rota da tela de histórico (Meus Agendamentos)
    @GetMapping("/meus-agendamentos")
    public String abrirMeusAgendamentos() {
        return "meus-agendamentos";
    }

    @GetMapping("/dashboard-medico")
    public String dashboardMedico() {
        return "dashboard_medico";
    }
}