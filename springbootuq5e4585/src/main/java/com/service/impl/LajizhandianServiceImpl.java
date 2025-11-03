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


import com.dao.LajizhandianDao;
import com.entity.LajizhandianEntity;
import com.service.LajizhandianService;
import com.entity.vo.LajizhandianVO;
import com.entity.view.LajizhandianView;

@Service("lajizhandianService")
public class LajizhandianServiceImpl extends ServiceImpl<LajizhandianDao, LajizhandianEntity> implements LajizhandianService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<LajizhandianEntity> page = this.selectPage(
                new Query<LajizhandianEntity>(params).getPage(),
                new EntityWrapper<LajizhandianEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<LajizhandianEntity> wrapper) {
		  Page<LajizhandianView> page =new Query<LajizhandianView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<LajizhandianVO> selectListVO(Wrapper<LajizhandianEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public LajizhandianVO selectVO(Wrapper<LajizhandianEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<LajizhandianView> selectListView(Wrapper<LajizhandianEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public LajizhandianView selectView(Wrapper<LajizhandianEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
