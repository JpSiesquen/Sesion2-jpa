package pe.edu.cibertec.sesion2jpa.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.cibertec.sesion2jpa.model.Empleado;


public interface EmpleadoRepository extends JpaRepository<Empleado, Long> {

}
