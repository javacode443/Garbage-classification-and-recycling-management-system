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

import com.entity.LajizhandianEntity;
import com.entity.view.LajizhandianView;

import com.service.LajizhandianService;
import com.service.TokenService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 垃圾站点
 * 后端接口
 * @author 
 * @email 
 * @date 2024-04-12 11:50:11
 */
@RestController
@RequestMapping("/lajizhandian")
public class LajizhandianController {
    @Autowired
    private LajizhandianService lajizhandianService;




    



    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,LajizhandianEntity lajizhandian,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("pianquguanliyuan")) {
			lajizhandian.setGuanliyuangonghao((String)request.getSession().getAttribute("username"));
		}
        EntityWrapper<LajizhandianEntity> ew = new EntityWrapper<LajizhandianEntity>();

		PageUtils page = lajizhandianService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, lajizhandian), params), params));

        return R.ok().put("data", page);
    }
    
    /**
     * 前台列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,LajizhandianEntity lajizhandian, 
		HttpServletRequest request){
        EntityWrapper<LajizhandianEntity> ew = new EntityWrapper<LajizhandianEntity>();

		PageUtils page = lajizhandianService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, lajizhandian), params), params));
        return R.ok().put("data", page);
    }



	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( LajizhandianEntity lajizhandian){
       	EntityWrapper<LajizhandianEntity> ew = new EntityWrapper<LajizhandianEntity>();
      	ew.allEq(MPUtil.allEQMapPre( lajizhandian, "lajizhandian")); 
        return R.ok().put("data", lajizhandianService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(LajizhandianEntity lajizhandian){
        EntityWrapper< LajizhandianEntity> ew = new EntityWrapper< LajizhandianEntity>();
 		ew.allEq(MPUtil.allEQMapPre( lajizhandian, "lajizhandian")); 
		LajizhandianView lajizhandianView =  lajizhandianService.selectView(ew);
		return R.ok("查询垃圾站点成功").put("data", lajizhandianView);
    }
	
    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        LajizhandianEntity lajizhandian = lajizhandianService.selectById(id);
        return R.ok().put("data", lajizhandian);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        LajizhandianEntity lajizhandian = lajizhandianService.selectById(id);
        return R.ok().put("data", lajizhandian);
    }
    



    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody LajizhandianEntity lajizhandian, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(lajizhandian);
        lajizhandianService.insert(lajizhandian);
        return R.ok();
    }
    
    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody LajizhandianEntity lajizhandian, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(lajizhandian);
        lajizhandianService.insert(lajizhandian);
        return R.ok();
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody LajizhandianEntity lajizhandian, HttpServletRequest request){
        //ValidatorUtils.validateEntity(lajizhandian);
        lajizhandianService.updateById(lajizhandian);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        lajizhandianService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	










}
