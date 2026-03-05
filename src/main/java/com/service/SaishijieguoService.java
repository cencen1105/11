package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.SaishijieguoEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.SaishijieguoVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.SaishijieguoView;


/**
 * 赛事结果
 *
 * @author 
 * @email 
 * @date 2025-12-24 17:08:15
 */
public interface SaishijieguoService extends IService<SaishijieguoEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<SaishijieguoVO> selectListVO(Wrapper<SaishijieguoEntity> wrapper);
   	
   	SaishijieguoVO selectVO(@Param("ew") Wrapper<SaishijieguoEntity> wrapper);
   	
   	List<SaishijieguoView> selectListView(Wrapper<SaishijieguoEntity> wrapper);
   	
   	SaishijieguoView selectView(@Param("ew") Wrapper<SaishijieguoEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<SaishijieguoEntity> wrapper);

   	

}

