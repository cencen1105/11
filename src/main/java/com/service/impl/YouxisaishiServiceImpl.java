package com.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.utils.PageUtils;
import com.utils.Query;


import com.dao.YouxisaishiDao;
import com.entity.YouxisaishiEntity;
import com.service.YouxisaishiService;
import com.entity.vo.YouxisaishiVO;
import com.entity.view.YouxisaishiView;

@Service("youxisaishiService")
public class YouxisaishiServiceImpl extends ServiceImpl<YouxisaishiDao, YouxisaishiEntity> implements YouxisaishiService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<YouxisaishiEntity> page = this.selectPage(
                new Query<YouxisaishiEntity>(params).getPage(),
                new EntityWrapper<YouxisaishiEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<YouxisaishiEntity> wrapper) {
		  Page<YouxisaishiView> page =new Query<YouxisaishiView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<YouxisaishiVO> selectListVO(Wrapper<YouxisaishiEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public YouxisaishiVO selectVO(Wrapper<YouxisaishiEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<YouxisaishiView> selectListView(Wrapper<YouxisaishiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public YouxisaishiView selectView(Wrapper<YouxisaishiEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
