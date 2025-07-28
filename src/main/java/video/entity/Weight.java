package video.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModel;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * <p>
 *
 * </p>
 *
 * @author czh
 * @since 2025-10-01
 */
@Getter
@Setter
@TableName("t_weight")
@ApiModel(value = "Weight对象", description = "")
public class Weight implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    @TableField("weight_name")
    private String weightName;

    @TableField("ai_weight")
    private BigDecimal aiWeight;

    @TableField("manual_weight")
    private BigDecimal manualWeight;
}
