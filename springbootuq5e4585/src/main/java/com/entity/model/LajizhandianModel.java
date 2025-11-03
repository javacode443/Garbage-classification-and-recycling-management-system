package com.entity.model;

import com.entity.LajizhandianEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

/**
 * 垃圾站点
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2024-04-12 11:50:11
 */
public class LajizhandianModel  implements Serializable {
	private static final long serialVersionUID = 1L;

	 			
	/**
	 * 所属片区
	 */
	
	private String suoshupianqu;
		
	/**
	 * 垃圾分类
	 */
	
	private String lajifenlei;
		
	/**
	 * 回收单价/G
	 */
	
	private Double huishoudanjia;
		
	/**
	 * 站点介绍
	 */
	
	private String zhandianjieshao;
		
	/**
	 * 站点图片
	 */
	
	private String zhandiantupian;
		
	/**
	 * 管理员工号
	 */
	
	private String guanliyuangonghao;
				
	
	/**
	 * 设置：所属片区
	 */
	 
	public void setSuoshupianqu(String suoshupianqu) {
		this.suoshupianqu = suoshupianqu;
	}
	
	/**
	 * 获取：所属片区
	 */
	public String getSuoshupianqu() {
		return suoshupianqu;
	}
				
	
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
	 * 设置：回收单价/G
	 */
	 
	public void setHuishoudanjia(Double huishoudanjia) {
		this.huishoudanjia = huishoudanjia;
	}
	
	/**
	 * 获取：回收单价/G
	 */
	public Double getHuishoudanjia() {
		return huishoudanjia;
	}
				
	
	/**
	 * 设置：站点介绍
	 */
	 
	public void setZhandianjieshao(String zhandianjieshao) {
		this.zhandianjieshao = zhandianjieshao;
	}
	
	/**
	 * 获取：站点介绍
	 */
	public String getZhandianjieshao() {
		return zhandianjieshao;
	}
				
	
	/**
	 * 设置：站点图片
	 */
	 
	public void setZhandiantupian(String zhandiantupian) {
		this.zhandiantupian = zhandiantupian;
	}
	
	/**
	 * 获取：站点图片
	 */
	public String getZhandiantupian() {
		return zhandiantupian;
	}
				
	
	/**
	 * 设置：管理员工号
	 */
	 
	public void setGuanliyuangonghao(String guanliyuangonghao) {
		this.guanliyuangonghao = guanliyuangonghao;
	}
	
	/**
	 * 获取：管理员工号
	 */
	public String getGuanliyuangonghao() {
		return guanliyuangonghao;
	}
			
}
