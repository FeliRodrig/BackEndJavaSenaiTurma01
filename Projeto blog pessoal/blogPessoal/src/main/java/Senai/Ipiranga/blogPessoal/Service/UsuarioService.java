package Senai.Ipiranga.blogPessoal.Service;

import java.nio.charset.Charset;
import java.util.Optional;
import org.apache.commons.codec.binary.Base64;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import Senai.Ipiranga.blogPessoal.Model.Usuario;
import Senai.Ipiranga.blogPessoal.Model.UsuarioLogin;
import Senai.Ipiranga.blogPessoal.Repository.UsuarioRepository;


@Service
public class UsuarioService {
	@Autowired
	private UsuarioRepository repository;
	
	public Usuario cadastrarUsuario (Usuario usuario) {
		BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(); 
		String passEncoder = encoder.encode (usuario.getSenha());
		usuario.setSenha(passEncoder);
		return repository.save(usuario);
	}
	
	// Client == DB data // User == Front end input
	public Optional<UsuarioLogin> logar (Optional<UsuarioLogin>Usuario){
		BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
		Optional<Usuario> usuario = repository.findByUsuario(Usuario.get().getUsuario());
		
		if (usuario.isPresent()) {
			if (encoder.matches(Usuario.get().getSenha(), usuario.get().getSenha())) {
				String auth = Usuario.get().getUsuario() + ":" + Usuario.get().getSenha();
				byte[] encodeAuth = Base64.encodeBase64(auth.getBytes(Charset.forName("US-ASCII")));
				String authHeader = "Basic" + new String(encodeAuth);
				Usuario.get().setToken(authHeader);
				Usuario.get().setId(usuario.get().getId());
				Usuario.get().setNome(usuario.get().getNome());
				Usuario.get().setFoto(usuario.get().getFoto());
				Usuario.get().setTipo(usuario.get().getTipo());
				return Usuario;
				
			}
			
		}
		return null;
	}

}
