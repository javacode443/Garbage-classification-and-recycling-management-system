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


import com.dao.JifenkoujianDao;
import com.entity.JifenkoujianEntity;
import com.service.JifenkoujianService;
import com.entity.vo.JifenkoujianVO;
import com.entity.view.JifenkoujianView;

@Service("jifenkoujianService")
public class JifenkoujianServiceImpl extends ServiceImpl<JifenkoujianDao, JifenkoujianEntity> implements JifenkoujianService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<JifenkoujianEntity> page = this.selectPage(
                new Query<JifenkoujianEntity>(params).getPage(),
                new EntityWrapper<JifenkoujianEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<JifenkoujianEntity> wrapper) {
		  Page<JifenkoujianView> page =new Query<JifenkoujianView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<JifenkoujianVO> selectListVO(Wrapper<JifenkoujianEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public JifenkoujianVO selectVO(Wrapper<JifenkoujianEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<JifenkoujianView> selectListView(Wrapper<JifenkoujianEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public JifenkoujianView selectView(Wrapper<JifenkoujianEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
