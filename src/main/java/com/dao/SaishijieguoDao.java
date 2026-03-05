package com.dao;

import com.entity.SaishijieguoEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.SaishijieguoVO;
import com.entity.view.SaishijieguoView;


/**
 * 赛事结果
 * 
 * @author 
 * @email 
 * @date 2025-12-24 17:08:15
 */
public interface SaishijieguoDao extends BaseMapper<SaishijieguoEntity> {
	
	List<SaishijieguoVO> selectListVO(@Param("ew") Wrapper<SaishijieguoEntity> wrapper);
	
	SaishijieguoVO selectVO(@Param("ew") Wrapper<SaishijieguoEntity> wrapper);
	
	List<SaishijieguoView> selectListView(@Param("ew") Wrapper<SaishijieguoEntity> wrapper);

	List<SaishijieguoView> selectListView(Pagination page,@Param("ew") Wrapper<SaishijieguoEntity> wrapper);

	
	SaishijieguoView selectView(@Param("ew") Wrapper<SaishijieguoEntity> wrapper);
	

}
