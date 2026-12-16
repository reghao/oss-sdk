package cn.reghao.oss.sdk.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

/**
 * @author reghao
 * @date 2026-12-16 10:25:12
 */
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
public class MediaConvertDto implements Serializable {
    private static final long serialVersionUID = 1L;

    private String objectId;
    private String callbackUrl;
}
