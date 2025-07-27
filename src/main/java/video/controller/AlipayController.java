package video.controller;

/**
 * @Description:控制器类
 * @Author:Administrator
 * @Create 2025/6/24
 */

import com.alipay.api.AlipayApiException;
import com.alipay.api.internal.util.AlipaySignature;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import video.config.AlipayConfig;
import video.dto.request.PayRequest;
import video.service.AlipayService;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Slf4j
@Controller
@RequestMapping("/alipay")
public class AlipayController {

    private final AlipayService alipayService;

    private final AlipayConfig alipayConfig;

    public AlipayController(AlipayService alipayService, AlipayConfig alipayConfig) {
        this.alipayService = alipayService;
        this.alipayConfig = alipayConfig;
    }

    /**
     * 扫码支付页面
     */
    @GetMapping("/page")
    public String page() {
        return "pay";
    }

    /**
     * 发起扫码支付
     */
    @PostMapping("/precreate")
    public String precreate(PayRequest payRequest, Model model) {
        try {
            // 生成商户订单号(实际项目中应该从业务系统获取)
            if (payRequest.getOutTradeNo() == null) {
                payRequest.setOutTradeNo(UUID.randomUUID().toString().replace("-", ""));
            }

            // 调用支付宝预下单接口
            String qrCode = alipayService.precreate(payRequest);

            // 将二维码内容传递给前端
            model.addAttribute("qrCode", qrCode);
            model.addAttribute("outTradeNo", payRequest.getOutTradeNo());
            return "pay";

        } catch (Exception e) {
            log.error("支付宝预下单异常", e);
            model.addAttribute("errorMsg", e.getMessage());
            return "error";
        }
    }

    /**
     * 支付宝异步通知
     */
    @PostMapping("/notify")
    @ResponseBody
    public String notify(HttpServletRequest request) {
        Map<String, String> params = new HashMap<>();
        Map<String, String[]> requestParams = request.getParameterMap();

        for (String name : requestParams.keySet()) {
            String[] values = requestParams.get(name);
            String valueStr = "";
            for (int i = 0; i < values.length; i++) {
                valueStr = (i == values.length - 1) ? valueStr + values[i]
                        : valueStr + values[i] + ",";
            }
            params.put(name, valueStr);
        }

        try {
            boolean signVerified = AlipaySignature.rsaCheckV1(
                    params,
                    alipayConfig.getAlipayPublicKey(),
                    alipayConfig.getCharset(),
                    alipayConfig.getSignType());

            if (signVerified) {
                // 验签成功，处理业务逻辑

                // 商户订单号
                String outTradeNo = params.get("out_trade_no");

                // 支付宝交易号
                String tradeNo = params.get("trade_no");

                // 交易状态
                String tradeStatus = params.get("trade_status");

                if ("TRADE_SUCCESS".equals(tradeStatus) || "TRADE_FINISHED".equals(tradeStatus)) {
                    // TODO: 更新订单状态为已支付
                    log.info("订单支付成功，订单号: {}", outTradeNo);
                    return "success";
                }
            } else {
                log.error("支付宝异步通知验签失败");
                return "failure";
            }
        } catch (AlipayApiException e) {
            log.error("支付宝异步通知处理异常", e);
            return "failure";
        }

        return "failure";
    }
}