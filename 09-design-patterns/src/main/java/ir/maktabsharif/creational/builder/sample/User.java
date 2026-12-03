package ir.maktabsharif.creational.builder.sample;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Builder
@Data
@AllArgsConstructor
public class User {
    private Integer id;
    private String firstname;
    private String lastname;
    private String email;
    private String phone;
    private String address;
    private String nationalId;
    private String zipcode;



    static void main(){
        User user = User.builder()
                .id(1)
                .lastname("alavi")
                .firstname("ali")
                .build();
    }
}
