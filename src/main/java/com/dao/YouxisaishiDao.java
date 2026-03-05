package com.dao;

import com.entity.YouxisaishiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.YouxisaishiVO;
import com.entity.view.YouxisaishiView;


/**
 * 游戏赛事
 * 
 * @author 
 * @email 
 * @date 2025-12-24 17:08:14
 */
public interface YouxisaishiDao extends BaseMapper<YouxisaishiEntity> {
	
	List<YouxisaishiVO> selectListVO(@Param("ew") Wrapper<YouxisaishiEntity> wrapper);
	
	YouxisaishiVO selectVO(@Param("ew") Wrapper<YouxisaishiEntity> wrapper);
	
	List<YouxisaishiView> selectListView(@Param("ew") Wrapper<YouxisaishiEntity> wrapper);

	List<YouxisaishiView> selectListView(Pagination page,@Param("ew") Wrapper<YouxisaishiEntity> wrapper);

	
	YouxisaishiView selectView(@Param("ew") Wrapper<YouxisaishiEntity> wrapper);
	

}
