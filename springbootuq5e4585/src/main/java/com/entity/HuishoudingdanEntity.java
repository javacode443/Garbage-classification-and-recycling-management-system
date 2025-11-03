package com.entity;

import com.baomidou.mybatisplus.annotations.TableId;
import com.baomidou.mybatisplus.annotations.TableName;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.lang.reflect.InvocationTargetException;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.beanutils.BeanUtils;
import com.baomidou.mybatisplus.annotations.TableField;
import com.baomidou.mybatisplus.enums.FieldFill;
import com.baomidou.mybatisplus.enums.IdType;


/**
 * 回收订单
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2024-04-12 11:50:11
 */
@TableName("huishoudingdan")
public class HuishoudingdanEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public HuishoudingdanEntity() {
		
	}
	
	public HuishoudingdanEntity(T t) {
		try {
			BeanUtils.copyProperties(this, t);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	/**
	 * 主键id
	 */
    @TableId(type = IdType.AUTO)
    private Long id;
	/**
	 * 垃圾分类
	 */
					
	private String lajifenlei;
	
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
				
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd")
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
	
	
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date addtime;

	public Date getAddtime() {
		return addtime;
	}
	public void setAddtime(Date addtime) {
		this.addtime = addtime;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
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
