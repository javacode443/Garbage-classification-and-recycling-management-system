package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.PianquguanliyuanEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.PianquguanliyuanVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.PianquguanliyuanView;


/**
 * 片区管理员
 *
 * @author 
 * @email 
 * @date 2024-04-12 11:50:10
 */
public interface PianquguanliyuanService extends IService<PianquguanliyuanEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<PianquguanliyuanVO> selectListVO(Wrapper<PianquguanliyuanEntity> wrapper);
   	
   	PianquguanliyuanVO selectVO(@Param("ew") Wrapper<PianquguanliyuanEntity> wrapper);
   	
   	List<PianquguanliyuanView> selectListView(Wrapper<PianquguanliyuanEntity> wrapper);
   	
   	PianquguanliyuanView selectView(@Param("ew") Wrapper<PianquguanliyuanEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<PianquguanliyuanEntity> wrapper);

   	

}

