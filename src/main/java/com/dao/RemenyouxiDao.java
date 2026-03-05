package com.dao;

import com.entity.RemenyouxiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.RemenyouxiVO;
import com.entity.view.RemenyouxiView;


/**
 * 热门游戏
 * 
 * @author 
 * @email 
 * @date 2025-12-24 17:08:14
 */
public interface RemenyouxiDao extends BaseMapper<RemenyouxiEntity> {
	
	List<RemenyouxiVO> selectListVO(@Param("ew") Wrapper<RemenyouxiEntity> wrapper);
	
	RemenyouxiVO selectVO(@Param("ew") Wrapper<RemenyouxiEntity> wrapper);
	
	List<RemenyouxiView> selectListView(@Param("ew") Wrapper<RemenyouxiEntity> wrapper);

	List<RemenyouxiView> selectListView(Pagination page,@Param("ew") Wrapper<RemenyouxiEntity> wrapper);

	
	RemenyouxiView selectView(@Param("ew") Wrapper<RemenyouxiEntity> wrapper);
	

    List<Map<String, Object>> selectValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<RemenyouxiEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<RemenyouxiEntity> wrapper);

    List<Map<String, Object>> selectGroup(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<RemenyouxiEntity> wrapper);



}
