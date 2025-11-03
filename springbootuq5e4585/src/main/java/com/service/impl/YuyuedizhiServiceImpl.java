package com.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.utils.PageUtils;
import com.utils.Query;


import com.dao.YuyuedizhiDao;
import com.entity.YuyuedizhiEntity;
import com.service.YuyuedizhiService;
import com.entity.vo.YuyuedizhiVO;
import com.entity.view.YuyuedizhiView;

@Service("yuyuedizhiService")
public class YuyuedizhiServiceImpl extends ServiceImpl<YuyuedizhiDao, YuyuedizhiEntity> implements YuyuedizhiService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<YuyuedizhiEntity> page = this.selectPage(
                new Query<YuyuedizhiEntity>(params).getPage(),
                new EntityWrapper<YuyuedizhiEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<YuyuedizhiEntity> wrapper) {
		  Page<YuyuedizhiView> page =new Query<YuyuedizhiView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<YuyuedizhiVO> selectListVO(Wrapper<YuyuedizhiEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public YuyuedizhiVO selectVO(Wrapper<YuyuedizhiEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<YuyuedizhiView> selectListView(Wrapper<YuyuedizhiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public YuyuedizhiView selectView(Wrapper<YuyuedizhiEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
