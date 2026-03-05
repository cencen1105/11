package com.dao;

import com.entity.YouxishipinEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.YouxishipinVO;
import com.entity.view.YouxishipinView;


/**
 * 游戏视频
 * 
 * @author 
 * @email 
 * @date 2025-12-24 17:08:15
 */
public interface YouxishipinDao extends BaseMapper<YouxishipinEntity> {
	
	List<YouxishipinVO> selectListVO(@Param("ew") Wrapper<YouxishipinEntity> wrapper);
	
	YouxishipinVO selectVO(@Param("ew") Wrapper<YouxishipinEntity> wrapper);
	
	List<YouxishipinView> selectListView(@Param("ew") Wrapper<YouxishipinEntity> wrapper);

	List<YouxishipinView> selectListView(Pagination page,@Param("ew") Wrapper<YouxishipinEntity> wrapper);

	
	YouxishipinView selectView(@Param("ew") Wrapper<YouxishipinEntity> wrapper);
	

}
