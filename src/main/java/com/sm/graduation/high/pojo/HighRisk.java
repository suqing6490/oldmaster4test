package com.sm.graduation.high.pojo;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class HighRisk {
	/** 档案编号 */
	private Long id;
	/** 姓名 */
	private String name;
	/** 电话 */
	private Long tel;
	/** 病例 */
	private String highCase;
	/** 亲属电话 */
	private Long reTel;
	/** 性别 */
	private String sex;
	/** 出生年月 */
	private String born;
	/** 身高 */
	private Double height;
	/** 体重 */
	private Double weight;
	/** 血型 */
	private String bloodType;
	/** 过敏史 */
	private String allergy;
	/** 心率 */
	private Double heartRate;
	/** 血压 */
	private Double bloodPressure;
	/** 血糖 */
	private Double bloodSugar;
	/** 是否吸烟 */
	private String smoke;
	/** 症状 */
	private String symptoms;
	/** 体温 */
	private String temperature;
	/** 诊断 */
	private String diagnosis;
	/** 建议 */
	private String suggestion;
	/** 备注 */
	private String remark;

}
