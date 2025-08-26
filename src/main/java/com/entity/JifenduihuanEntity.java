package com.entity;

import com.baomidou.mybatisplus.annotations.TableId;
import com.baomidou.mybatisplus.annotations.TableName;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.lang.reflect.InvocationTargetException;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.beanutils.BeanUtils;
import com.baomidou.mybatisplus.annotations.TableField;
import com.baomidou.mybatisplus.enums.FieldFill;
import com.baomidou.mybatisplus.enums.IdType;


/**
 * 积分兑换
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2025-06-02 18:51:02
 */
@TableName("jifenduihuan")
public class JifenduihuanEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public JifenduihuanEntity() {
		
	}
	
	public JifenduihuanEntity(T t) {
		try {
			BeanUtils.copyProperties(this, t);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	/**
	 * 主键id
	 */
    @TableId(type = IdType.AUTO)
	private Long id;
	/**
	 * 徽章编号
	 */
					
	private String huizhangbianhao;
	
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
				
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd")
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
	
	
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date addtime;

	public Date getAddtime() {
		return addtime;
	}
	public void setAddtime(Date addtime) {
		this.addtime = addtime;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}
	/**
	 * 设置：徽章编号
	 */
	public void setHuizhangbianhao(String huizhangbianhao) {
		this.huizhangbianhao = huizhangbianhao;
	}
	/**
	 * 获取：徽章编号
	 */
	public String getHuizhangbianhao() {
		return huizhangbianhao;
	}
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
