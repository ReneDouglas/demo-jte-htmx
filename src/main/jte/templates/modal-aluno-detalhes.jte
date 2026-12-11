@import br.edu.ifpb.demojtev2.Aluno
@param Aluno aluno
<div class="modal">
    <div class="modal-conteudo">
        <h2>Detalhes do Aluno</h2>
        <p><strong>ID:</strong> ${aluno.getId()}</p>
        <p><strong>Nome:</strong> ${aluno.getNome()}</p>
        <p><strong>Matrícula:</strong> ${aluno.getMatricula()}</p>
        <p><strong>Sexo:</strong> ${aluno.getSexo()}</p>
        <p><strong>Email:</strong> ${aluno.getEmail()}</p>
        <p><strong>Data de Nascimento:</strong> ${aluno.dataNascFormatada()}</p>
        <button onclick="this.closest('.modal').remove()">Fechar</button>
    </div>
</div>
