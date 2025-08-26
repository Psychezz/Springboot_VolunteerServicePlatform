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


import com.dao.FankuijianyiDao;
import com.entity.FankuijianyiEntity;
import com.service.FankuijianyiService;
import com.entity.vo.FankuijianyiVO;
import com.entity.view.FankuijianyiView;

@Service("fankuijianyiService")
public class FankuijianyiServiceImpl extends ServiceImpl<FankuijianyiDao, FankuijianyiEntity> implements FankuijianyiService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<FankuijianyiEntity> page = this.selectPage(
                new Query<FankuijianyiEntity>(params).getPage(),
                new EntityWrapper<FankuijianyiEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<FankuijianyiEntity> wrapper) {
		  Page<FankuijianyiView> page =new Query<FankuijianyiView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<FankuijianyiVO> selectListVO(Wrapper<FankuijianyiEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public FankuijianyiVO selectVO(Wrapper<FankuijianyiEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<FankuijianyiView> selectListView(Wrapper<FankuijianyiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public FankuijianyiView selectView(Wrapper<FankuijianyiEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
