package com.dao;

import com.entity.DiscussyouxishipinEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.DiscussyouxishipinVO;
import com.entity.view.DiscussyouxishipinView;


/**
 * 游戏视频评论
 * 
 * @author 
 * @email 
 * @date 2025-12-24 17:08:16
 */
public interface DiscussyouxishipinDao extends BaseMapper<DiscussyouxishipinEntity> {
	
	List<DiscussyouxishipinVO> selectListVO(@Param("ew") Wrapper<DiscussyouxishipinEntity> wrapper);
	
	DiscussyouxishipinVO selectVO(@Param("ew") Wrapper<DiscussyouxishipinEntity> wrapper);
	
	List<DiscussyouxishipinView> selectListView(@Param("ew") Wrapper<DiscussyouxishipinEntity> wrapper);

	List<DiscussyouxishipinView> selectListView(Pagination page,@Param("ew") Wrapper<DiscussyouxishipinEntity> wrapper);

	
	DiscussyouxishipinView selectView(@Param("ew") Wrapper<DiscussyouxishipinEntity> wrapper);
	

}
