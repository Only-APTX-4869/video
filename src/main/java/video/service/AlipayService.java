package video.service;

/**
 * @Description:支付宝服务类
 * @Author:Administrator
 * @Create 2025/6/24
 */

import com.alipay.api.AlipayApiException;
import com.alipay.api.AlipayClient;
import com.alipay.api.DefaultAlipayClient;
import com.alipay.api.domain.AlipayTradePrecreateModel;
import com.alipay.api.request.AlipayTradePrecreateRequest;
import com.alipay.api.response.AlipayTradePrecreateResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import video.config.AlipayConfig;
import video.dto.request.PayRequest;

@Slf4j
@Service
public class AlipayService {

    private final AlipayConfig alipayConfig;
    private final AlipayClient alipayClient;

    public AlipayService(AlipayConfig alipayConfig) {
        this.alipayConfig = alipayConfig;
        this.alipayClient = new DefaultAlipayClient(
                alipayConfig.getGatewayUrl(),
                alipayConfig.getAppId(),
                alipayConfig.getAppPrivateKey(),
                "json",
                alipayConfig.getCharset(),
                alipayConfig.getAlipayPublicKey(),
                alipayConfig.getSignType()
        );
    }

    /**
     * 扫码支付
     *
     * @param payRequest 支付请求参数
     * @return 支付二维码内容
     */
    public String precreate(PayRequest payRequest) throws AlipayApiException {
        AlipayTradePrecreateRequest request = new AlipayTradePrecreateRequest();

        // 设置异步通知和同步跳转地址
        request.setNotifyUrl(alipayConfig.getNotifyUrl());
        request.setReturnUrl(alipayConfig.getReturnUrl());

        // 设置业务参数
        AlipayTradePrecreateModel model = new AlipayTradePrecreateModel();
        model.setOutTradeNo(payRequest.getOutTradeNo());
        model.setTotalAmount(payRequest.getTotalAmount());
        model.setSubject(payRequest.getSubject());
        model.setBody(payRequest.getBody());

        request.setBizModel(model);

        // 发起请求
        AlipayTradePrecreateResponse response = alipayClient.execute(request);

        if (response.isSuccess()) {
            log.info("支付宝预下单成功: {}", response.getBody());
            return response.getQrCode();
        } else {
            log.error("支付宝预下单失败: {}", response.getSubMsg());
            throw new RuntimeException("支付宝预下单失败: " + response.getSubMsg());
        }
    }
}
