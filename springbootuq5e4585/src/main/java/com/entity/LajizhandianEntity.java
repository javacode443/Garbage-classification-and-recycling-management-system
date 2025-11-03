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
 * 垃圾站点
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2024-04-12 11:50:11
 */
@TableName("lajizhandian")
public class LajizhandianEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public LajizhandianEntity() {
		
	}
	
	public LajizhandianEntity(T t) {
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
	 * 站点名称
	 */
					
	private String zhandianmingcheng;
	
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
