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


import com.dao.DiscussremenyouxiDao;
import com.entity.DiscussremenyouxiEntity;
import com.service.DiscussremenyouxiService;
import com.entity.vo.DiscussremenyouxiVO;
import com.entity.view.DiscussremenyouxiView;

@Service("discussremenyouxiService")
public class DiscussremenyouxiServiceImpl extends ServiceImpl<DiscussremenyouxiDao, DiscussremenyouxiEntity> implements DiscussremenyouxiService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<DiscussremenyouxiEntity> page = this.selectPage(
                new Query<DiscussremenyouxiEntity>(params).getPage(),
                new EntityWrapper<DiscussremenyouxiEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<DiscussremenyouxiEntity> wrapper) {
		  Page<DiscussremenyouxiView> page =new Query<DiscussremenyouxiView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<DiscussremenyouxiVO> selectListVO(Wrapper<DiscussremenyouxiEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public DiscussremenyouxiVO selectVO(Wrapper<DiscussremenyouxiEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<DiscussremenyouxiView> selectListView(Wrapper<DiscussremenyouxiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public DiscussremenyouxiView selectView(Wrapper<DiscussremenyouxiEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
