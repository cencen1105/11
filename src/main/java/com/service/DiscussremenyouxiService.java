package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.DiscussremenyouxiEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.DiscussremenyouxiVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.DiscussremenyouxiView;


/**
 * 热门游戏评论
 *
 * @author 
 * @email 
 * @date 2025-12-24 17:08:16
 */
public interface DiscussremenyouxiService extends IService<DiscussremenyouxiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<DiscussremenyouxiVO> selectListVO(Wrapper<DiscussremenyouxiEntity> wrapper);
   	
   	DiscussremenyouxiVO selectVO(@Param("ew") Wrapper<DiscussremenyouxiEntity> wrapper);
   	
   	List<DiscussremenyouxiView> selectListView(Wrapper<DiscussremenyouxiEntity> wrapper);
   	
   	DiscussremenyouxiView selectView(@Param("ew") Wrapper<DiscussremenyouxiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<DiscussremenyouxiEntity> wrapper);

   	

}

