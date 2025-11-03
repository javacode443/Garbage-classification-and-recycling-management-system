package com.dao;

import com.entity.JifenkoujianEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.JifenkoujianVO;
import com.entity.view.JifenkoujianView;


/**
 * 积分扣减
 * 
 * @author 
 * @email 
 * @date 2024-04-12 11:50:11
 */
public interface JifenkoujianDao extends BaseMapper<JifenkoujianEntity> {
	
	List<JifenkoujianVO> selectListVO(@Param("ew") Wrapper<JifenkoujianEntity> wrapper);
	
	JifenkoujianVO selectVO(@Param("ew") Wrapper<JifenkoujianEntity> wrapper);
	
	List<JifenkoujianView> selectListView(@Param("ew") Wrapper<JifenkoujianEntity> wrapper);

	List<JifenkoujianView> selectListView(Pagination page,@Param("ew") Wrapper<JifenkoujianEntity> wrapper);

	
	JifenkoujianView selectView(@Param("ew") Wrapper<JifenkoujianEntity> wrapper);
	

}
