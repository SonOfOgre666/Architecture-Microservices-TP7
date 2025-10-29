package ma.ws.jaxrs.entities;

import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.persistence.*;
import lombok.*;
import java.util.Date;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@XmlRootElement
public class Compte {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  private double solde;
  @Temporal(TemporalType.DATE)
  private Date dateCreation;
  @Enumerated(EnumType.ORDINAL)
  private TypeCompte type;
}