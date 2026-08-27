package Senai.Ipiranga.blogPessoal.Controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import Senai.Ipiranga.blogPessoal.Model.Usuario;
import Senai.Ipiranga.blogPessoal.Model.UsuarioLogin;
import Senai.Ipiranga.blogPessoal.Repository.UsuarioRepository;
import Senai.Ipiranga.blogPessoal.Service.UsuarioService;



@RestController
@CrossOrigin(origins = "*",allowedHeaders = "*")
@RequestMapping("/usuario")
public class UsuarioController {
	
	@Autowired //acesso as informações do repositorio abaixo, injeção de dependencia
	private UsuarioRepository repository;
	@Autowired
	private UsuarioService usuarioService;
	
	@GetMapping//faz mapeament para fazer uma pesquisa, ja que pega tudo, n tem endereço
	public ResponseEntity<List<Usuario>> getAll(){ //
		return ResponseEntity.ok(repository.findAll());
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Usuario> getById(@PathVariable Long id){
		return repository.findById(id).map(resp->ResponseEntity.ok(resp)).orElse(ResponseEntity.notFound().build());
	}
	
	@PostMapping("/logar")
	public ResponseEntity<UsuarioLogin> autentication(@RequestBody Optional <UsuarioLogin>user){
		return usuarioService.logar(user).map(resp->ResponseEntity.ok(resp)).orElse(ResponseEntity.status(HttpStatus.UNAUTHORIZED).build());
	}
	@PostMapping("/cadastrar")
	public ResponseEntity<Usuario> post(@RequestBody Usuario usuario){
		return ResponseEntity.status(HttpStatus.CREATED).body(usuarioService.cadastrarUsuario(usuario));
	}
	@PutMapping
	public ResponseEntity<Usuario> put(@RequestBody Usuario usuario){
		return ResponseEntity.ok(repository.save(usuario));
	}
	@DeleteMapping("/{id}")
	public void delete(@PathVariable long id) {
		repository.deleteById(id);
	}
	
}