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

import com.entity.ZhiyuanzhehuodongEntity;
import com.entity.view.ZhiyuanzhehuodongView;

import com.service.ZhiyuanzhehuodongService;
import com.service.TokenService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 志愿者活动
 * 后端接口
 * @author 
 * @email 
 * @date 2025-06-02 18:51:02
 */
@RestController
@RequestMapping("/zhiyuanzhehuodong")
public class ZhiyuanzhehuodongController {
    @Autowired
    private ZhiyuanzhehuodongService zhiyuanzhehuodongService;






    



    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,ZhiyuanzhehuodongEntity zhiyuanzhehuodong,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<ZhiyuanzhehuodongEntity> ew = new EntityWrapper<ZhiyuanzhehuodongEntity>();


        //查询结果
		PageUtils page = zhiyuanzhehuodongService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, zhiyuanzhehuodong), params), params));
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
    public R list(@RequestParam Map<String, Object> params,ZhiyuanzhehuodongEntity zhiyuanzhehuodong, 
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<ZhiyuanzhehuodongEntity> ew = new EntityWrapper<ZhiyuanzhehuodongEntity>();

        //查询结果
		PageUtils page = zhiyuanzhehuodongService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, zhiyuanzhehuodong), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }



	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( ZhiyuanzhehuodongEntity zhiyuanzhehuodong){
       	EntityWrapper<ZhiyuanzhehuodongEntity> ew = new EntityWrapper<ZhiyuanzhehuodongEntity>();
      	ew.allEq(MPUtil.allEQMapPre( zhiyuanzhehuodong, "zhiyuanzhehuodong")); 
        return R.ok().put("data", zhiyuanzhehuodongService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(ZhiyuanzhehuodongEntity zhiyuanzhehuodong){
        EntityWrapper< ZhiyuanzhehuodongEntity> ew = new EntityWrapper< ZhiyuanzhehuodongEntity>();
 		ew.allEq(MPUtil.allEQMapPre( zhiyuanzhehuodong, "zhiyuanzhehuodong")); 
		ZhiyuanzhehuodongView zhiyuanzhehuodongView =  zhiyuanzhehuodongService.selectView(ew);
		return R.ok("查询志愿者活动成功").put("data", zhiyuanzhehuodongView);
    }
	
    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        ZhiyuanzhehuodongEntity zhiyuanzhehuodong = zhiyuanzhehuodongService.selectById(id);
        if(null==zhiyuanzhehuodong.getClicknum()){
            zhiyuanzhehuodong.setClicknum(0);
        }
		zhiyuanzhehuodong.setClicknum(zhiyuanzhehuodong.getClicknum()+1);
		zhiyuanzhehuodongService.updateById(zhiyuanzhehuodong);
        zhiyuanzhehuodong = zhiyuanzhehuodongService.selectView(new EntityWrapper<ZhiyuanzhehuodongEntity>().eq("id", id));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(zhiyuanzhehuodong,deSens);
        return R.ok().put("data", zhiyuanzhehuodong);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        ZhiyuanzhehuodongEntity zhiyuanzhehuodong = zhiyuanzhehuodongService.selectById(id);
        if(null==zhiyuanzhehuodong.getClicknum()){
            zhiyuanzhehuodong.setClicknum(0);
        }
		zhiyuanzhehuodong.setClicknum(zhiyuanzhehuodong.getClicknum()+1);
		zhiyuanzhehuodongService.updateById(zhiyuanzhehuodong);
        zhiyuanzhehuodong = zhiyuanzhehuodongService.selectView(new EntityWrapper<ZhiyuanzhehuodongEntity>().eq("id", id));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(zhiyuanzhehuodong,deSens);
        return R.ok().put("data", zhiyuanzhehuodong);
    }
    


    /**
     * 赞或踩
     */
    @RequestMapping("/thumbsup/{id}")
    public R vote(@PathVariable("id") String id,String type){
        ZhiyuanzhehuodongEntity zhiyuanzhehuodong = zhiyuanzhehuodongService.selectById(id);
        if(type.equals("1")) {
        	zhiyuanzhehuodong.setThumbsupnum(zhiyuanzhehuodong.getThumbsupnum()+1);
        } else {
        	zhiyuanzhehuodong.setCrazilynum(zhiyuanzhehuodong.getCrazilynum()+1);
        }
        zhiyuanzhehuodongService.updateById(zhiyuanzhehuodong);
        return R.ok("投票成功");
    }

    /**
     * 后台保存
     */
    @RequestMapping("/save")
    @SysLog("新增志愿者活动") 
    public R save(@RequestBody ZhiyuanzhehuodongEntity zhiyuanzhehuodong, HttpServletRequest request){
        //ValidatorUtils.validateEntity(zhiyuanzhehuodong);
        zhiyuanzhehuodongService.insert(zhiyuanzhehuodong);
        return R.ok().put("data",zhiyuanzhehuodong.getId());
    }
    
    /**
     * 前台保存
     */
    @SysLog("新增志愿者活动")
    @RequestMapping("/add")
    public R add(@RequestBody ZhiyuanzhehuodongEntity zhiyuanzhehuodong, HttpServletRequest request){
        //ValidatorUtils.validateEntity(zhiyuanzhehuodong);
        zhiyuanzhehuodongService.insert(zhiyuanzhehuodong);
        return R.ok().put("data",zhiyuanzhehuodong.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改志愿者活动")
    public R update(@RequestBody ZhiyuanzhehuodongEntity zhiyuanzhehuodong, HttpServletRequest request){
        //ValidatorUtils.validateEntity(zhiyuanzhehuodong);
        //全部更新
        zhiyuanzhehuodongService.updateById(zhiyuanzhehuodong);
        return R.ok();
    }

    /**
     * 审核
     */
    @RequestMapping("/shBatch")
    @Transactional
    @SysLog("审核志愿者活动")
    public R update(@RequestBody Long[] ids, @RequestParam String sfsh, @RequestParam String shhf){
        List<ZhiyuanzhehuodongEntity> list = new ArrayList<ZhiyuanzhehuodongEntity>();
        for(Long id : ids) {
            ZhiyuanzhehuodongEntity zhiyuanzhehuodong = zhiyuanzhehuodongService.selectById(id);
            zhiyuanzhehuodong.setSfsh(sfsh);
            zhiyuanzhehuodong.setShhf(shhf);
            list.add(zhiyuanzhehuodong);
        }
        zhiyuanzhehuodongService.updateBatchById(list);
        return R.ok();
    }


    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除志愿者活动")
    public R delete(@RequestBody Long[] ids){
        zhiyuanzhehuodongService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    








}
