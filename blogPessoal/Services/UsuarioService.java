package SENAI.ipiranga.com.blogPessoal.Services;

import java.nio.charset.Charset;
import java.util.Optional;

import org.apache.commons.codec.binary.Base64;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import SENAI.ipiranga.com.blogPessoal.Model.Usuario;
import SENAI.ipiranga.com.blogPessoal.Model.UsuarioLogin;
import SENAI.ipiranga.com.blogPessoal.Repository.UsuarioRepository;

@Service
public class UsuarioService {
	
	@Autowired
	private UsuarioRepository repository;
	
	public Usuario cadastrarUsuario(Usuario usuario) {
		BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
		String senhaEncoder = encoder.encode(usuario.getSenha());
		usuario.setSenha(senhaEncoder);
		return repository.save(usuario);
	}
	
	public Optional<UsuarioLogin> logar(Optional<UsuarioLogin>user){// public retorno metodo
		BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();//declaração do obj que criptografa
		Optional<Usuario> usuario = repository.findByUsuario(user.get().getUsuario());//recebe do cliente
		
		if(usuario.isPresent()) {
			if (encoder.matches(user.get().getSenha(), usuario.get().getSenha())) {
				String auth = user.get().getUsuario()+":"+usuario.get().getSenha();
				byte[] encodedAuth = Base64.encodeBase64(auth.getBytes(Charset.forName("US-ASCII")));
				String authHeader = "Basic " + new String(encodedAuth);
				user.get().setToken(authHeader);
				user.get().setId(usuario.get().getId());
				user.get().setNome(usuario.get().getNome());
				user.get().setFoto(usuario.get().getFoto());
				user.get().setTipo(usuario.get().getTipo());
				//incluir outros parametros como cpf 
				return user;
			}
		}
		return null;
	}
}
