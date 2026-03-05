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


import com.dao.YouxishipinDao;
import com.entity.YouxishipinEntity;
import com.service.YouxishipinService;
import com.entity.vo.YouxishipinVO;
import com.entity.view.YouxishipinView;

@Service("youxishipinService")
public class YouxishipinServiceImpl extends ServiceImpl<YouxishipinDao, YouxishipinEntity> implements YouxishipinService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<YouxishipinEntity> page = this.selectPage(
                new Query<YouxishipinEntity>(params).getPage(),
                new EntityWrapper<YouxishipinEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<YouxishipinEntity> wrapper) {
		  Page<YouxishipinView> page =new Query<YouxishipinView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<YouxishipinVO> selectListVO(Wrapper<YouxishipinEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public YouxishipinVO selectVO(Wrapper<YouxishipinEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<YouxishipinView> selectListView(Wrapper<YouxishipinEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public YouxishipinView selectView(Wrapper<YouxishipinEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
