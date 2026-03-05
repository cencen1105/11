package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.DiscussyouxishipinEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.DiscussyouxishipinVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.DiscussyouxishipinView;


/**
 * 游戏视频评论
 *
 * @author 
 * @email 
 * @date 2025-12-24 17:08:16
 */
public interface DiscussyouxishipinService extends IService<DiscussyouxishipinEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<DiscussyouxishipinVO> selectListVO(Wrapper<DiscussyouxishipinEntity> wrapper);
   	
   	DiscussyouxishipinVO selectVO(@Param("ew") Wrapper<DiscussyouxishipinEntity> wrapper);
   	
   	List<DiscussyouxishipinView> selectListView(Wrapper<DiscussyouxishipinEntity> wrapper);
   	
   	DiscussyouxishipinView selectView(@Param("ew") Wrapper<DiscussyouxishipinEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<DiscussyouxishipinEntity> wrapper);

   	

}

