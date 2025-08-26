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


import com.dao.JifenhuizhangDao;
import com.entity.JifenhuizhangEntity;
import com.service.JifenhuizhangService;
import com.entity.vo.JifenhuizhangVO;
import com.entity.view.JifenhuizhangView;

@Service("jifenhuizhangService")
public class JifenhuizhangServiceImpl extends ServiceImpl<JifenhuizhangDao, JifenhuizhangEntity> implements JifenhuizhangService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<JifenhuizhangEntity> page = this.selectPage(
                new Query<JifenhuizhangEntity>(params).getPage(),
                new EntityWrapper<JifenhuizhangEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<JifenhuizhangEntity> wrapper) {
		  Page<JifenhuizhangView> page =new Query<JifenhuizhangView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<JifenhuizhangVO> selectListVO(Wrapper<JifenhuizhangEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public JifenhuizhangVO selectVO(Wrapper<JifenhuizhangEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<JifenhuizhangView> selectListView(Wrapper<JifenhuizhangEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public JifenhuizhangView selectView(Wrapper<JifenhuizhangEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
