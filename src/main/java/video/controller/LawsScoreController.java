package video.controller;

import jakarta.annotation.Resource;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import video.entity.LawsScore;
import video.entity.Weight;
import video.service.WeightService;
import video.service.impl.LawsScoreServiceImpl;

import java.math.BigDecimal;
import java.util.Optional;

/**
 * <p>
 * 前端控制器
 * </p>
 *
 * @author czh
 * @since 2025-10-01
 */
@Controller
@RequestMapping("/lawsScore")
public class LawsScoreController {


    @Resource
    private LawsScoreServiceImpl lawsScoreService;

    @Resource
    private WeightService weightService;


    /**
     * 条令人工打分
     */
    public void setRegulationManualScore(@RequestParam BigDecimal aiScore, @RequestParam BigDecimal regulationManualScore) {

        Optional<Weight> weight = weightService.list().stream().filter(w -> "条令".equals(w.getWeightName())).findFirst();
        BigDecimal aiWeight = weight.get().getAiWeight();
        BigDecimal manualWeight = weight.get().getManualWeight();

        LawsScore lawsScore = new LawsScore();
        lawsScore.setFanganId(1);
        lawsScore.setAiWeight(aiWeight);
        lawsScore.setRegulationScore(aiScore);
        lawsScore.setManualScore(regulationManualScore);
        BigDecimal totalScore = aiScore.multiply(aiWeight).add(regulationManualScore.multiply(manualWeight));
        lawsScore.setTotalScore(totalScore);
        lawsScoreService.save(lawsScore);
    }
}
