package com.dao;

import com.entity.DiscussyouxisaishiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.DiscussyouxisaishiVO;
import com.entity.view.DiscussyouxisaishiView;


/**
 * 游戏赛事评论
 * 
 * @author 
 * @email 
 * @date 2025-12-24 17:08:16
 */
public interface DiscussyouxisaishiDao extends BaseMapper<DiscussyouxisaishiEntity> {
	
	List<DiscussyouxisaishiVO> selectListVO(@Param("ew") Wrapper<DiscussyouxisaishiEntity> wrapper);
	
	DiscussyouxisaishiVO selectVO(@Param("ew") Wrapper<DiscussyouxisaishiEntity> wrapper);
	
	List<DiscussyouxisaishiView> selectListView(@Param("ew") Wrapper<DiscussyouxisaishiEntity> wrapper);

	List<DiscussyouxisaishiView> selectListView(Pagination page,@Param("ew") Wrapper<DiscussyouxisaishiEntity> wrapper);

	
	DiscussyouxisaishiView selectView(@Param("ew") Wrapper<DiscussyouxisaishiEntity> wrapper);
	

}
