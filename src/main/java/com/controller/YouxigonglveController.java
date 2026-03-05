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

import com.entity.YouxigonglveEntity;
import com.entity.view.YouxigonglveView;

import com.service.YouxigonglveService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;
import com.service.StoreupService;
import com.entity.StoreupEntity;

/**
 * 游戏攻略
 * 后端接口
 * @author 
 * @email 
 * @date 2025-12-24 17:08:14
 */
@RestController
@RequestMapping("/youxigonglve")
public class YouxigonglveController {
    @Autowired
    private YouxigonglveService youxigonglveService;

    @Autowired
    private StoreupService storeupService;









    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,YouxigonglveEntity youxigonglve,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("yonghu")) {
			youxigonglve.setZhanghao((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        EntityWrapper<YouxigonglveEntity> ew = new EntityWrapper<YouxigonglveEntity>();


        //查询结果
		PageUtils page = youxigonglveService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, youxigonglve), params), params));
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
    public R list(@RequestParam Map<String, Object> params,YouxigonglveEntity youxigonglve,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date fabushijianstart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date fabushijianend,
                @RequestParam(required = false) Double thumbsupnumstart,
                @RequestParam(required = false) Double thumbsupnumend,
                @RequestParam(required = false) Double crazilynumstart,
                @RequestParam(required = false) Double crazilynumend,
                @RequestParam(required = false) Double clicknumstart,
                @RequestParam(required = false) Double clicknumend,
                @RequestParam(required = false) Double discussnumstart,
                @RequestParam(required = false) Double discussnumend,
                @RequestParam(required = false) Double storeupnumstart,
                @RequestParam(required = false) Double storeupnumend,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<YouxigonglveEntity> ew = new EntityWrapper<YouxigonglveEntity>();
        if(fabushijianstart!=null) ew.ge("fabushijian", fabushijianstart);
        if(fabushijianend!=null) ew.le("fabushijian", fabushijianend);
        if(thumbsupnumstart!=null) ew.ge("thumbsupnum", thumbsupnumstart);
        if(thumbsupnumend!=null) ew.le("thumbsupnum", thumbsupnumend);
        if(crazilynumstart!=null) ew.ge("crazilynum", crazilynumstart);
        if(crazilynumend!=null) ew.le("crazilynum", crazilynumend);
        if(clicknumstart!=null) ew.ge("clicknum", clicknumstart);
        if(clicknumend!=null) ew.le("clicknum", clicknumend);
        if(discussnumstart!=null) ew.ge("discussnum", discussnumstart);
        if(discussnumend!=null) ew.le("discussnum", discussnumend);
        if(storeupnumstart!=null) ew.ge("storeupnum", storeupnumstart);
        if(storeupnumend!=null) ew.le("storeupnum", storeupnumend);

        //查询结果
		PageUtils page = youxigonglveService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, youxigonglve), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( YouxigonglveEntity youxigonglve){
       	EntityWrapper<YouxigonglveEntity> ew = new EntityWrapper<YouxigonglveEntity>();
      	ew.allEq(MPUtil.allEQMapPre( youxigonglve, "youxigonglve"));
        return R.ok().put("data", youxigonglveService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(YouxigonglveEntity youxigonglve){
        EntityWrapper< YouxigonglveEntity> ew = new EntityWrapper< YouxigonglveEntity>();
 		ew.allEq(MPUtil.allEQMapPre( youxigonglve, "youxigonglve"));
		YouxigonglveView youxigonglveView =  youxigonglveService.selectView(ew);
		return R.ok("查询游戏攻略成功").put("data", youxigonglveView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        YouxigonglveEntity youxigonglve = youxigonglveService.selectById(id);
        if(null==youxigonglve.getClicknum()){
            youxigonglve.setClicknum(0);
        }
		youxigonglve.setClicknum(youxigonglve.getClicknum()+1);
		youxigonglveService.updateById(youxigonglve);
        youxigonglve = youxigonglveService.selectView(new EntityWrapper<YouxigonglveEntity>().eq("id", id));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(youxigonglve,deSens);
        return R.ok().put("data", youxigonglve);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        YouxigonglveEntity youxigonglve = youxigonglveService.selectById(id);
        if(null==youxigonglve.getClicknum()){
            youxigonglve.setClicknum(0);
        }
		youxigonglve.setClicknum(youxigonglve.getClicknum()+1);
		youxigonglveService.updateById(youxigonglve);
        youxigonglve = youxigonglveService.selectView(new EntityWrapper<YouxigonglveEntity>().eq("id", id));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(youxigonglve,deSens);
        return R.ok().put("data", youxigonglve);
    }



    /**
     * 赞或踩
     */
    @RequestMapping("/thumbsup/{id}")
    public R vote(@PathVariable("id") String id,String type){
        YouxigonglveEntity youxigonglve = youxigonglveService.selectById(id);
        if(type.equals("1")) {
        	youxigonglve.setThumbsupnum(youxigonglve.getThumbsupnum()+1);
        } else {
        	youxigonglve.setCrazilynum(youxigonglve.getCrazilynum()+1);
        }
        youxigonglveService.updateById(youxigonglve);
        return R.ok("投票成功");
    }

    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody YouxigonglveEntity youxigonglve, HttpServletRequest request){
        //ValidatorUtils.validateEntity(youxigonglve);
        youxigonglveService.insert(youxigonglve);
        return R.ok().put("data",youxigonglve.getId());
    }

    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody YouxigonglveEntity youxigonglve, HttpServletRequest request){
        //ValidatorUtils.validateEntity(youxigonglve);
        youxigonglveService.insert(youxigonglve);
        return R.ok().put("data",youxigonglve.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody YouxigonglveEntity youxigonglve, HttpServletRequest request){
        //ValidatorUtils.validateEntity(youxigonglve);
        //全部更新
        youxigonglveService.updateById(youxigonglve);
        return R.ok();
    }

    /**
     * 审核
     */
    @RequestMapping("/shBatch")
    @Transactional
    public R update(@RequestBody Long[] ids, @RequestParam String sfsh, @RequestParam String shhf){
        List<YouxigonglveEntity> list = new ArrayList<YouxigonglveEntity>();
        for(Long id : ids) {
            YouxigonglveEntity youxigonglve = youxigonglveService.selectById(id);
            youxigonglve.setSfsh(sfsh);
            youxigonglve.setShhf(shhf);
            list.add(youxigonglve);
        }
        youxigonglveService.updateBatchById(list);
        return R.ok();
    }




    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        youxigonglveService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }










}
