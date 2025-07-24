package video.entity;

import java.math.BigDecimal;
import com.baomidou.mybatisplus.annotation.IdType;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.TableId;
import java.io.Serializable;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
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
@ApiModel(value="UserAmount对象", description="")
public class UserAmount implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @ApiModelProperty(value = "用户名")
    private String name;

    @ApiModelProperty(value = "花费金额")
    private BigDecimal amount;

    @ApiModelProperty(value = "时间")
    private LocalDateTime createAt;

    @ApiModelProperty(value = "状态0正常 1删除")
    private Integer status;


}
