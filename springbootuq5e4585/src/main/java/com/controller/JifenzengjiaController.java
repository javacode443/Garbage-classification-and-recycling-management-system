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

import com.entity.JifenzengjiaEntity;
import com.entity.view.JifenzengjiaView;

import com.service.JifenzengjiaService;
import com.service.TokenService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 积分增加
 * 后端接口
 * @author 
 * @email 
 * @date 2024-04-12 11:50:11
 */
@RestController
@RequestMapping("/jifenzengjia")
public class JifenzengjiaController {
    @Autowired
    private JifenzengjiaService jifenzengjiaService;




    



    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,JifenzengjiaEntity jifenzengjia,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("yonghu")) {
			jifenzengjia.setYonghuzhanghao((String)request.getSession().getAttribute("username"));
		}
		if(tableName.equals("pianquguanliyuan")) {
			jifenzengjia.setGuanliyuangonghao((String)request.getSession().getAttribute("username"));
		}
        EntityWrapper<JifenzengjiaEntity> ew = new EntityWrapper<JifenzengjiaEntity>();

		PageUtils page = jifenzengjiaService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, jifenzengjia), params), params));

        return R.ok().put("data", page);
    }
    
    /**
     * 前台列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,JifenzengjiaEntity jifenzengjia, 
		HttpServletRequest request){
        EntityWrapper<JifenzengjiaEntity> ew = new EntityWrapper<JifenzengjiaEntity>();

		PageUtils page = jifenzengjiaService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, jifenzengjia), params), params));
        return R.ok().put("data", page);
    }



	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( JifenzengjiaEntity jifenzengjia){
       	EntityWrapper<JifenzengjiaEntity> ew = new EntityWrapper<JifenzengjiaEntity>();
      	ew.allEq(MPUtil.allEQMapPre( jifenzengjia, "jifenzengjia")); 
        return R.ok().put("data", jifenzengjiaService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(JifenzengjiaEntity jifenzengjia){
        EntityWrapper< JifenzengjiaEntity> ew = new EntityWrapper< JifenzengjiaEntity>();
 		ew.allEq(MPUtil.allEQMapPre( jifenzengjia, "jifenzengjia")); 
		JifenzengjiaView jifenzengjiaView =  jifenzengjiaService.selectView(ew);
		return R.ok("查询积分增加成功").put("data", jifenzengjiaView);
    }
	
    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        JifenzengjiaEntity jifenzengjia = jifenzengjiaService.selectById(id);
        return R.ok().put("data", jifenzengjia);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        JifenzengjiaEntity jifenzengjia = jifenzengjiaService.selectById(id);
        return R.ok().put("data", jifenzengjia);
    }
    



    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody JifenzengjiaEntity jifenzengjia, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(jifenzengjia);
        jifenzengjiaService.insert(jifenzengjia);
        return R.ok();
    }
    
    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody JifenzengjiaEntity jifenzengjia, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(jifenzengjia);
        jifenzengjiaService.insert(jifenzengjia);
        return R.ok();
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody JifenzengjiaEntity jifenzengjia, HttpServletRequest request){
        //ValidatorUtils.validateEntity(jifenzengjia);
        jifenzengjiaService.updateById(jifenzengjia);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        jifenzengjiaService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	










}
