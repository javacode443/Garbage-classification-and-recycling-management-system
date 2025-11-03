package com.entity.vo;

import com.entity.LajishibieEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

/**
 * 垃圾识别
 * @author 
 * @email 
 * @date 2024-04-12 11:50:11
 */
public class LajishibieVO  implements Serializable {
	private static final long serialVersionUID = 1L;

	 			
	/**
	 * 垃圾分类
	 */
	
	private String lajifenlei;
		
	/**
	 * 识别图片
	 */
	
	private String shibietupian;
		
	/**
	 * 用户id
	 */
	
	private Long userid;
				
	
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
	 * 设置：识别图片
	 */
	 
	public void setShibietupian(String shibietupian) {
		this.shibietupian = shibietupian;
	}
	
	/**
	 * 获取：识别图片
	 */
	public String getShibietupian() {
		return shibietupian;
	}
				
	
	/**
	 * 设置：用户id
	 */
	 
	public void setUserid(Long userid) {
		this.userid = userid;
	}
	
	/**
	 * 获取：用户id
	 */
	public Long getUserid() {
		return userid;
	}
			
}
