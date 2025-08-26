package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.JifenhuizhangEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.JifenhuizhangVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.JifenhuizhangView;


/**
 * 积分徽章
 *
 * @author 
 * @email 
 * @date 2025-06-02 18:51:02
 */
public interface JifenhuizhangService extends IService<JifenhuizhangEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<JifenhuizhangVO> selectListVO(Wrapper<JifenhuizhangEntity> wrapper);
   	
   	JifenhuizhangVO selectVO(@Param("ew") Wrapper<JifenhuizhangEntity> wrapper);
   	
   	List<JifenhuizhangView> selectListView(Wrapper<JifenhuizhangEntity> wrapper);
   	
   	JifenhuizhangView selectView(@Param("ew") Wrapper<JifenhuizhangEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<JifenhuizhangEntity> wrapper);

   	

}

