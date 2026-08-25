package Senai.Ipiranga.blogPessoal.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import Senai.Ipiranga.blogPessoal.Model.Usuario;

@Repository
	public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
	public List<Usuario> findByNomeContainingIgnoreCase (String nome);
	public List<Usuario> findById (long id);
	public Optional<Usuario> findByUsuario (String usuario);
	
}