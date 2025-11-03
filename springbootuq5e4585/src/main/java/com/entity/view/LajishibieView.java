package com.entity.view;

import com.entity.LajishibieEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.utils.EncryptUtil;
 

/**
 * 垃圾识别
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2024-04-12 11:50:11
 */
@TableName("lajishibie")
public class LajishibieView  extends LajishibieEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public LajishibieView(){
	}
 
 	public LajishibieView(LajishibieEntity lajishibieEntity){
 	try {
			BeanUtils.copyProperties(this, lajishibieEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
