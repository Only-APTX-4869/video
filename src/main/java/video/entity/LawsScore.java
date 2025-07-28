package video.entity;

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
@TableName("t_laws_score")
@ApiModel(value = "LawsScore对象", description = "")
public class LawsScore implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId("fangan_id")
    private Integer fanganId;

    @TableField("regulation_score")
    private BigDecimal regulationScore;

    @TableField("ai_weight")
    private BigDecimal aiWeight;

    @TableField("manual_score")
    private BigDecimal manualScore;

    @TableField("manual_weight")
    private BigDecimal manualWeight;

    @TableField("totalScore")
    private BigDecimal totalScore;
}
