package com.spring.boot.resturantbackend.controllers.vm;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Setter
@Getter
@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(name = "RequestOrderVm", description = "Request VM containing a list of order items")
public class RequestOrderVm {

    @NotEmpty(message = "not_empty.order.items")
    @Size(min = 1, message = "min.order.items")
    @Valid
    @Schema(description = "List of order items (must contain at least one item)", required = true)
    private List<OrderVm> orderVms;

}
