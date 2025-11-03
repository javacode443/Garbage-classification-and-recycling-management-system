package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.JifenkoujianEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.JifenkoujianVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.JifenkoujianView;


/**
 * 积分扣减
 *
 * @author 
 * @email 
 * @date 2024-04-12 11:50:11
 */
public interface JifenkoujianService extends IService<JifenkoujianEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<JifenkoujianVO> selectListVO(Wrapper<JifenkoujianEntity> wrapper);
   	
   	JifenkoujianVO selectVO(@Param("ew") Wrapper<JifenkoujianEntity> wrapper);
   	
   	List<JifenkoujianView> selectListView(Wrapper<JifenkoujianEntity> wrapper);
   	
   	JifenkoujianView selectView(@Param("ew") Wrapper<JifenkoujianEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<JifenkoujianEntity> wrapper);

   	

}

