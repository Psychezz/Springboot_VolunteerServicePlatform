package com.entity.view;

import com.entity.ZhiyuanzhehuodongEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.utils.EncryptUtil;
 

/**
 * 志愿者活动
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2025-06-02 18:51:02
 */
@TableName("zhiyuanzhehuodong")
public class ZhiyuanzhehuodongView  extends ZhiyuanzhehuodongEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public ZhiyuanzhehuodongView(){
	}
 
 	public ZhiyuanzhehuodongView(ZhiyuanzhehuodongEntity zhiyuanzhehuodongEntity){
 	try {
			BeanUtils.copyProperties(this, zhiyuanzhehuodongEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
