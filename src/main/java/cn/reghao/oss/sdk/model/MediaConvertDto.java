package cn.reghao.oss.sdk.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;

import java.io.Serializable;

/**
 * @author reghao
 * @date 2026-12-16 10:25:12
 */
@AllArgsConstructor
@Getter
public class MediaConvertDto implements Serializable {
    private static final long serialVersionUID = 1L;

    private String objectId;
    private String callbackUrl;
}
