package com.controller;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Map;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Date;
import java.util.List;
import javax.servlet.http.HttpServletRequest;

import com.utils.ValidatorUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.annotation.IgnoreAuth;

import com.entity.YuyuedizhiEntity;
import com.entity.view.YuyuedizhiView;

import com.service.YuyuedizhiService;
import com.service.TokenService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 预约地址
 * 后端接口
 * @author 
 * @email 
 * @date 2024-04-12 11:50:11
 */
@RestController
@RequestMapping("/yuyuedizhi")
public class YuyuedizhiController {
    @Autowired
    private YuyuedizhiService yuyuedizhiService;




    



    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,YuyuedizhiEntity yuyuedizhi,
		HttpServletRequest request){
        EntityWrapper<YuyuedizhiEntity> ew = new EntityWrapper<YuyuedizhiEntity>();

		PageUtils page = yuyuedizhiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, yuyuedizhi), params), params));

        return R.ok().put("data", page);
    }
    
    /**
     * 前台列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,YuyuedizhiEntity yuyuedizhi, 
		HttpServletRequest request){
        EntityWrapper<YuyuedizhiEntity> ew = new EntityWrapper<YuyuedizhiEntity>();

		PageUtils page = yuyuedizhiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, yuyuedizhi), params), params));
        return R.ok().put("data", page);
    }



	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( YuyuedizhiEntity yuyuedizhi){
       	EntityWrapper<YuyuedizhiEntity> ew = new EntityWrapper<YuyuedizhiEntity>();
      	ew.allEq(MPUtil.allEQMapPre( yuyuedizhi, "yuyuedizhi")); 
        return R.ok().put("data", yuyuedizhiService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(YuyuedizhiEntity yuyuedizhi){
        EntityWrapper< YuyuedizhiEntity> ew = new EntityWrapper< YuyuedizhiEntity>();
 		ew.allEq(MPUtil.allEQMapPre( yuyuedizhi, "yuyuedizhi")); 
		YuyuedizhiView yuyuedizhiView =  yuyuedizhiService.selectView(ew);
		return R.ok("查询预约地址成功").put("data", yuyuedizhiView);
    }
	
    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        YuyuedizhiEntity yuyuedizhi = yuyuedizhiService.selectById(id);
        return R.ok().put("data", yuyuedizhi);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        YuyuedizhiEntity yuyuedizhi = yuyuedizhiService.selectById(id);
        return R.ok().put("data", yuyuedizhi);
    }
    



    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody YuyuedizhiEntity yuyuedizhi, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(yuyuedizhi);
        yuyuedizhiService.insert(yuyuedizhi);
        return R.ok();
    }
    
    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody YuyuedizhiEntity yuyuedizhi, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(yuyuedizhi);
        yuyuedizhiService.insert(yuyuedizhi);
        return R.ok();
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody YuyuedizhiEntity yuyuedizhi, HttpServletRequest request){
        //ValidatorUtils.validateEntity(yuyuedizhi);
        yuyuedizhiService.updateById(yuyuedizhi);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        yuyuedizhiService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	










}
