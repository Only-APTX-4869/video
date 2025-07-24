package video.config;

/**
 * @Description:支付宝配置类
 * @Author:Administrator
 * @Create 2025/6/24
 */

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Data
@Configuration
@ConfigurationProperties(prefix = "alipay")
public class AlipayConfig {
    // 应用ID
    private String appId;

    // 商户私钥
    private String appPrivateKey;

    // 支付宝公钥
    private String alipayPublicKey;

    // 服务器异步通知页面路径
    private String notifyUrl;

    // 页面跳转同步通知页面路径
    private String returnUrl;

    // 签名方式
    private String signType = "RSA2";

    // 字符编码格式
    private String charset = "utf-8";

    // 支付宝网关
    // 企业    private String gatewayUrl = "https://openapi.alipay.com/gateway.do";
    private String gatewayUrl = "https://openapi-sandbox.dl.alipaydev.com/gateway.do";// 沙盒
    // 日志路径
    private String logPath = "/tmp";
}