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


import com.dao.DiscussyouxisaishiDao;
import com.entity.DiscussyouxisaishiEntity;
import com.service.DiscussyouxisaishiService;
import com.entity.vo.DiscussyouxisaishiVO;
import com.entity.view.DiscussyouxisaishiView;

@Service("discussyouxisaishiService")
public class DiscussyouxisaishiServiceImpl extends ServiceImpl<DiscussyouxisaishiDao, DiscussyouxisaishiEntity> implements DiscussyouxisaishiService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<DiscussyouxisaishiEntity> page = this.selectPage(
                new Query<DiscussyouxisaishiEntity>(params).getPage(),
                new EntityWrapper<DiscussyouxisaishiEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<DiscussyouxisaishiEntity> wrapper) {
		  Page<DiscussyouxisaishiView> page =new Query<DiscussyouxisaishiView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<DiscussyouxisaishiVO> selectListVO(Wrapper<DiscussyouxisaishiEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public DiscussyouxisaishiVO selectVO(Wrapper<DiscussyouxisaishiEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<DiscussyouxisaishiView> selectListView(Wrapper<DiscussyouxisaishiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public DiscussyouxisaishiView selectView(Wrapper<DiscussyouxisaishiEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
