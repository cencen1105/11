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


import com.dao.SaishijieguoDao;
import com.entity.SaishijieguoEntity;
import com.service.SaishijieguoService;
import com.entity.vo.SaishijieguoVO;
import com.entity.view.SaishijieguoView;

@Service("saishijieguoService")
public class SaishijieguoServiceImpl extends ServiceImpl<SaishijieguoDao, SaishijieguoEntity> implements SaishijieguoService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<SaishijieguoEntity> page = this.selectPage(
                new Query<SaishijieguoEntity>(params).getPage(),
                new EntityWrapper<SaishijieguoEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<SaishijieguoEntity> wrapper) {
		  Page<SaishijieguoView> page =new Query<SaishijieguoView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<SaishijieguoVO> selectListVO(Wrapper<SaishijieguoEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public SaishijieguoVO selectVO(Wrapper<SaishijieguoEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<SaishijieguoView> selectListView(Wrapper<SaishijieguoEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public SaishijieguoView selectView(Wrapper<SaishijieguoEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
