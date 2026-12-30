// 1. src/main/java/techzone/model/User.java
package techzone.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document(collection = "users")
public class User {
    @Id
    private String id;
    private String fullName;

    @Indexed(unique = true)
    private String email;
    private String phone;
    private String password;
    private String role = "USER";
}
