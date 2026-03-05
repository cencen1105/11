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


import com.dao.RemenyouxiDao;
import com.entity.RemenyouxiEntity;
import com.service.RemenyouxiService;
import com.entity.vo.RemenyouxiVO;
import com.entity.view.RemenyouxiView;

@Service("remenyouxiService")
public class RemenyouxiServiceImpl extends ServiceImpl<RemenyouxiDao, RemenyouxiEntity> implements RemenyouxiService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<RemenyouxiEntity> page = this.selectPage(
                new Query<RemenyouxiEntity>(params).getPage(),
                new EntityWrapper<RemenyouxiEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<RemenyouxiEntity> wrapper) {
		  Page<RemenyouxiView> page =new Query<RemenyouxiView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<RemenyouxiVO> selectListVO(Wrapper<RemenyouxiEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public RemenyouxiVO selectVO(Wrapper<RemenyouxiEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<RemenyouxiView> selectListView(Wrapper<RemenyouxiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public RemenyouxiView selectView(Wrapper<RemenyouxiEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}

    @Override
    public List<Map<String, Object>> selectValue(Map<String, Object> params, Wrapper<RemenyouxiEntity> wrapper) {
        return baseMapper.selectValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params, Wrapper<RemenyouxiEntity> wrapper) {
        return baseMapper.selectTimeStatValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectGroup(Map<String, Object> params, Wrapper<RemenyouxiEntity> wrapper) {
        return baseMapper.selectGroup(params, wrapper);
    }




}
