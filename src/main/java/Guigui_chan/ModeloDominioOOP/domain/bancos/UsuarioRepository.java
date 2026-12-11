package Guigui_chan.ModeloDominioOOP.domain.bancos;

import Guigui_chan.ModeloDominioOOP.domain.entidades.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
}