package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.LajizhandianEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.LajizhandianVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.LajizhandianView;


/**
 * 垃圾站点
 *
 * @author 
 * @email 
 * @date 2024-04-12 11:50:11
 */
public interface LajizhandianService extends IService<LajizhandianEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<LajizhandianVO> selectListVO(Wrapper<LajizhandianEntity> wrapper);
   	
   	LajizhandianVO selectVO(@Param("ew") Wrapper<LajizhandianEntity> wrapper);
   	
   	List<LajizhandianView> selectListView(Wrapper<LajizhandianEntity> wrapper);
   	
   	LajizhandianView selectView(@Param("ew") Wrapper<LajizhandianEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<LajizhandianEntity> wrapper);

   	

}

