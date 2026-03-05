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

import com.entity.YouxisaishiEntity;
import com.entity.view.YouxisaishiView;

import com.service.YouxisaishiService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;
import com.service.StoreupService;
import com.entity.StoreupEntity;

/**
 * 游戏赛事
 * 后端接口
 * @author 
 * @email 
 * @date 2025-12-24 17:08:14
 */
@RestController
@RequestMapping("/youxisaishi")
public class YouxisaishiController {
    @Autowired
    private YouxisaishiService youxisaishiService;

    @Autowired
    private StoreupService storeupService;









    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,YouxisaishiEntity youxisaishi,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<YouxisaishiEntity> ew = new EntityWrapper<YouxisaishiEntity>();


        //查询结果
		PageUtils page = youxisaishiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, youxisaishi), params), params));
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
    public R list(@RequestParam Map<String, Object> params,YouxisaishiEntity youxisaishi,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd") Date faburiqistart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd") Date faburiqiend,
                @RequestParam(required = false) Double discussnumstart,
                @RequestParam(required = false) Double discussnumend,
                @RequestParam(required = false) Double storeupnumstart,
                @RequestParam(required = false) Double storeupnumend,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<YouxisaishiEntity> ew = new EntityWrapper<YouxisaishiEntity>();
        if(faburiqistart!=null) ew.ge("faburiqi", faburiqistart);
        if(faburiqiend!=null) ew.le("faburiqi", faburiqiend);
        if(discussnumstart!=null) ew.ge("discussnum", discussnumstart);
        if(discussnumend!=null) ew.le("discussnum", discussnumend);
        if(storeupnumstart!=null) ew.ge("storeupnum", storeupnumstart);
        if(storeupnumend!=null) ew.le("storeupnum", storeupnumend);

        //查询结果
		PageUtils page = youxisaishiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, youxisaishi), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( YouxisaishiEntity youxisaishi){
       	EntityWrapper<YouxisaishiEntity> ew = new EntityWrapper<YouxisaishiEntity>();
      	ew.allEq(MPUtil.allEQMapPre( youxisaishi, "youxisaishi"));
        return R.ok().put("data", youxisaishiService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(YouxisaishiEntity youxisaishi){
        EntityWrapper< YouxisaishiEntity> ew = new EntityWrapper< YouxisaishiEntity>();
 		ew.allEq(MPUtil.allEQMapPre( youxisaishi, "youxisaishi"));
		YouxisaishiView youxisaishiView =  youxisaishiService.selectView(ew);
		return R.ok("查询游戏赛事成功").put("data", youxisaishiView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        YouxisaishiEntity youxisaishi = youxisaishiService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(youxisaishi,deSens);
        return R.ok().put("data", youxisaishi);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        YouxisaishiEntity youxisaishi = youxisaishiService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(youxisaishi,deSens);
        return R.ok().put("data", youxisaishi);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody YouxisaishiEntity youxisaishi, HttpServletRequest request){
        //ValidatorUtils.validateEntity(youxisaishi);
        youxisaishiService.insert(youxisaishi);
        return R.ok().put("data",youxisaishi.getId());
    }

    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody YouxisaishiEntity youxisaishi, HttpServletRequest request){
        //ValidatorUtils.validateEntity(youxisaishi);
        youxisaishiService.insert(youxisaishi);
        return R.ok().put("data",youxisaishi.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody YouxisaishiEntity youxisaishi, HttpServletRequest request){
        //ValidatorUtils.validateEntity(youxisaishi);
        //全部更新
        youxisaishiService.updateById(youxisaishi);
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        youxisaishiService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }










}
