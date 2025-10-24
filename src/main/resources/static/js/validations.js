document.addEventListener("DOMContentLoaded", () => {
  console.log("JS carregado com sucesso!");

  const form = document.getElementById("form-receita");
  const lista = document.getElementById("ingredientes-lista");
  const campo = document.getElementById("novo-ingrediente");
  const hidden = document.getElementById("ingredientes");
  const btnAdd = document.getElementById("btn-add");

  let ingredientes = [];

  // --- Carregar ingredientes existentes (modo edição) ---
  if (lista && lista.dataset.ingredientes) {
    const texto = lista.dataset.ingredientes.trim();
    if (texto !== "") {
      ingredientes = texto.split(";").map(i => i.trim()).filter(i => i !== "");
      atualizarLista();
      hidden.value = ingredientes.join(";");
    }
  }

  // --- Adicionar novo ingrediente ---
  if (btnAdd) {
    btnAdd.addEventListener("click", () => {
      const valor = campo.value.trim();
      if (valor) {
        ingredientes.push(valor);
        campo.value = "";
        atualizarLista();
        hidden.value = ingredientes.join(";");
      }
    });
  }

  // --- Atualizar lista visual dos ingredientes ---
  function atualizarLista() {
    lista.innerHTML = "";
    ingredientes.forEach((i, idx) => {
      const item = document.createElement("div");
      item.classList.add("ingrediente-item");
      item.innerHTML = `
        <span>${idx + 1}. ${i}</span>
        <button type="button" class="btn-remover" data-index="${idx}">x</button>
      `;
      lista.appendChild(item);
    });

    // Botões de remover
    const botoesRemover = lista.querySelectorAll(".btn-remover");
    botoesRemover.forEach(btn => {
      btn.addEventListener("click", () => {
        const index = parseInt(btn.dataset.index);
        ingredientes.splice(index, 1);
        atualizarLista();
        hidden.value = ingredientes.join(";");
      });
    });
  }

  // --- Validação e envio do formulário ---
  if (form) {
    form.addEventListener("submit", function (e) {
      e.preventDefault();
      if (validarFormulario(form)) {
        enviarFormulario(form);
      }
    });
  }

  // --- Funções de validação ---
  function validarFormulario(form) {
    let valido = true;
    const inputs = form.querySelectorAll("input[required], textarea[required]");
    inputs.forEach(input => {
      const erro = input.nextElementSibling;
      if (erro && erro.classList.contains("erro")) {
        erro.remove();
      }

      if (input.value.trim() === "") {
        mostrarErro(input, "Campo obrigatório");
        valido = false;
      } else if (input.hasAttribute("minlength")) {
        const min = parseInt(input.getAttribute("minlength"));
        if (input.value.length < min) {
          mostrarErro(input, `Mínimo ${min} caracteres`);
          valido = false;
        }
      }
    });
    return valido;
  }

  function mostrarErro(input, mensagem) {
    const div = document.createElement("div");
    div.classList.add("erro");
    div.style.color = "red";
    div.style.fontSize = "0.9rem";
    div.textContent = mensagem;
    input.insertAdjacentElement("afterend", div);
    input.classList.add("input-invalido");
  }

  document.addEventListener("input", e => {
    if (e.target.classList.contains("input-invalido")) {
      e.target.classList.remove("input-invalido");
      const erro = e.target.nextElementSibling;
      if (erro && erro.classList.contains("erro")) erro.remove();
    }
  });

  // --- Função de envio via Fetch ---
  function enviarFormulario(form) {
    const formData = new FormData(form);

    const url = window.location.pathname.includes("editar")
      ? "/salvar-edicao-receita"
      : "/salvar-receita";

    fetch(url, {
      method: "POST",
      body: formData
    })
      .then(response => {
        if (response.ok) {
          if (url === "/salvar-edicao-receita") {
            mostrarMensagemSucesso(form, "Receita editada com sucesso!");
          } else {
            mostrarMensagemSucesso(form, "Receita publicada com sucesso!");
          }
        } else {
          alert("Erro ao salvar a receita.");
        }
      })
      .catch(error => {
        console.error("Erro na requisição:", error);
        alert("Erro ao salvar a receita.");
      });
  }

  // --- Mensagem de sucesso ---
  function mostrarMensagemSucesso(form, texto) {
    form.reset();
    form.style.display = "none";

    const sucesso = document.createElement("div");
    sucesso.classList.add("mensagem-sucesso");
    sucesso.style.color = "green";
    sucesso.style.fontSize = "1.2rem";
    sucesso.style.marginTop = "20px";
    sucesso.textContent = texto;
    form.parentNode.appendChild(sucesso);

    setTimeout(() => {
      sucesso.remove();
      form.style.display = "block";
    }, 3000);
  }
});
