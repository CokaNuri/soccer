package nuri.soccer.DTO;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class PlayerContractDTO {

    public PlayerContractDTO(String name, int transferFee) {
        this.name = name;
        this.transferFee = transferFee;
    }

    private String name;
    private int transferFee;

}
