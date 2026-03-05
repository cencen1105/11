package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.RemenyouxiEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.RemenyouxiVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.RemenyouxiView;


/**
 * 热门游戏
 *
 * @author 
 * @email 
 * @date 2025-12-24 17:08:14
 */
public interface RemenyouxiService extends IService<RemenyouxiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<RemenyouxiVO> selectListVO(Wrapper<RemenyouxiEntity> wrapper);
   	
   	RemenyouxiVO selectVO(@Param("ew") Wrapper<RemenyouxiEntity> wrapper);
   	
   	List<RemenyouxiView> selectListView(Wrapper<RemenyouxiEntity> wrapper);
   	
   	RemenyouxiView selectView(@Param("ew") Wrapper<RemenyouxiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<RemenyouxiEntity> wrapper);

   	

    List<Map<String, Object>> selectValue(Map<String, Object> params,Wrapper<RemenyouxiEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params,Wrapper<RemenyouxiEntity> wrapper);

    List<Map<String, Object>> selectGroup(Map<String, Object> params,Wrapper<RemenyouxiEntity> wrapper);



}

