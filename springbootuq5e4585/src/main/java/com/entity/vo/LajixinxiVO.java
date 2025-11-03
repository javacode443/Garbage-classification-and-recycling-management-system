package com.entity.vo;

import com.entity.LajixinxiEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

/**
 * 垃圾信息
 * @author 
 * @email 
 * @date 2024-04-12 11:50:10
 */
public class LajixinxiVO  implements Serializable {
	private static final long serialVersionUID = 1L;

	 			
	/**
	 * 垃圾分类
	 */
	
	private String lajifenlei;
		
	/**
	 * 识别方法
	 */
	
	private String shibiefangfa;
		
	/**
	 * 处理方式
	 */
	
	private String chulifangshi;
		
	/**
	 * 垃圾描述
	 */
	
	private String lajimiaoshu;
		
	/**
	 * 垃圾图片
	 */
	
	private String lajitupian;
				
	
	/**
	 * 设置：垃圾分类
	 */
	 
	public void setLajifenlei(String lajifenlei) {
		this.lajifenlei = lajifenlei;
	}
	
	/**
	 * 获取：垃圾分类
	 */
	public String getLajifenlei() {
		return lajifenlei;
	}
				
	
	/**
	 * 设置：识别方法
	 */
	 
	public void setShibiefangfa(String shibiefangfa) {
		this.shibiefangfa = shibiefangfa;
	}
	
	/**
	 * 获取：识别方法
	 */
	public String getShibiefangfa() {
		return shibiefangfa;
	}
				
	
	/**
	 * 设置：处理方式
	 */
	 
	public void setChulifangshi(String chulifangshi) {
		this.chulifangshi = chulifangshi;
	}
	
	/**
	 * 获取：处理方式
	 */
	public String getChulifangshi() {
		return chulifangshi;
	}
				
	
	/**
	 * 设置：垃圾描述
	 */
	 
	public void setLajimiaoshu(String lajimiaoshu) {
		this.lajimiaoshu = lajimiaoshu;
	}
	
	/**
	 * 获取：垃圾描述
	 */
	public String getLajimiaoshu() {
		return lajimiaoshu;
	}
				
	
	/**
	 * 设置：垃圾图片
	 */
	 
	public void setLajitupian(String lajitupian) {
		this.lajitupian = lajitupian;
	}
	
	/**
	 * 获取：垃圾图片
	 */
	public String getLajitupian() {
		return lajitupian;
	}
			
}
