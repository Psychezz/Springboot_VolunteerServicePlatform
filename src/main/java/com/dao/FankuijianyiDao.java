package com.dao;

import com.entity.FankuijianyiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.FankuijianyiVO;
import com.entity.view.FankuijianyiView;


/**
 * 反馈建议
 * 
 * @author 
 * @email 
 * @date 2025-06-02 18:51:02
 */
public interface FankuijianyiDao extends BaseMapper<FankuijianyiEntity> {
	
	List<FankuijianyiVO> selectListVO(@Param("ew") Wrapper<FankuijianyiEntity> wrapper);
	
	FankuijianyiVO selectVO(@Param("ew") Wrapper<FankuijianyiEntity> wrapper);
	
	List<FankuijianyiView> selectListView(@Param("ew") Wrapper<FankuijianyiEntity> wrapper);

	List<FankuijianyiView> selectListView(Pagination page,@Param("ew") Wrapper<FankuijianyiEntity> wrapper);

	
	FankuijianyiView selectView(@Param("ew") Wrapper<FankuijianyiEntity> wrapper);
	

}
