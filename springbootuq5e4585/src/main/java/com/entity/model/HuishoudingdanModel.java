package com.entity.model;

import com.entity.HuishoudingdanEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

/**
 * 回收订单
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2024-04-12 11:50:11
 */
public class HuishoudingdanModel  implements Serializable {
	private static final long serialVersionUID = 1L;

	 			
	/**
	 * 垃圾图片
	 */
	
	private String lajitupian;
		
	/**
	 * 回收单价/G
	 */
	
	private Double huishoudanjia;
		
	/**
	 * 重量/G
	 */
	
	private Double huishouzhongliang;
		
	/**
	 * 应付价格
	 */
	
	private Double yingfujiage;
		
	/**
	 * 回收时间
	 */
		
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 
	private Date huishoushijian;
		
	/**
	 * 用户账号
	 */
	
	private String yonghuzhanghao;
		
	/**
	 * 用户姓名
	 */
	
	private String yonghuxingming;
		
	/**
	 * 管理员工号
	 */
	
	private String guanliyuangonghao;
		
	/**
	 * 站点名称
	 */
	
	private String zhandianmingcheng;
		
	/**
	 * 是否支付
	 */
	
	private String ispay;
				
	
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
	 * 设置：重量/G
	 */
	 
	public void setHuishouzhongliang(Double huishouzhongliang) {
		this.huishouzhongliang = huishouzhongliang;
	}
	
	/**
	 * 获取：重量/G
	 */
	public Double getHuishouzhongliang() {
		return huishouzhongliang;
	}
				
	
	/**
	 * 设置：应付价格
	 */
	 
	public void setYingfujiage(Double yingfujiage) {
		this.yingfujiage = yingfujiage;
	}
	
	/**
	 * 获取：应付价格
	 */
	public Double getYingfujiage() {
		return yingfujiage;
	}
				
	
	/**
	 * 设置：回收时间
	 */
	 
	public void setHuishoushijian(Date huishoushijian) {
		this.huishoushijian = huishoushijian;
	}
	
	/**
	 * 获取：回收时间
	 */
	public Date getHuishoushijian() {
		return huishoushijian;
	}
				
	
	/**
	 * 设置：用户账号
	 */
	 
	public void setYonghuzhanghao(String yonghuzhanghao) {
		this.yonghuzhanghao = yonghuzhanghao;
	}
	
	/**
	 * 获取：用户账号
	 */
	public String getYonghuzhanghao() {
		return yonghuzhanghao;
	}
				
	
	/**
	 * 设置：用户姓名
	 */
	 
	public void setYonghuxingming(String yonghuxingming) {
		this.yonghuxingming = yonghuxingming;
	}
	
	/**
	 * 获取：用户姓名
	 */
	public String getYonghuxingming() {
		return yonghuxingming;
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
				
	
	/**
	 * 设置：站点名称
	 */
	 
	public void setZhandianmingcheng(String zhandianmingcheng) {
		this.zhandianmingcheng = zhandianmingcheng;
	}
	
	/**
	 * 获取：站点名称
	 */
	public String getZhandianmingcheng() {
		return zhandianmingcheng;
	}
				
	
	/**
	 * 设置：是否支付
	 */
	 
	public void setIspay(String ispay) {
		this.ispay = ispay;
	}
	
	/**
	 * 获取：是否支付
	 */
	public String getIspay() {
		return ispay;
	}
			
}
