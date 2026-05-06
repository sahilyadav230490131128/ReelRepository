package com.example.EEIC.Dtos;
import com.example.EEIC.Validations.Visiblity;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@AllArgsConstructor
@Builder
@Getter
@Setter
public class ReelPostRequest {

   // @NotBlank(message = "videoUrl cant be blank")
    private String videoUrl;
    private String caption;
   // @NotBlank(message = "you must provide the visibility")
   // @Visiblity
    private String visibility ;

}
