package Senai.Ipiranga.blogPessoal.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity 													//transforma a classe em uma tabela;
@Table(name="usuarioLogin")  								// permite que possa renomear a tabela;
public class UsuarioLogin {
	@Id														// Esta notação (@alguma coisa) Define que o atributo a seguir será definido como primary key.
	@GeneratedValue(strategy=GenerationType.IDENTITY)		// O prox atributo , o preenchimento será automático. Como um incremento (i++)
	
	private long id;
	private String nome;
	private String usuario;
	private String senha;
	private String token;
	private String foto;
	private String tipo;
	
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public String getUsuario() {
		return usuario;
	}
	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}
	public String getSenha() {
		return senha;
	}
	public void setSenha(String senha) {
		this.senha = senha;
	}
	public String getToken() {
		return token;
	}
	public void setToken(String token) {
		this.token = token;
	}
	public String getFoto() {
		return foto;
	}
	public void setFoto(String foto) {
		this.foto = foto;
	}
	public String getTipo() {
		return tipo;
	}
	public void setTipo(String tipo) {
		this.tipo = tipo;
	}
	
	
}
