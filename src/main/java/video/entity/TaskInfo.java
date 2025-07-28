package video.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModel;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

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
@TableName("t_task_info")
@ApiModel(value = "TaskInfo对象", description = "")
public class TaskInfo implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    @TableField("fangan_id")
    private Integer fanganId;

    @TableField("regulation_score")
    private Integer regulationScore;
}
