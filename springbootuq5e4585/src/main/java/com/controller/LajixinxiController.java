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

import com.entity.LajixinxiEntity;
import com.entity.view.LajixinxiView;

import com.service.LajixinxiService;
import com.service.TokenService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 垃圾信息
 * 后端接口
 * @author 
 * @email 
 * @date 2024-04-12 11:50:10
 */
@RestController
@RequestMapping("/lajixinxi")
public class LajixinxiController {
    @Autowired
    private LajixinxiService lajixinxiService;




    



    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,LajixinxiEntity lajixinxi,
		HttpServletRequest request){
        EntityWrapper<LajixinxiEntity> ew = new EntityWrapper<LajixinxiEntity>();

		PageUtils page = lajixinxiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, lajixinxi), params), params));

        return R.ok().put("data", page);
    }
    
    /**
     * 前台列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,LajixinxiEntity lajixinxi, 
		HttpServletRequest request){
        EntityWrapper<LajixinxiEntity> ew = new EntityWrapper<LajixinxiEntity>();

		PageUtils page = lajixinxiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, lajixinxi), params), params));
        return R.ok().put("data", page);
    }



	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( LajixinxiEntity lajixinxi){
       	EntityWrapper<LajixinxiEntity> ew = new EntityWrapper<LajixinxiEntity>();
      	ew.allEq(MPUtil.allEQMapPre( lajixinxi, "lajixinxi")); 
        return R.ok().put("data", lajixinxiService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(LajixinxiEntity lajixinxi){
        EntityWrapper< LajixinxiEntity> ew = new EntityWrapper< LajixinxiEntity>();
 		ew.allEq(MPUtil.allEQMapPre( lajixinxi, "lajixinxi")); 
		LajixinxiView lajixinxiView =  lajixinxiService.selectView(ew);
		return R.ok("查询垃圾信息成功").put("data", lajixinxiView);
    }
	
    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        LajixinxiEntity lajixinxi = lajixinxiService.selectById(id);
        return R.ok().put("data", lajixinxi);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        LajixinxiEntity lajixinxi = lajixinxiService.selectById(id);
        return R.ok().put("data", lajixinxi);
    }
    



    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody LajixinxiEntity lajixinxi, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(lajixinxi);
        lajixinxiService.insert(lajixinxi);
        return R.ok();
    }
    
    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody LajixinxiEntity lajixinxi, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(lajixinxi);
        lajixinxiService.insert(lajixinxi);
        return R.ok();
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody LajixinxiEntity lajixinxi, HttpServletRequest request){
        //ValidatorUtils.validateEntity(lajixinxi);
        lajixinxiService.updateById(lajixinxi);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        lajixinxiService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	










}
