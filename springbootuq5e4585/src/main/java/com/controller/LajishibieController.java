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

import com.entity.LajishibieEntity;
import com.entity.view.LajishibieView;

import com.service.LajishibieService;
import com.service.TokenService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;
import java.io.File;
import org.springframework.util.ResourceUtils;
import java.io.FileNotFoundException;

/**
 * 垃圾识别
 * 后端接口
 * @author 
 * @email 
 * @date 2024-04-12 11:50:11
 */
@RestController
@RequestMapping("/lajishibie")
public class LajishibieController {
    @Autowired
    private LajishibieService lajishibieService;




    



    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,LajishibieEntity lajishibie,
		HttpServletRequest request){
        if(!request.getSession().getAttribute("role").toString().equals("管理员")) {
            lajishibie.setUserid((Long)request.getSession().getAttribute("userId"));
        }
        EntityWrapper<LajishibieEntity> ew = new EntityWrapper<LajishibieEntity>();

		PageUtils page = lajishibieService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, lajishibie), params), params));

        return R.ok().put("data", page);
    }
    
    /**
     * 前台列表
     */
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,LajishibieEntity lajishibie, 
		HttpServletRequest request){
    	if(!request.getSession().getAttribute("role").toString().equals("管理员")) {
    		lajishibie.setUserid((Long)request.getSession().getAttribute("userId"));
    	}
        EntityWrapper<LajishibieEntity> ew = new EntityWrapper<LajishibieEntity>();

		PageUtils page = lajishibieService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, lajishibie), params), params));
        return R.ok().put("data", page);
    }



	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( LajishibieEntity lajishibie){
       	EntityWrapper<LajishibieEntity> ew = new EntityWrapper<LajishibieEntity>();
      	ew.allEq(MPUtil.allEQMapPre( lajishibie, "lajishibie")); 
        return R.ok().put("data", lajishibieService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(LajishibieEntity lajishibie){
        EntityWrapper< LajishibieEntity> ew = new EntityWrapper< LajishibieEntity>();
 		ew.allEq(MPUtil.allEQMapPre( lajishibie, "lajishibie")); 
		LajishibieView lajishibieView =  lajishibieService.selectView(ew);
		return R.ok("查询垃圾识别成功").put("data", lajishibieView);
    }
	
    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        LajishibieEntity lajishibie = lajishibieService.selectById(id);
        return R.ok().put("data", lajishibie);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        LajishibieEntity lajishibie = lajishibieService.selectById(id);
        return R.ok().put("data", lajishibie);
    }
    



    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody LajishibieEntity lajishibie, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(lajishibie);
    	lajishibie.setUserid((Long)request.getSession().getAttribute("userId"));
        lajishibieService.insert(lajishibie);
        return R.ok();
    }
    
    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody LajishibieEntity lajishibie, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(lajishibie);
    	lajishibie.setUserid((Long)request.getSession().getAttribute("userId"));
        lajishibieService.insert(lajishibie);
        return R.ok();
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody LajishibieEntity lajishibie, HttpServletRequest request){
        //ValidatorUtils.validateEntity(lajishibie);
        lajishibieService.updateById(lajishibie);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        lajishibieService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	








    /**
     * 垃圾识别
     */
    @RequestMapping("/aliyun/rubbish")
    @IgnoreAuth
    public R aliyunRubbish(@RequestParam("fileName") String fileName,HttpServletRequest request) {
        Object jb = null;
        try {
            File path = new File(ResourceUtils.getURL("classpath:static").getPath());
            if(!path.exists()) {
                path = new File("");
            }
            File upload = new File(path.getAbsolutePath(),"/upload/");
            if(!upload.exists()) {
                upload.mkdirs();
            }
            File file = new File(upload.getAbsolutePath()+"/"+fileName);
            if(file.exists()){
                try {
                    jb = CommonUtil.aliyunRubbish(file.getAbsolutePath());
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
        return R.ok().put("data", jb);
    }


}
