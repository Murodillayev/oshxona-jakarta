package uz.pdp.oshxona.model;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import uz.pdp.oshxona.model.base.IdEntity;
import uz.pdp.oshxona.model.enums.OrderStatus;

@Entity
@Getter
@Setter
@Table(name = "orders")
public class Order extends IdEntity {

    @ManyToOne
    @JoinColumn(name = "client_id")
    private Client client;

    @ManyToOne
    @JoinColumn(name = "food_id")
    private Food food;

    private Integer amount = 0;

    @Enumerated(value = EnumType.STRING)
    private OrderStatus status = OrderStatus.CREATED;

    @Column(unique = true, nullable = false)
    private String number;

    private String receipt; // telegram image fileId

}
