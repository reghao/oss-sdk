package cn.reghao.oss.sdk.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * @author reghao
 * @date 2026-08-07 20:32:53
 */
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class UploadRequestDto {
    @NotBlank(message = "存储桶名字不能为空")
    @Size(min = 3, max = 32, message = "存储桶名字长度必须在 3 ~ 32 个字符之间")
    @Pattern(
            regexp = "^[a-zA-Z0-9_]{3,32}$",
            message = "存储桶名字在 3 ~ 32 个字符之间, 且必须是大小写字母, 数字, 或下划线"
    )
    private String bucketName;
    private String pid;
    private String channelPrefix;
    @Size(max = 20, message = "bizUser 长度不超过 20 个字符")
    private String bizUser;
}
