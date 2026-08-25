package Senai.Ipiranga.blogPessoal.Security;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import Senai.Ipiranga.blogPessoal.Model.Usuario;
import Senai.Ipiranga.blogPessoal.Repository.UsuarioRepository;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {
	
	@Autowired
	private UsuarioRepository userRepository;

	@Override //Sobreposição conceito do poliformismo.
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		Optional<Usuario> user = userRepository.findByUsuario(username);
		user.orElseThrow(()-> new UsernameNotFoundException(username + " Not Found. "));
		return user.map(UserDetailsImpl::new).get();
	}
}
