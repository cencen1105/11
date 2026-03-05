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

import com.entity.YouxishipinEntity;
import com.entity.view.YouxishipinView;

import com.service.YouxishipinService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;
import com.service.StoreupService;
import com.entity.StoreupEntity;

/**
 * 游戏视频
 * 后端接口
 * @author 
 * @email 
 * @date 2025-12-24 17:08:15
 */
@RestController
@RequestMapping("/youxishipin")
public class YouxishipinController {
    @Autowired
    private YouxishipinService youxishipinService;

    @Autowired
    private StoreupService storeupService;









    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,YouxishipinEntity youxishipin,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("yonghu")) {
			youxishipin.setZhanghao((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        EntityWrapper<YouxishipinEntity> ew = new EntityWrapper<YouxishipinEntity>();


        //查询结果
		PageUtils page = youxishipinService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, youxishipin), params), params));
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
    public R list(@RequestParam Map<String, Object> params,YouxishipinEntity youxishipin,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date fabushijianstart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date fabushijianend,
                @RequestParam(required = false) Double thumbsupnumstart,
                @RequestParam(required = false) Double thumbsupnumend,
                @RequestParam(required = false) Double crazilynumstart,
                @RequestParam(required = false) Double crazilynumend,
                @RequestParam(required = false) Double discussnumstart,
                @RequestParam(required = false) Double discussnumend,
                @RequestParam(required = false) Double storeupnumstart,
                @RequestParam(required = false) Double storeupnumend,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<YouxishipinEntity> ew = new EntityWrapper<YouxishipinEntity>();
        if(fabushijianstart!=null) ew.ge("fabushijian", fabushijianstart);
        if(fabushijianend!=null) ew.le("fabushijian", fabushijianend);
        if(thumbsupnumstart!=null) ew.ge("thumbsupnum", thumbsupnumstart);
        if(thumbsupnumend!=null) ew.le("thumbsupnum", thumbsupnumend);
        if(crazilynumstart!=null) ew.ge("crazilynum", crazilynumstart);
        if(crazilynumend!=null) ew.le("crazilynum", crazilynumend);
        if(discussnumstart!=null) ew.ge("discussnum", discussnumstart);
        if(discussnumend!=null) ew.le("discussnum", discussnumend);
        if(storeupnumstart!=null) ew.ge("storeupnum", storeupnumstart);
        if(storeupnumend!=null) ew.le("storeupnum", storeupnumend);

        //查询结果
		PageUtils page = youxishipinService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, youxishipin), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( YouxishipinEntity youxishipin){
       	EntityWrapper<YouxishipinEntity> ew = new EntityWrapper<YouxishipinEntity>();
      	ew.allEq(MPUtil.allEQMapPre( youxishipin, "youxishipin"));
        return R.ok().put("data", youxishipinService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(YouxishipinEntity youxishipin){
        EntityWrapper< YouxishipinEntity> ew = new EntityWrapper< YouxishipinEntity>();
 		ew.allEq(MPUtil.allEQMapPre( youxishipin, "youxishipin"));
		YouxishipinView youxishipinView =  youxishipinService.selectView(ew);
		return R.ok("查询游戏视频成功").put("data", youxishipinView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        YouxishipinEntity youxishipin = youxishipinService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(youxishipin,deSens);
        return R.ok().put("data", youxishipin);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        YouxishipinEntity youxishipin = youxishipinService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(youxishipin,deSens);
        return R.ok().put("data", youxishipin);
    }



    /**
     * 赞或踩
     */
    @RequestMapping("/thumbsup/{id}")
    public R vote(@PathVariable("id") String id,String type){
        YouxishipinEntity youxishipin = youxishipinService.selectById(id);
        if(type.equals("1")) {
        	youxishipin.setThumbsupnum(youxishipin.getThumbsupnum()+1);
        } else {
        	youxishipin.setCrazilynum(youxishipin.getCrazilynum()+1);
        }
        youxishipinService.updateById(youxishipin);
        return R.ok("投票成功");
    }

    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody YouxishipinEntity youxishipin, HttpServletRequest request){
        //ValidatorUtils.validateEntity(youxishipin);
        youxishipinService.insert(youxishipin);
        return R.ok().put("data",youxishipin.getId());
    }

    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody YouxishipinEntity youxishipin, HttpServletRequest request){
        //ValidatorUtils.validateEntity(youxishipin);
        youxishipinService.insert(youxishipin);
        return R.ok().put("data",youxishipin.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody YouxishipinEntity youxishipin, HttpServletRequest request){
        //ValidatorUtils.validateEntity(youxishipin);
        //全部更新
        youxishipinService.updateById(youxishipin);
        return R.ok();
    }

    /**
     * 审核
     */
    @RequestMapping("/shBatch")
    @Transactional
    public R update(@RequestBody Long[] ids, @RequestParam String sfsh, @RequestParam String shhf){
        List<YouxishipinEntity> list = new ArrayList<YouxishipinEntity>();
        for(Long id : ids) {
            YouxishipinEntity youxishipin = youxishipinService.selectById(id);
            youxishipin.setSfsh(sfsh);
            youxishipin.setShhf(shhf);
            list.add(youxishipin);
        }
        youxishipinService.updateBatchById(list);
        return R.ok();
    }




    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        youxishipinService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }










}
