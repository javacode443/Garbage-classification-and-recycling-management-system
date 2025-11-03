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
 * 回收预约
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2024-04-12 11:50:11
 */
@TableName("huishouyuyue")
public class HuishouyuyueEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public HuishouyuyueEntity() {
		
	}
	
	public HuishouyuyueEntity(T t) {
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
	 * 预约时间
	 */
				
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd")
	@DateTimeFormat 		
	private Date yuyueshijian;
	
	/**
	 * 预约地址
	 */
					
	private String yuyuedizhi;
	
	/**
	 * 管理员工号
	 */
					
	private String guanliyuangonghao;
	
	/**
	 * 站点名称
	 */
					
	private String zhandianmingcheng;
	
	/**
	 * 用户账号
	 */
					
	private String yonghuzhanghao;
	
	/**
	 * 用户姓名
	 */
					
	private String yonghuxingming;
	
	/**
	 * 是否审核
	 */
					
	private String sfsh;
	
	/**
	 * 审核回复
	 */
					
	private String shhf;
	
	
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
	 * 设置：预约时间
	 */
	public void setYuyueshijian(Date yuyueshijian) {
		this.yuyueshijian = yuyueshijian;
	}
	/**
	 * 获取：预约时间
	 */
	public Date getYuyueshijian() {
		return yuyueshijian;
	}
	/**
	 * 设置：预约地址
	 */
	public void setYuyuedizhi(String yuyuedizhi) {
		this.yuyuedizhi = yuyuedizhi;
	}
	/**
	 * 获取：预约地址
	 */
	public String getYuyuedizhi() {
		return yuyuedizhi;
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
	 * 设置：是否审核
	 */
	public void setSfsh(String sfsh) {
		this.sfsh = sfsh;
	}
	/**
	 * 获取：是否审核
	 */
	public String getSfsh() {
		return sfsh;
	}
	/**
	 * 设置：审核回复
	 */
	public void setShhf(String shhf) {
		this.shhf = shhf;
	}
	/**
	 * 获取：审核回复
	 */
	public String getShhf() {
		return shhf;
	}

}
