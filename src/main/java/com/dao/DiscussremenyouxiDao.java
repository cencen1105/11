package com.dao;

import com.entity.DiscussremenyouxiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.DiscussremenyouxiVO;
import com.entity.view.DiscussremenyouxiView;


/**
 * 热门游戏评论
 * 
 * @author 
 * @email 
 * @date 2025-12-24 17:08:16
 */
public interface DiscussremenyouxiDao extends BaseMapper<DiscussremenyouxiEntity> {
	
	List<DiscussremenyouxiVO> selectListVO(@Param("ew") Wrapper<DiscussremenyouxiEntity> wrapper);
	
	DiscussremenyouxiVO selectVO(@Param("ew") Wrapper<DiscussremenyouxiEntity> wrapper);
	
	List<DiscussremenyouxiView> selectListView(@Param("ew") Wrapper<DiscussremenyouxiEntity> wrapper);

	List<DiscussremenyouxiView> selectListView(Pagination page,@Param("ew") Wrapper<DiscussremenyouxiEntity> wrapper);

	
	DiscussremenyouxiView selectView(@Param("ew") Wrapper<DiscussremenyouxiEntity> wrapper);
	

}
