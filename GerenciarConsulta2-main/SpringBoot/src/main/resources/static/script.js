// FORMATAR CPF
const inputCpf = document.getElementById("cpf"); // Certifique-se que o ID no HTML é 'cpf'
if (inputCpf) {
    inputCpf.addEventListener("input", function() {
        formatarCPF(this);
    });
}

// ESPERAR CARREGAR A PÁGINA
document.addEventListener('DOMContentLoaded', () => {

    // BOTÃO "PROCESSANDO..."
    const form = document.querySelector('form');
    if (form) {
        form.addEventListener('submit', () => {
            const btn = form.querySelector('button[type="submit"]');
            if (btn) {
                btn.textContent = "Processando...";
                btn.disabled = true;
            }
        });
    }

    // LOGIN PACIENTE
    const formLoginPaciente = document.getElementById("formLoginPaciente");
    if (formLoginPaciente) {
        formLoginPaciente.addEventListener("submit", function(e) {
            e.preventDefault();

            const cpfDigitado = document.querySelector("input[name='cpf']").value;
            const dataDigitada = document.querySelector("input[name='data_nascimento']").value;

            const cpfSalvo = localStorage.getItem("cpf");
            const nascimentoSalvo = localStorage.getItem("nascimento");

            if (cpfDigitado === cpfSalvo && dataDigitada === nascimentoSalvo) {
                alert("Login realizado com sucesso!");
                localStorage.setItem("usuarioLogado", "true");
                window.location.href = "agendamento.html";
            } else {
                alert("CPF ou data de nascimento incorretos!");
            }
        });
    }

    // LOGIN MÉDICO
    const formLoginMedico = document.getElementById("formLoginMedico");
    if (formLoginMedico) {
        formLoginMedico.addEventListener("submit", function(e) {
            e.preventDefault();

            const cpf = document.querySelector("input[name='cpf']").value;
            const senha = document.querySelector("input[name='senha']").value;

            if (cpf === "123" && senha === "123") {
                alert("Login médico OK!");
                localStorage.setItem("usuarioLogado", "true");
                localStorage.setItem("tipoUsuario", "medico");
                window.location.href = "dashboard_medico.html";
            } else {
                alert("Login inválido!");
            }
        });
    }

});
