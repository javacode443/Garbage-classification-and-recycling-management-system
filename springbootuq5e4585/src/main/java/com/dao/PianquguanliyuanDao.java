package com.dao;

import com.entity.PianquguanliyuanEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.PianquguanliyuanVO;
import com.entity.view.PianquguanliyuanView;


/**
 * 片区管理员
 * 
 * @author 
 * @email 
 * @date 2024-04-12 11:50:10
 */
public interface PianquguanliyuanDao extends BaseMapper<PianquguanliyuanEntity> {
	
	List<PianquguanliyuanVO> selectListVO(@Param("ew") Wrapper<PianquguanliyuanEntity> wrapper);
	
	PianquguanliyuanVO selectVO(@Param("ew") Wrapper<PianquguanliyuanEntity> wrapper);
	
	List<PianquguanliyuanView> selectListView(@Param("ew") Wrapper<PianquguanliyuanEntity> wrapper);

	List<PianquguanliyuanView> selectListView(Pagination page,@Param("ew") Wrapper<PianquguanliyuanEntity> wrapper);

	
	PianquguanliyuanView selectView(@Param("ew") Wrapper<PianquguanliyuanEntity> wrapper);
	

}
