package br.com.SpringBoot.controller;

import br.com.SpringBoot.dto.ClienteDTO;
import br.com.SpringBoot.dto.ConsultaDTO;
import br.com.SpringBoot.dto.MedicoDTO;
import br.com.SpringBoot.model.Cliente;
import br.com.SpringBoot.model.Consulta;
import br.com.SpringBoot.model.Medico;
import br.com.SpringBoot.service.ClienteService;
import br.com.SpringBoot.service.ConsultaService;
import br.com.SpringBoot.service.MedicoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

    @CrossOrigin(origins = "*")
    @RestController

    public class Controller {

        @Autowired
        private ClienteService clienteService;

        @Autowired
        private MedicoService medicoService;

        @Autowired
        private ConsultaService consultaService;

        //END POINT LOGIN
    @PostMapping("/cliente/login")
    public Cliente loginCliente(@RequestBody Cliente cliente) {
        return clienteService.login(
                cliente.getCpf(),
                cliente.getNascimento()
        );}

    // SALVAR CLIENTE
    @PostMapping("/cliente")
    public Cliente salvarCliente(@RequestBody ClienteDTO clienteDTO){

        Cliente cliente = new Cliente();

        cliente.setNome(clienteDTO.getNome());
        cliente.setCpf(clienteDTO.getCpf());
        cliente.setEmail(clienteDTO.getEmail());
        cliente.setTelefone(clienteDTO.getTelefone());
        cliente.setNascimento(clienteDTO.getNascimento());

        return clienteService.salvar(cliente);
    }

    // LISTAR CLIENTES
    @GetMapping("/cliente")
    public List<Cliente> listarClientes(){
        return clienteService.listar();
    }



    // ATUALIZAR CLIENTE
    @PutMapping("/cliente/{id}")
    public Cliente atualizarCliente(@PathVariable Integer id,
                             @RequestBody Cliente cliente){

        return clienteService.atualizar(id, cliente);
    }

    //Controller Medico

        //SALVAR MEDICO
        @PostMapping("/medico")
        public Medico salvar(@RequestBody MedicoDTO medicoDTO) {

            Medico medico = new Medico();

            medico.setNome(medicoDTO.getNome());
            medico.setCpf(medicoDTO.getCpf());
            medico.setSenha(medicoDTO.getSenha());
            medico.setTelefone(medicoDTO.getTelefone());
            medico.setEspecialidade(medicoDTO.getEspecialidade());
            medico.setStatus(medicoDTO.getStatus());

            return medicoService.salvar(medico);
        }

        //LOGIN MEDICO
        @PostMapping("/medico/login")
        @ResponseBody
        public Medico loginMedico(@RequestBody Medico medico) {
            return medicoService.loginMedico(medico.getCpf(), medico.getSenha());
        }

        //LISTAR
        @GetMapping("/medico")
        public List<Medico> listarMedico() {
            return medicoService.listar();
        }

        //BUSCAR MEDICO
        @GetMapping("/medico/{id}")
        public Medico buscarPorId(@PathVariable Integer id) {
            return medicoService.buscarPorId(id);
        }

        // BUSCAR MÉDICO POR ESPECIALIDADE
        @GetMapping("/medico/especialidade/{especialidade}")
        public List<Medico> buscarPorEspecialidade(@PathVariable String especialidade) {
            return medicoService.buscarPorEspecialidade(especialidade);
        }

        // BUSCAR CONSULTAS POR MEDICOS
        @GetMapping("/consulta/medico/{id}")
        public List<Consulta> buscarConsultasPorMedico(@PathVariable Integer id) {
            return consultaService.listarPorMedicoId(id);
        }

        //LISTAR ESPECIALIDADE
        @GetMapping("/medico/especialidades")
        public List<String> listarEspecialidades() {
            return medicoService.listarEspecialidades();
        }





        // CONTROLLER CONSULTA

            // SALVAR CONSULTA
            @PostMapping("/consulta")
            public Consulta salvarConsulta(@RequestBody ConsultaDTO consultaDTO) {

                Consulta consulta = new Consulta();

                consulta.setDataConsulta(consultaDTO.getDataConsulta());
                consulta.setHoraConsulta(consultaDTO.getHoraConsulta());

                consulta.setCliente(consultaDTO.getCliente());
                consulta.setMedico(consultaDTO.getMedico());

                return consultaService.salvar(consulta);
            }

            // LISTAR CONSULTAS
            @GetMapping("/consulta")
            public List<Consulta> listarConsultas() {
                return consultaService.listarConsultas();
            }

            // BUSCAR CONSULTA POR PROTOCOLO
            @GetMapping("/consulta/{protocolo}")
            public Consulta buscarConsultaProtocolo(@PathVariable Long protocolo) {
                return consultaService.buscarPorProtocolo(protocolo);
            }

            // ALTERAR / REAGENDAR CONSULTA
            @PutMapping("/consulta/{protocolo}")
            public Consulta alterarConsulta(@PathVariable Long protocolo, @RequestBody Consulta consulta) {
                return consultaService.alterarConsulta(protocolo, consulta);
            }

            //  CANCELAR - SEM APAGAR NO BANCO
            // MEIO Q CANCELAR TAMBÉM É UMA ALTERAÇÃO

            @PutMapping("/consulta/cancelar/{protocolo}")
            public Consulta cancelarConsulta(@PathVariable Long protocolo) {
                return consultaService.cancelarConsulta(protocolo);
            }
    }