package cn.reghao.oss.sdk.model.constant;

import java.util.HashMap;
import java.util.Map;

/**
 * @author reghao
 * @date 2026-04-29 14:35:46
 */
public enum UploadType {
    PutSingle(1, "PUT 单文件上传"),
    PostSingle(2, "POST 单文件上传"),
    MultiPart(3, "分片上传");

    private final int code;
    private final String desc;
    private static final Map<Integer, UploadType> map = new HashMap<>();
    static {
        for (UploadType uploadStatus : UploadType.values()) {
            map.put(uploadStatus.code, uploadStatus);
        }
    }

    UploadType(Integer code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public String getName() {
        return this.name();
    }

    /**
     * 提供给 @ValidEnum 调用
     *
     * @param
     * @return
     * @date 2023-10-11 14:44:42
     */
    public int getValue() {
        return this.code;
    }

    public Integer getCode() {
        return code;
    }

    public String getDesc() {
        return desc;
    }

    public static UploadType getByCode(int code) {
        return map.get(code);
    }
}
