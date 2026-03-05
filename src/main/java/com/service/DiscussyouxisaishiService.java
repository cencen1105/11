package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.DiscussyouxisaishiEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.DiscussyouxisaishiVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.DiscussyouxisaishiView;


/**
 * 游戏赛事评论
 *
 * @author 
 * @email 
 * @date 2025-12-24 17:08:16
 */
public interface DiscussyouxisaishiService extends IService<DiscussyouxisaishiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<DiscussyouxisaishiVO> selectListVO(Wrapper<DiscussyouxisaishiEntity> wrapper);
   	
   	DiscussyouxisaishiVO selectVO(@Param("ew") Wrapper<DiscussyouxisaishiEntity> wrapper);
   	
   	List<DiscussyouxisaishiView> selectListView(Wrapper<DiscussyouxisaishiEntity> wrapper);
   	
   	DiscussyouxisaishiView selectView(@Param("ew") Wrapper<DiscussyouxisaishiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<DiscussyouxisaishiEntity> wrapper);

   	

}

