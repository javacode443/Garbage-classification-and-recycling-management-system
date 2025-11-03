package com.entity.view;

import com.entity.LajizhandianEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.utils.EncryptUtil;
 

/**
 * 垃圾站点
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2024-04-12 11:50:11
 */
@TableName("lajizhandian")
public class LajizhandianView  extends LajizhandianEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public LajizhandianView(){
	}
 
 	public LajizhandianView(LajizhandianEntity lajizhandianEntity){
 	try {
			BeanUtils.copyProperties(this, lajizhandianEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
