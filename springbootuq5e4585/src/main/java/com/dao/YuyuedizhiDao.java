package com.dao;

import com.entity.YuyuedizhiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.YuyuedizhiVO;
import com.entity.view.YuyuedizhiView;


/**
 * 预约地址
 * 
 * @author 
 * @email 
 * @date 2024-04-12 11:50:11
 */
public interface YuyuedizhiDao extends BaseMapper<YuyuedizhiEntity> {
	
	List<YuyuedizhiVO> selectListVO(@Param("ew") Wrapper<YuyuedizhiEntity> wrapper);
	
	YuyuedizhiVO selectVO(@Param("ew") Wrapper<YuyuedizhiEntity> wrapper);
	
	List<YuyuedizhiView> selectListView(@Param("ew") Wrapper<YuyuedizhiEntity> wrapper);

	List<YuyuedizhiView> selectListView(Pagination page,@Param("ew") Wrapper<YuyuedizhiEntity> wrapper);

	
	YuyuedizhiView selectView(@Param("ew") Wrapper<YuyuedizhiEntity> wrapper);
	

}
