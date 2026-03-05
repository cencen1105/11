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


import com.dao.DiscussyouxishipinDao;
import com.entity.DiscussyouxishipinEntity;
import com.service.DiscussyouxishipinService;
import com.entity.vo.DiscussyouxishipinVO;
import com.entity.view.DiscussyouxishipinView;

@Service("discussyouxishipinService")
public class DiscussyouxishipinServiceImpl extends ServiceImpl<DiscussyouxishipinDao, DiscussyouxishipinEntity> implements DiscussyouxishipinService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<DiscussyouxishipinEntity> page = this.selectPage(
                new Query<DiscussyouxishipinEntity>(params).getPage(),
                new EntityWrapper<DiscussyouxishipinEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<DiscussyouxishipinEntity> wrapper) {
		  Page<DiscussyouxishipinView> page =new Query<DiscussyouxishipinView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<DiscussyouxishipinVO> selectListVO(Wrapper<DiscussyouxishipinEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public DiscussyouxishipinVO selectVO(Wrapper<DiscussyouxishipinEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<DiscussyouxishipinView> selectListView(Wrapper<DiscussyouxishipinEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public DiscussyouxishipinView selectView(Wrapper<DiscussyouxishipinEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
