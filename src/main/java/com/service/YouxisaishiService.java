package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.YouxisaishiEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.YouxisaishiVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.YouxisaishiView;


/**
 * 游戏赛事
 *
 * @author 
 * @email 
 * @date 2025-12-24 17:08:14
 */
public interface YouxisaishiService extends IService<YouxisaishiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<YouxisaishiVO> selectListVO(Wrapper<YouxisaishiEntity> wrapper);
   	
   	YouxisaishiVO selectVO(@Param("ew") Wrapper<YouxisaishiEntity> wrapper);
   	
   	List<YouxisaishiView> selectListView(Wrapper<YouxisaishiEntity> wrapper);
   	
   	YouxisaishiView selectView(@Param("ew") Wrapper<YouxisaishiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<YouxisaishiEntity> wrapper);

   	

}

