package com.entity.model;

import com.entity.JifenduihuanEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

/**
 * 积分兑换
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2025-06-02 18:51:02
 */
public class JifenduihuanModel  implements Serializable {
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
	 * 兑换数量
	 */
	
	private Integer huizhangshuliang;
		
	/**
	 * 所需积分
	 */
	
	private Integer suoxujifen;
		
	/**
	 * 总积分
	 */
	
	private Integer jifen;
		
	/**
	 * 兑换时间
	 */
		
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 
	private Date duihuanshijian;
		
	/**
	 * 备注
	 */
	
	private String beizhu;
		
	/**
	 * 志愿者账号
	 */
	
	private String zhiyuanzhezhanghao;
		
	/**
	 * 志愿者姓名
	 */
	
	private String zhiyuanzhexingming;
		
	/**
	 * 账户积分
	 */
	
	private Integer zhanghujifen;
				
	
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
	 * 设置：兑换数量
	 */
	 
	public void setHuizhangshuliang(Integer huizhangshuliang) {
		this.huizhangshuliang = huizhangshuliang;
	}
	
	/**
	 * 获取：兑换数量
	 */
	public Integer getHuizhangshuliang() {
		return huizhangshuliang;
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
	 * 设置：总积分
	 */
	 
	public void setJifen(Integer jifen) {
		this.jifen = jifen;
	}
	
	/**
	 * 获取：总积分
	 */
	public Integer getJifen() {
		return jifen;
	}
				
	
	/**
	 * 设置：兑换时间
	 */
	 
	public void setDuihuanshijian(Date duihuanshijian) {
		this.duihuanshijian = duihuanshijian;
	}
	
	/**
	 * 获取：兑换时间
	 */
	public Date getDuihuanshijian() {
		return duihuanshijian;
	}
				
	
	/**
	 * 设置：备注
	 */
	 
	public void setBeizhu(String beizhu) {
		this.beizhu = beizhu;
	}
	
	/**
	 * 获取：备注
	 */
	public String getBeizhu() {
		return beizhu;
	}
				
	
	/**
	 * 设置：志愿者账号
	 */
	 
	public void setZhiyuanzhezhanghao(String zhiyuanzhezhanghao) {
		this.zhiyuanzhezhanghao = zhiyuanzhezhanghao;
	}
	
	/**
	 * 获取：志愿者账号
	 */
	public String getZhiyuanzhezhanghao() {
		return zhiyuanzhezhanghao;
	}
				
	
	/**
	 * 设置：志愿者姓名
	 */
	 
	public void setZhiyuanzhexingming(String zhiyuanzhexingming) {
		this.zhiyuanzhexingming = zhiyuanzhexingming;
	}
	
	/**
	 * 获取：志愿者姓名
	 */
	public String getZhiyuanzhexingming() {
		return zhiyuanzhexingming;
	}
				
	
	/**
	 * 设置：账户积分
	 */
	 
	public void setZhanghujifen(Integer zhanghujifen) {
		this.zhanghujifen = zhanghujifen;
	}
	
	/**
	 * 获取：账户积分
	 */
	public Integer getZhanghujifen() {
		return zhanghujifen;
	}
			
}
