package br.com.fatec.atv_2.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/disciplinas")
@Tag(name = "Gerenciamento de Disciplinas", description = "Serviço para consulta e registro de disciplinas acadêmicas")
public class DisciplinasController {

    private final Map<Integer, Map<String, String>> DisciplinasBD = new HashMap<>();

    public DisciplinasController(){
        DisciplinasBD.put(1, Map.of("id", "1", "name", "Integração e entrega contínua"));
        DisciplinasBD.put(2, Map.of("id", "2", "name", "Programação de Dispositivos Móveis"));
    }

    // Lista todas as disciplinas
    @Operation(summary = "Listar todas as disciplinas", description = "Retorna todas as disciplinas atualmente cadastradas no sistema")
    @ApiResponse(responseCode = "200", description = "Lista retornada com sucesso")
    @GetMapping
    public List<Map<String, String>> getAllDisciplinas() {
        return new ArrayList<>(DisciplinasBD.values());
    }

    // Busca disciplina pelo ID
    @Operation(summary = "Consultar disciplina pelo ID", description = "Retorna as informações de uma disciplina através de seu identificador")
    @ApiResponse(responseCode = "200", description = "Disciplina localizada")
    @Parameter(name = "id", description = "ID da disciplina para consulta", required = true)
    @GetMapping("/{id}")
    public Map<String, String> getDisciplineById(@PathVariable int id){
        return DisciplinasBD.get(id);
    }

    // Cria nova disciplina
    @Operation(summary = "Cadastrar nova disciplina", description = "Insere uma nova disciplina no catálogo acadêmico")
    @ApiResponse(responseCode = "201", description = "Disciplina cadastrada")
    @PostMapping
    public Map<String, String> createDiscipline(@RequestBody Map<String, String> discipline) {
        Map<String, String> newDiscipline = new HashMap<>();

        newDiscipline.put("id", String.valueOf(DisciplinasBD.size() + 1));
        newDiscipline.put("name", discipline.get("name"));

        DisciplinasBD.put(DisciplinasBD.size() + 1, newDiscipline);
        return newDiscipline;
    }
}
