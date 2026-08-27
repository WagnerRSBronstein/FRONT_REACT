package school.sptech.projeto_jogos;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/jogos")
@CrossOrigin(origins = "http://localhost:5173")
public class JogoController {

    private final JogoRepository jogoRepository;

    public JogoController(JogoRepository jogoRepository) {
        this.jogoRepository = jogoRepository;
    }

    @GetMapping
    public ResponseEntity<List<Jogo>> listarJogos() {
        return ResponseEntity.ok(jogoRepository.listarTodos());
    }

    @PostMapping
    public ResponseEntity<Boolean> cadastrar(@RequestBody Jogo novoJogo) {
        boolean cadastrou = jogoRepository.cadastrar(novoJogo);

        if (!cadastrou) {
            return ResponseEntity.badRequest().body(false);
        }

        return ResponseEntity.status(201).body(true);
    }

    @GetMapping("/nome/{nome}")
    public ResponseEntity<List<Jogo>> listarNome( @PathVariable String nome ) {
        return ResponseEntity.ok(
                jogoRepository.buscarPorNome(nome)
        );
    }

    @PutMapping("/id/{id}")
    public ResponseEntity<Jogo> atualizar( @PathVariable Integer id, @RequestBody Jogo jogo ) {
        Jogo jogoAtualizado = jogoRepository.atualizar(id, jogo);

        if (jogoAtualizado == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(jogoAtualizado);
    }

    @DeleteMapping("/id/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Integer id) {
        boolean deletado = jogoRepository.deletar(id);

        if (!deletado) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }
}