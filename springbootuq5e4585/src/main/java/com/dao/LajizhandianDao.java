package com.dao;

import com.entity.LajizhandianEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.LajizhandianVO;
import com.entity.view.LajizhandianView;


/**
 * 垃圾站点
 * 
 * @author 
 * @email 
 * @date 2024-04-12 11:50:11
 */
public interface LajizhandianDao extends BaseMapper<LajizhandianEntity> {
	
	List<LajizhandianVO> selectListVO(@Param("ew") Wrapper<LajizhandianEntity> wrapper);
	
	LajizhandianVO selectVO(@Param("ew") Wrapper<LajizhandianEntity> wrapper);
	
	List<LajizhandianView> selectListView(@Param("ew") Wrapper<LajizhandianEntity> wrapper);

	List<LajizhandianView> selectListView(Pagination page,@Param("ew") Wrapper<LajizhandianEntity> wrapper);

	
	LajizhandianView selectView(@Param("ew") Wrapper<LajizhandianEntity> wrapper);
	

}
