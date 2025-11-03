package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.YuyuedizhiEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.YuyuedizhiVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.YuyuedizhiView;


/**
 * 预约地址
 *
 * @author 
 * @email 
 * @date 2024-04-12 11:50:11
 */
public interface YuyuedizhiService extends IService<YuyuedizhiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<YuyuedizhiVO> selectListVO(Wrapper<YuyuedizhiEntity> wrapper);
   	
   	YuyuedizhiVO selectVO(@Param("ew") Wrapper<YuyuedizhiEntity> wrapper);
   	
   	List<YuyuedizhiView> selectListView(Wrapper<YuyuedizhiEntity> wrapper);
   	
   	YuyuedizhiView selectView(@Param("ew") Wrapper<YuyuedizhiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<YuyuedizhiEntity> wrapper);

   	

}

