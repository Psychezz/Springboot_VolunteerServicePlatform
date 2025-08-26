package com.entity.model;

import com.entity.JifenhuizhangEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

/**
 * 积分徽章
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2025-06-02 18:51:02
 */
public class JifenhuizhangModel  implements Serializable {
	private static final long serialVersionUID = 1L;

	 			
	/**
	 * 徽章名称
	 */
	
	private String huizhangmingcheng;
		
	/**
	 * 徽章图片
	 */
	
	private String huizhangtupian;
		
	/**
	 * 所需积分
	 */
	
	private Integer suoxujifen;
		
	/**
	 * 徽章数量
	 */
	
	private Integer huizhangshuliang;
		
	/**
	 * 截止时间
	 */
		
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 
	private Date jiezhishijian;
		
	/**
	 * 发布时间
	 */
		
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 
	private Date fabushijian;
		
	/**
	 * 兑换详情
	 */
	
	private String duihuanxiangqing;
				
	
	/**
	 * 设置：徽章名称
	 */
	 
	public void setHuizhangmingcheng(String huizhangmingcheng) {
		this.huizhangmingcheng = huizhangmingcheng;
	}
	
	/**
	 * 获取：徽章名称
	 */
	public String getHuizhangmingcheng() {
		return huizhangmingcheng;
	}
				
	
	/**
	 * 设置：徽章图片
	 */
	 
	public void setHuizhangtupian(String huizhangtupian) {
		this.huizhangtupian = huizhangtupian;
	}
	
	/**
	 * 获取：徽章图片
	 */
	public String getHuizhangtupian() {
		return huizhangtupian;
	}
				
	
	/**
	 * 设置：所需积分
	 */
	 
	public void setSuoxujifen(Integer suoxujifen) {
		this.suoxujifen = suoxujifen;
	}
	
	/**
	 * 获取：所需积分
	 */
	public Integer getSuoxujifen() {
		return suoxujifen;
	}
				
	
	/**
	 * 设置：徽章数量
	 */
	 
	public void setHuizhangshuliang(Integer huizhangshuliang) {
		this.huizhangshuliang = huizhangshuliang;
	}
	
	/**
	 * 获取：徽章数量
	 */
	public Integer getHuizhangshuliang() {
		return huizhangshuliang;
	}
				
	
	/**
	 * 设置：截止时间
	 */
	 
	public void setJiezhishijian(Date jiezhishijian) {
		this.jiezhishijian = jiezhishijian;
	}
	
	/**
	 * 获取：截止时间
	 */
	public Date getJiezhishijian() {
		return jiezhishijian;
	}
				
	
	/**
	 * 设置：发布时间
	 */
	 
	public void setFabushijian(Date fabushijian) {
		this.fabushijian = fabushijian;
	}
	
	/**
	 * 获取：发布时间
	 */
	public Date getFabushijian() {
		return fabushijian;
	}
				
	
	/**
	 * 设置：兑换详情
	 */
	 
	public void setDuihuanxiangqing(String duihuanxiangqing) {
		this.duihuanxiangqing = duihuanxiangqing;
	}
	
	/**
	 * 获取：兑换详情
	 */
	public String getDuihuanxiangqing() {
		return duihuanxiangqing;
	}
			
}
