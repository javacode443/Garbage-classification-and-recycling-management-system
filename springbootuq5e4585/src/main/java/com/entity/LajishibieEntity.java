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
 * 垃圾识别
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2024-04-12 11:50:11
 */
@TableName("lajishibie")
public class LajishibieEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public LajishibieEntity() {
		
	}
	
	public LajishibieEntity(T t) {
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
	 * 垃圾名称
	 */
					
	private String lajimingcheng;
	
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
	 * 设置：垃圾名称
	 */
	public void setLajimingcheng(String lajimingcheng) {
		this.lajimingcheng = lajimingcheng;
	}
	/**
	 * 获取：垃圾名称
	 */
	public String getLajimingcheng() {
		return lajimingcheng;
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
