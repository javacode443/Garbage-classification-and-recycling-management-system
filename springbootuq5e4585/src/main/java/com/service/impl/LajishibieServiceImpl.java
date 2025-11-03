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


import com.dao.LajishibieDao;
import com.entity.LajishibieEntity;
import com.service.LajishibieService;
import com.entity.vo.LajishibieVO;
import com.entity.view.LajishibieView;

@Service("lajishibieService")
public class LajishibieServiceImpl extends ServiceImpl<LajishibieDao, LajishibieEntity> implements LajishibieService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<LajishibieEntity> page = this.selectPage(
                new Query<LajishibieEntity>(params).getPage(),
                new EntityWrapper<LajishibieEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<LajishibieEntity> wrapper) {
		  Page<LajishibieView> page =new Query<LajishibieView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<LajishibieVO> selectListVO(Wrapper<LajishibieEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public LajishibieVO selectVO(Wrapper<LajishibieEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<LajishibieView> selectListView(Wrapper<LajishibieEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public LajishibieView selectView(Wrapper<LajishibieEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
