package com.controller;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.*;
import java.lang.*;
import java.math.*;
import java.util.stream.Collectors;
import javax.servlet.http.HttpServletRequest;
import com.utils.ValidatorUtils;
import com.utils.DeSensUtil;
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
import com.annotation.SysLog;

import com.entity.JifenhuizhangEntity;
import com.entity.view.JifenhuizhangView;

import com.service.JifenhuizhangService;
import com.service.TokenService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 积分徽章
 * 后端接口
 * @author 
 * @email 
 * @date 2025-06-02 18:51:02
 */
@RestController
@RequestMapping("/jifenhuizhang")
public class JifenhuizhangController {
    @Autowired
    private JifenhuizhangService jifenhuizhangService;






    



    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,JifenhuizhangEntity jifenhuizhang,
                @RequestParam(required = false) Double suoxujifenstart,
                @RequestParam(required = false) Double suoxujifenend,
                @RequestParam(required = false) Double huizhangshuliangstart,
                @RequestParam(required = false) Double huizhangshuliangend,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<JifenhuizhangEntity> ew = new EntityWrapper<JifenhuizhangEntity>();
        if(suoxujifenstart!=null) ew.ge("suoxujifen", suoxujifenstart);
        if(suoxujifenend!=null) ew.le("suoxujifen", suoxujifenend);
        if(huizhangshuliangstart!=null) ew.ge("huizhangshuliang", huizhangshuliangstart);
        if(huizhangshuliangend!=null) ew.le("huizhangshuliang", huizhangshuliangend);


        //查询结果
		PageUtils page = jifenhuizhangService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, jifenhuizhang), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }
    
    /**
     * 前台列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,JifenhuizhangEntity jifenhuizhang, 
                @RequestParam(required = false) Double suoxujifenstart,
                @RequestParam(required = false) Double suoxujifenend,
                @RequestParam(required = false) Double huizhangshuliangstart,
                @RequestParam(required = false) Double huizhangshuliangend,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<JifenhuizhangEntity> ew = new EntityWrapper<JifenhuizhangEntity>();
        if(suoxujifenstart!=null) ew.ge("suoxujifen", suoxujifenstart);
        if(suoxujifenend!=null) ew.le("suoxujifen", suoxujifenend);
        if(huizhangshuliangstart!=null) ew.ge("huizhangshuliang", huizhangshuliangstart);
        if(huizhangshuliangend!=null) ew.le("huizhangshuliang", huizhangshuliangend);

        //查询结果
		PageUtils page = jifenhuizhangService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, jifenhuizhang), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }



	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( JifenhuizhangEntity jifenhuizhang){
       	EntityWrapper<JifenhuizhangEntity> ew = new EntityWrapper<JifenhuizhangEntity>();
      	ew.allEq(MPUtil.allEQMapPre( jifenhuizhang, "jifenhuizhang")); 
        return R.ok().put("data", jifenhuizhangService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(JifenhuizhangEntity jifenhuizhang){
        EntityWrapper< JifenhuizhangEntity> ew = new EntityWrapper< JifenhuizhangEntity>();
 		ew.allEq(MPUtil.allEQMapPre( jifenhuizhang, "jifenhuizhang")); 
		JifenhuizhangView jifenhuizhangView =  jifenhuizhangService.selectView(ew);
		return R.ok("查询积分徽章成功").put("data", jifenhuizhangView);
    }
	
    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        JifenhuizhangEntity jifenhuizhang = jifenhuizhangService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(jifenhuizhang,deSens);
        return R.ok().put("data", jifenhuizhang);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        JifenhuizhangEntity jifenhuizhang = jifenhuizhangService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(jifenhuizhang,deSens);
        return R.ok().put("data", jifenhuizhang);
    }
    



    /**
     * 后台保存
     */
    @RequestMapping("/save")
    @SysLog("新增积分徽章") 
    public R save(@RequestBody JifenhuizhangEntity jifenhuizhang, HttpServletRequest request){
        //ValidatorUtils.validateEntity(jifenhuizhang);
        jifenhuizhangService.insert(jifenhuizhang);
        return R.ok().put("data",jifenhuizhang.getId());
    }
    
    /**
     * 前台保存
     */
    @SysLog("新增积分徽章")
    @RequestMapping("/add")
    public R add(@RequestBody JifenhuizhangEntity jifenhuizhang, HttpServletRequest request){
        //ValidatorUtils.validateEntity(jifenhuizhang);
        jifenhuizhangService.insert(jifenhuizhang);
        return R.ok().put("data",jifenhuizhang.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改积分徽章")
    public R update(@RequestBody JifenhuizhangEntity jifenhuizhang, HttpServletRequest request){
        //ValidatorUtils.validateEntity(jifenhuizhang);
        //全部更新
        jifenhuizhangService.updateById(jifenhuizhang);
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除积分徽章")
    public R delete(@RequestBody Long[] ids){
        jifenhuizhangService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    








}
