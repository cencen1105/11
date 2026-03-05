package com.controller;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.*;
import java.lang.*;
import java.math.*;
import com.utils.*;
import java.util.stream.Collectors;
import javax.servlet.http.HttpServletRequest;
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

import com.entity.YouxileixingEntity;
import com.entity.view.YouxileixingView;

import com.service.YouxileixingService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 游戏类型
 * 后端接口
 * @author 
 * @email 
 * @date 2025-12-24 17:08:14
 */
@RestController
@RequestMapping("/youxileixing")
public class YouxileixingController {
    @Autowired
    private YouxileixingService youxileixingService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,YouxileixingEntity youxileixing,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<YouxileixingEntity> ew = new EntityWrapper<YouxileixingEntity>();


        //查询结果
		PageUtils page = youxileixingService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, youxileixing), params), params));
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
    public R list(@RequestParam Map<String, Object> params,YouxileixingEntity youxileixing,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<YouxileixingEntity> ew = new EntityWrapper<YouxileixingEntity>();

        //查询结果
		PageUtils page = youxileixingService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, youxileixing), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( YouxileixingEntity youxileixing){
       	EntityWrapper<YouxileixingEntity> ew = new EntityWrapper<YouxileixingEntity>();
      	ew.allEq(MPUtil.allEQMapPre( youxileixing, "youxileixing"));
        return R.ok().put("data", youxileixingService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(YouxileixingEntity youxileixing){
        EntityWrapper< YouxileixingEntity> ew = new EntityWrapper< YouxileixingEntity>();
 		ew.allEq(MPUtil.allEQMapPre( youxileixing, "youxileixing"));
		YouxileixingView youxileixingView =  youxileixingService.selectView(ew);
		return R.ok("查询游戏类型成功").put("data", youxileixingView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        YouxileixingEntity youxileixing = youxileixingService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(youxileixing,deSens);
        return R.ok().put("data", youxileixing);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        YouxileixingEntity youxileixing = youxileixingService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(youxileixing,deSens);
        return R.ok().put("data", youxileixing);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody YouxileixingEntity youxileixing, HttpServletRequest request){
        //验证字段唯一性，否则返回错误信息
        if(youxileixingService.selectCount(new EntityWrapper<YouxileixingEntity>().eq("youxileixing", youxileixing.getYouxileixing()))>0) {
            return R.error("游戏类型已存在");
        }
        //ValidatorUtils.validateEntity(youxileixing);
        youxileixingService.insert(youxileixing);
        return R.ok().put("data",youxileixing.getId());
    }

    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody YouxileixingEntity youxileixing, HttpServletRequest request){
        //验证字段唯一性，否则返回错误信息
        if(youxileixingService.selectCount(new EntityWrapper<YouxileixingEntity>().eq("youxileixing", youxileixing.getYouxileixing()))>0) {
            return R.error("游戏类型已存在");
        }
        //ValidatorUtils.validateEntity(youxileixing);
        youxileixingService.insert(youxileixing);
        return R.ok().put("data",youxileixing.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody YouxileixingEntity youxileixing, HttpServletRequest request){
        //ValidatorUtils.validateEntity(youxileixing);
        //验证字段唯一性，否则返回错误信息
        if(youxileixingService.selectCount(new EntityWrapper<YouxileixingEntity>().ne("id", youxileixing.getId()).eq("youxileixing", youxileixing.getYouxileixing()))>0) {
            return R.error("游戏类型已存在");
        }
        //全部更新
        youxileixingService.updateById(youxileixing);
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        youxileixingService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }










}
