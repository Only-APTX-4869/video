package video.entity;

import java.math.BigDecimal;
import com.baomidou.mybatisplus.annotation.IdType;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.TableId;
import java.io.Serializable;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 
 * </p>
 *
 * @author czh
 * @since 2025-07-13
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Schema(description="UserAmount对象")
public class UserAmount implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @Schema(description = "用户名")
    private String name;

    @Schema(description = "花费金额")
    private BigDecimal amount;

    @Schema(description = "时间")
    private LocalDateTime createAt;

    @Schema(description = "状态0正常 1删除")
    private Integer status;


}
