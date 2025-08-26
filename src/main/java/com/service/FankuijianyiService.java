package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.FankuijianyiEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.FankuijianyiVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.FankuijianyiView;


/**
 * 反馈建议
 *
 * @author 
 * @email 
 * @date 2025-06-02 18:51:02
 */
public interface FankuijianyiService extends IService<FankuijianyiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<FankuijianyiVO> selectListVO(Wrapper<FankuijianyiEntity> wrapper);
   	
   	FankuijianyiVO selectVO(@Param("ew") Wrapper<FankuijianyiEntity> wrapper);
   	
   	List<FankuijianyiView> selectListView(Wrapper<FankuijianyiEntity> wrapper);
   	
   	FankuijianyiView selectView(@Param("ew") Wrapper<FankuijianyiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<FankuijianyiEntity> wrapper);

   	

}

