package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.LajishibieEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.LajishibieVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.LajishibieView;


/**
 * 垃圾识别
 *
 * @author 
 * @email 
 * @date 2024-04-12 11:50:11
 */
public interface LajishibieService extends IService<LajishibieEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<LajishibieVO> selectListVO(Wrapper<LajishibieEntity> wrapper);
   	
   	LajishibieVO selectVO(@Param("ew") Wrapper<LajishibieEntity> wrapper);
   	
   	List<LajishibieView> selectListView(Wrapper<LajishibieEntity> wrapper);
   	
   	LajishibieView selectView(@Param("ew") Wrapper<LajishibieEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<LajishibieEntity> wrapper);

   	

}

