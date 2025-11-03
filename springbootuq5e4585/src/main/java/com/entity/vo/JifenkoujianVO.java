package com.entity.vo;

import com.entity.JifenkoujianEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

/**
 * 积分扣减
 * @author 
 * @email 
 * @date 2024-04-12 11:50:11
 */
public class JifenkoujianVO  implements Serializable {
	private static final long serialVersionUID = 1L;

	 			
	/**
	 * 用户姓名
	 */
	
	private String yonghuxingming;
		
	/**
	 * 头像
	 */
	
	private String touxiang;
		
	/**
	 * 扣减积分
	 */
	
	private Integer jifen;
		
	/**
	 * 扣减时间
	 */
		
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 
	private Date koujianshijian;
		
	/**
	 * 扣减备注
	 */
	
	private String koujianbeizhu;
		
	/**
	 * 管理员工号
	 */
	
	private String guanliyuangonghao;
				
	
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
	 * 设置：头像
	 */
	 
	public void setTouxiang(String touxiang) {
		this.touxiang = touxiang;
	}
	
	/**
	 * 获取：头像
	 */
	public String getTouxiang() {
		return touxiang;
	}
				
	
	/**
	 * 设置：扣减积分
	 */
	 
	public void setJifen(Integer jifen) {
		this.jifen = jifen;
	}
	
	/**
	 * 获取：扣减积分
	 */
	public Integer getJifen() {
		return jifen;
	}
				
	
	/**
	 * 设置：扣减时间
	 */
	 
	public void setKoujianshijian(Date koujianshijian) {
		this.koujianshijian = koujianshijian;
	}
	
	/**
	 * 获取：扣减时间
	 */
	public Date getKoujianshijian() {
		return koujianshijian;
	}
				
	
	/**
	 * 设置：扣减备注
	 */
	 
	public void setKoujianbeizhu(String koujianbeizhu) {
		this.koujianbeizhu = koujianbeizhu;
	}
	
	/**
	 * 获取：扣减备注
	 */
	public String getKoujianbeizhu() {
		return koujianbeizhu;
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
