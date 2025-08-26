package com.dao;

import com.entity.JifenhuizhangEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.JifenhuizhangVO;
import com.entity.view.JifenhuizhangView;


/**
 * 积分徽章
 * 
 * @author 
 * @email 
 * @date 2025-06-02 18:51:02
 */
public interface JifenhuizhangDao extends BaseMapper<JifenhuizhangEntity> {
	
	List<JifenhuizhangVO> selectListVO(@Param("ew") Wrapper<JifenhuizhangEntity> wrapper);
	
	JifenhuizhangVO selectVO(@Param("ew") Wrapper<JifenhuizhangEntity> wrapper);
	
	List<JifenhuizhangView> selectListView(@Param("ew") Wrapper<JifenhuizhangEntity> wrapper);

	List<JifenhuizhangView> selectListView(Pagination page,@Param("ew") Wrapper<JifenhuizhangEntity> wrapper);

	
	JifenhuizhangView selectView(@Param("ew") Wrapper<JifenhuizhangEntity> wrapper);
	

}
