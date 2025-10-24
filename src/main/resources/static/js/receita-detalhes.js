document.addEventListener("DOMContentLoaded", () => {
  console.log("JS de detalhes carregado com sucesso!");

  const btnExcluir = document.getElementById("btn-excluir");

  if (btnExcluir) {
    btnExcluir.addEventListener("click", async () => {
      const id = btnExcluir.dataset.id;
      const confirmar = confirm("Tem certeza que deseja excluir esta receita?");
      if (!confirmar) return;

      try {
        const response = await fetch(`/receita/${id}/excluir`, {
          method: "DELETE"
        });

        if (response.ok) {
          alert("Receita excluída com sucesso!");
          window.location.href = "/"; // redireciona para a página inicial
        } else {
          alert("Erro ao excluir receita.");
        }
      } catch (error) {
        console.error("Erro na exclusão:", error);
        alert("Erro ao excluir receita.");
      }
    });
  }
});
