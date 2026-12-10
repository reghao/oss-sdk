package cn.reghao.oss.sdk.model;

import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * @author reghao
 * @date 2026-12-01 11:21:40
 */
@NoArgsConstructor
@Data
public class MediaInfoDto implements Serializable {
    private static final long serialVersionUID = 1L;

    @NotNull
    private String sha256sum;
    private Integer objectType;
    private Long size;
    private String filename;
    private String formatName;
    // 单位秒
    private Double duration;
    private Integer width;
    private Integer height;
    // 是否横屏
    private Boolean horizontal;
    private String videoCodec;
    private Long vBitrate;
    private String audioCodec;
    private Long aBitrate;
    private MediaPhotoDto mediaPhoto;
    private String urlType;
    private String url;
    private String quality;

    public MediaInfoDto(String sha256sum, int objectType, long size) {
        this.sha256sum = sha256sum;
        this.objectType = objectType;
        this.size = size;
    }
}
