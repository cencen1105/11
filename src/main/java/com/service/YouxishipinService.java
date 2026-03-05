package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.YouxishipinEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.YouxishipinVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.YouxishipinView;


/**
 * 游戏视频
 *
 * @author 
 * @email 
 * @date 2025-12-24 17:08:15
 */
public interface YouxishipinService extends IService<YouxishipinEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<YouxishipinVO> selectListVO(Wrapper<YouxishipinEntity> wrapper);
   	
   	YouxishipinVO selectVO(@Param("ew") Wrapper<YouxishipinEntity> wrapper);
   	
   	List<YouxishipinView> selectListView(Wrapper<YouxishipinEntity> wrapper);
   	
   	YouxishipinView selectView(@Param("ew") Wrapper<YouxishipinEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<YouxishipinEntity> wrapper);

   	

}

