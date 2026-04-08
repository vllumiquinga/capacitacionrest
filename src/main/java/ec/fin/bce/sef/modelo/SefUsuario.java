package ec.fin.bce.sef.modelo;

import java.io.Serializable;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Timestamp;
import java.util.List;

/**
 * The persistent class for the sef_usuarios database table.
 * 
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "sef_usuarios")
@NamedQuery(name = "SefUsuario.findAll", query = "SELECT s FROM SefUsuario s")
public class SefUsuario implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "cod_usuario")
    private String codUsuario;

    @Column(name = "cod_login_actualiza")
    private String codLoginActualiza;

    @Column(name = "dir_correo_electronico")
    private String dirCorreoElectronico;

    @Column(name = "fec_actualiza")
    private Timestamp fecActualiza;

    @Column(name = "fec_vigencia")
    private Timestamp fecVigencia;

    @Column(name = "nom_usuarios")
    private String nomUsuarios;

    @Column(name = "sts_envia_notificacion")
    private String stsEnviaNotificacion;

    @Column(name = "sts_usuario")
    private String stsUsuario;

    @Column(name = "tip_usuario")
    private String tipUsuario;

    @Column(name = "cod_inst", insertable = false, updatable = false)
    private String codInst;

    // bi-directional many-to-one association to SefFormulario
    @OneToMany(mappedBy = "sefUsuario1")
    private List<SefFormulario> sefFormularios1;

    // bi-directional many-to-one association to SefFormulario
    @OneToMany(mappedBy = "sefUsuario2")
    private List<SefFormulario> sefFormularios2;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumns({ @JoinColumn(name = "cod_inst", referencedColumnName = "ci_tenedor") })
    private SefTenedor sefTenedor;

}