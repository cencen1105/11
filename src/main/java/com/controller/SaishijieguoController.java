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

import com.entity.SaishijieguoEntity;
import com.entity.view.SaishijieguoView;

import com.service.SaishijieguoService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 赛事结果
 * 后端接口
 * @author 
 * @email 
 * @date 2025-12-24 17:08:15
 */
@RestController
@RequestMapping("/saishijieguo")
public class SaishijieguoController {
    @Autowired
    private SaishijieguoService saishijieguoService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,SaishijieguoEntity saishijieguo,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("yonghu")) {
			saishijieguo.setZhanghao((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        EntityWrapper<SaishijieguoEntity> ew = new EntityWrapper<SaishijieguoEntity>();


        //查询结果
		PageUtils page = saishijieguoService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, saishijieguo), params), params));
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
    public R list(@RequestParam Map<String, Object> params,SaishijieguoEntity saishijieguo,
                @RequestParam(required = false) Double bisaipaimingstart,
                @RequestParam(required = false) Double bisaipaimingend,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd") Date lurushijianstart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd") Date lurushijianend,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<SaishijieguoEntity> ew = new EntityWrapper<SaishijieguoEntity>();
        if(bisaipaimingstart!=null) ew.ge("bisaipaiming", bisaipaimingstart);
        if(bisaipaimingend!=null) ew.le("bisaipaiming", bisaipaimingend);
        if(lurushijianstart!=null) ew.ge("lurushijian", lurushijianstart);
        if(lurushijianend!=null) ew.le("lurushijian", lurushijianend);

        //查询结果
		PageUtils page = saishijieguoService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, saishijieguo), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( SaishijieguoEntity saishijieguo){
       	EntityWrapper<SaishijieguoEntity> ew = new EntityWrapper<SaishijieguoEntity>();
      	ew.allEq(MPUtil.allEQMapPre( saishijieguo, "saishijieguo"));
        return R.ok().put("data", saishijieguoService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(SaishijieguoEntity saishijieguo){
        EntityWrapper< SaishijieguoEntity> ew = new EntityWrapper< SaishijieguoEntity>();
 		ew.allEq(MPUtil.allEQMapPre( saishijieguo, "saishijieguo"));
		SaishijieguoView saishijieguoView =  saishijieguoService.selectView(ew);
		return R.ok("查询赛事结果成功").put("data", saishijieguoView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        SaishijieguoEntity saishijieguo = saishijieguoService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(saishijieguo,deSens);
        return R.ok().put("data", saishijieguo);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        SaishijieguoEntity saishijieguo = saishijieguoService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(saishijieguo,deSens);
        return R.ok().put("data", saishijieguo);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody SaishijieguoEntity saishijieguo, HttpServletRequest request){
        //ValidatorUtils.validateEntity(saishijieguo);
        saishijieguoService.insert(saishijieguo);
        return R.ok().put("data",saishijieguo.getId());
    }

    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody SaishijieguoEntity saishijieguo, HttpServletRequest request){
        //ValidatorUtils.validateEntity(saishijieguo);
        saishijieguoService.insert(saishijieguo);
        return R.ok().put("data",saishijieguo.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody SaishijieguoEntity saishijieguo, HttpServletRequest request){
        //ValidatorUtils.validateEntity(saishijieguo);
        //全部更新
        saishijieguoService.updateById(saishijieguo);
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        saishijieguoService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }










}
