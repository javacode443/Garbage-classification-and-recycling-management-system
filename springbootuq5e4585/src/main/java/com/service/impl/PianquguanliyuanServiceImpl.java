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


import com.dao.PianquguanliyuanDao;
import com.entity.PianquguanliyuanEntity;
import com.service.PianquguanliyuanService;
import com.entity.vo.PianquguanliyuanVO;
import com.entity.view.PianquguanliyuanView;

@Service("pianquguanliyuanService")
public class PianquguanliyuanServiceImpl extends ServiceImpl<PianquguanliyuanDao, PianquguanliyuanEntity> implements PianquguanliyuanService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<PianquguanliyuanEntity> page = this.selectPage(
                new Query<PianquguanliyuanEntity>(params).getPage(),
                new EntityWrapper<PianquguanliyuanEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<PianquguanliyuanEntity> wrapper) {
		  Page<PianquguanliyuanView> page =new Query<PianquguanliyuanView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<PianquguanliyuanVO> selectListVO(Wrapper<PianquguanliyuanEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public PianquguanliyuanVO selectVO(Wrapper<PianquguanliyuanEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<PianquguanliyuanView> selectListView(Wrapper<PianquguanliyuanEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public PianquguanliyuanView selectView(Wrapper<PianquguanliyuanEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
