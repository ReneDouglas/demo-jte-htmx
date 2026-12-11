@import br.edu.ifpb.demojtev2.Aluno
@import java.util.List
@param List<Aluno> alunos

<!DOCTYPE html>
<html lang="en">
@template.templates.head(titulo = "Página Listar Alunos")
<body>
    @template.templates.menu()

    <h1>Lista de Alunos</h1>
    <table>
        <thead>
            <tr>
                <th>Nome</th>
                <th>Email</th>
                <th>Sexo</th>
                <th>Ver Detalhes</th>
            </tr>
        </thead>
        <tbody>
            @for (Aluno aluno : alunos)
                <tr>
                    <td>${aluno.getNome()}</td>
                    <td>${aluno.getEmail()}</td>
                    <td>${aluno.getSexo()}</td>
                    <td><button hx-get="/alunos/${aluno.getId()}" hx-target="#modal-aluno-detalhes">Ver Detalhes</button></td>
                </tr>
            @else
                <tr>
                    <td colspan="4">Nenhum aluno cadastrado.</td>
                </tr>
            @endfor
        </tbody>
    </table>
    <div id="modal-aluno-detalhes"></div>

</body>
</html>