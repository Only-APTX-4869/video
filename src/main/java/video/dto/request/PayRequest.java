package video.dto.request;

/**
 * @Description:TODO
 * @Author:Administrator
 * @Create 2025/6/24
 */

import lombok.Data;

@Data
public class PayRequest {

    private String outTradeNo;  // 商户订单号
    private String totalAmount; // 订单金额
    private String subject;     // 订单标题
    private String body;        // 订单描述
}