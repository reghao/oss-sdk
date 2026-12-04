package cn.reghao.oss.sdk.model;

import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * @author reghao
 * @date 2026-12-01 11:21:40
 */
@NoArgsConstructor
@Data
public class MediaPhotoDto implements Serializable {
    private static final long serialVersionUID = 1L;

    @NotNull
    private String sha256sum;
    @NotNull
    private String manufacturer;
    @NotNull
    private String model;
    private String software = "";
    @NotNull
    private LocalDateTime shotAt;
    private Double longitude = 0.0D;
    private Double latitude = 0.0D;
}
