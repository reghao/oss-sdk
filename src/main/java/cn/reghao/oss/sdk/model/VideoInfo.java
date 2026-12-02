package cn.reghao.oss.sdk.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * @author reghao
 * @date 2023-01-11 10:41:53
 */
@AllArgsConstructor
@NoArgsConstructor
@Data
public class VideoInfo implements Serializable {
    private static final long serialVersionUID = 1L;

    private String objectId;
    private String videoCodec;
    private Long vbitRate;
    private String audioCodec;
    private Long abitRate;
    private String formatName;
    private Integer width;
    private Integer height;
    // 单位秒
    private Double duration;
    private String urlType;
    private String url;
    private String quality;
    private Long size;
    //private LocalDateTime createTime;

    public VideoInfo(String objectId, MediaInfoDto mediaInfoDto) {
        this.objectId = objectId;
        this.videoCodec = mediaInfoDto.getVideoCodec();
        this.vbitRate = mediaInfoDto.getVBitrate();
        this.audioCodec = mediaInfoDto.getAudioCodec();
        this.abitRate = mediaInfoDto.getABitrate();
        this.formatName = mediaInfoDto.getFormatName();
        this.width = mediaInfoDto.getWidth();
        this.height = mediaInfoDto.getHeight();
        this.duration = mediaInfoDto.getDuration();
    }
}
