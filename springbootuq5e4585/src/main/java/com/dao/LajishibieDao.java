package com.dao;

import com.entity.LajishibieEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.LajishibieVO;
import com.entity.view.LajishibieView;


/**
 * 垃圾识别
 * 
 * @author 
 * @email 
 * @date 2024-04-12 11:50:11
 */
public interface LajishibieDao extends BaseMapper<LajishibieEntity> {
	
	List<LajishibieVO> selectListVO(@Param("ew") Wrapper<LajishibieEntity> wrapper);
	
	LajishibieVO selectVO(@Param("ew") Wrapper<LajishibieEntity> wrapper);
	
	List<LajishibieView> selectListView(@Param("ew") Wrapper<LajishibieEntity> wrapper);

	List<LajishibieView> selectListView(Pagination page,@Param("ew") Wrapper<LajishibieEntity> wrapper);

	
	LajishibieView selectView(@Param("ew") Wrapper<LajishibieEntity> wrapper);
	

}
