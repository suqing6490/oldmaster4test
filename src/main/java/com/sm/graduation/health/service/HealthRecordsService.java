package com.sm.graduation.health.service;

import com.sm.graduation.health.pojo.HealthRecords;
import com.sm.graduation.health.dao.HealthRecordsMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class HealthRecordsService {

    @Autowired
    private HealthRecordsMapper healthRecordsMapper;

    public List<HealthRecords> listAll(Map map) {
        List<HealthRecords> healthRecords = healthRecordsMapper.listAll(map);
        for (HealthRecords record : healthRecords) {
            setBML(record);
            setBloodSevlBySugar(record);
            setBloodPevlByPressure(record);
            setHeartEvlByHeart(record);
            setAlleEvlByAlle(record);
            setSmokeEvlBySmoke(record);
        }
        return healthRecords;
    }

    public HealthRecords getById(Long id) {
        return healthRecordsMapper.getById(id);
    }

    public HealthRecords older_dorm(String olderName) {
        return healthRecordsMapper.older_dorm(olderName);
    }

    private void setBloodSevlBySugar(HealthRecords healthRecords) {
        if (healthRecords.getBloodSugar() != null) {
            if (healthRecords.getBloodSugar() > 8) {
                healthRecords.setBlood_sevl("高血糖，控主食量，选低升糖食物，少食多餐；多运动；监测血糖，遵医嘱用药；出现多饮多食或乏力及时就医，防并发症。");
            } else if (healthRecords.getBloodSugar() < 5) {
                healthRecords.setBlood_sevl("低血糖，规律进餐，随身带糖果饼干；少食多餐，睡前可吃点心；监测血糖，出现心慌手抖及时补糖；频繁发作需就医，排查病因调整用药。");
            } else {
                healthRecords.setBlood_sevl("血糖正常，均衡饮食，控精制糖，多蔬果；多运动；规律作息，避免熬夜；定期测血糖，关注血脂血压，每年体检防糖尿病。");
            }
        } else {
            healthRecords.setBlood_sevl(null);
        }
    }

    // 在 insert 和 update 方法中调用
    public int insert(HealthRecords record) {
        setBML(record);
        setBloodSevlBySugar(record);
        setBloodPevlByPressure(record);
        setHeartEvlByHeart(record);
        setAlleEvlByAlle(record);
        setSmokeEvlBySmoke(record);
        return healthRecordsMapper.insert(record);
    }

    public int update(HealthRecords healthRecords) {
        setBML(healthRecords);
        setHeartEvlByHeart(healthRecords);
        setBloodSevlBySugar(healthRecords);
        setBloodPevlByPressure(healthRecords);
        setAlleEvlByAlle(healthRecords);
        setSmokeEvlBySmoke(healthRecords);
        return healthRecordsMapper.update(healthRecords);
    }

    private void setBloodPevlByPressure(HealthRecords healthRecords) {
        Double bp = healthRecords.getBloodPressure();
        if (bp != null) {
            if (bp > 90) {
                healthRecords.setBlood_pevl("高血压,建议低盐饮食，多蔬果；多中等强度运动；遵医嘱服药，勿擅自停药；每日测血压；出现头痛、胸闷等及时就医。");
            } else if (bp < 70) {
                healthRecords.setBlood_pevl("低血压，适当增盐高蛋白饮食；多饮水；头晕时平躺抬下肢，频繁发作或伴胸痛等需就医。");
            } else {
                healthRecords.setBlood_pevl("血压正常，为预防建议低盐低脂饮食，多吃蔬果补钙钾，多快走；控体重；规律作息；定期测血压，每年体检。");
            }
        } else {
            healthRecords.setBlood_pevl("未知");
        }
    }
    private void setHeartEvlByHeart(HealthRecords healthRecords) {
        Double bp = healthRecords.getHeartRate();
        if (bp != null) {
            if (bp > 100) {
                healthRecords.setHeart_evl("心率过快，请关注心脑血管问题，避免剧烈运动、情绪激动；遵医嘱用药，监测心率，发作时静坐深呼吸。");
            } else if (bp < 60) {
                healthRecords.setHeart_evl("心率过低，建议定期查心电图；出现头晕、黑矇及时就医；遵医嘱治疗，勿随意用药，必要时安装起搏器。");
            } else {
                healthRecords.setHeart_evl("心率正常，建议不要熬夜与情绪波动；适度运动；低盐低脂饮食；定期测心率，每年体检。");
            }
        } else {
            healthRecords.setHeart_evl("未知");
        }
    }

    private void setAlleEvlByAlle(HealthRecords healthRecords) {
        String bp = healthRecords.getAllergy();
        if (!"无".equals(bp)) {
            healthRecords.setAlle_evl("对" + healthRecords.getAllergy() + "过敏，请勿食用或接触，误食后出现不良反应请及时就医" + healthRecords.getAllergy());
        } else {
            healthRecords.setAlle_evl("暂时无过敏源，有类似反应及时就医，以后检查出后及时更新");
        }
    }
    private void setSmokeEvlBySmoke(HealthRecords healthRecords) {
        String bp = healthRecords.getSmoke();
        Double bp1 = healthRecords.getBloodPressure();;
        if (!"是".equals(bp)) {
            if(bp1>100){
                healthRecords.setSmoke_evl("血压过高，吸烟可能导致心脑血管疾病，尽早戒烟，多吃蔬果补充维生素；出现咳嗽、胸闷及时就医，逐步控烟或借助药物辅助戒烟。");}
            else{
                healthRecords.setSmoke_evl("尽早戒烟，减少二手烟暴露；多吃蔬果补充维生素，定期查肺功能、心血管指标；出现咳嗽、胸闷及时就医。");
            }
        } else {
            healthRecords.setSmoke_evl("远离二手烟环境，劝阻家人戒烟；宣传吸烟危害，保持室内通风；若接触烟雾后咳嗽、不适，及时检查呼吸道，维护自身健康。");
        }
    }

    private void setBML(HealthRecords healthRecords) {
        Double bp = healthRecords.getHeight()/100;
        Double bp1 = healthRecords.getWeight();
        Double bp2 = bp1/(bp*bp);
        if (bp2<18.5) {
            healthRecords.setBmi("体重过低,建议增加鸡蛋、牛奶等优质蛋白，加餐坚果、酸奶，适度抗阻运动，排查疾病导致的体重下降。");
        } else {
            if (bp2<24){
                healthRecords.setBmi("体重正常，保持全谷物、瘦肉饮食，每日每公斤体重摄入 1.0~1.2g 蛋白质，每周 150 分钟有氧运动搭配力量训练。");
            }else {
                if (bp2<28){
                    healthRecords.setBmi("体重超重，控制精米白面，用杂粮替代，多吃绿叶菜，每月减重 0.5~1kg，选择游泳等关节友好型运动。");
                }
                else {
                    healthRecords.setBmi("体重肥胖，限制油炸食品，采用地中海饮食，细嚼慢咽，在医生指导下运动，必要时结合医疗干预减重。");
                }
            }
        }
    }
    public int delete(Integer id) {
        return healthRecordsMapper.delete(id);
    }

}
