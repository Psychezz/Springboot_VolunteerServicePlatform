package com.entity.view;

import com.entity.FankuijianyiEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.utils.EncryptUtil;
 

/**
 * 反馈建议
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2025-06-02 18:51:02
 */
@TableName("fankuijianyi")
public class FankuijianyiView  extends FankuijianyiEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public FankuijianyiView(){
	}
 
 	public FankuijianyiView(FankuijianyiEntity fankuijianyiEntity){
 	try {
			BeanUtils.copyProperties(this, fankuijianyiEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
