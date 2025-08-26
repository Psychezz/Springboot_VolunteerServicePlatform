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
 * 积分徽章
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2025-06-02 18:51:02
 */
@TableName("jifenhuizhang")
public class JifenhuizhangEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public JifenhuizhangEntity() {
		
	}
	
	public JifenhuizhangEntity(T t) {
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
				
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd")
	@DateTimeFormat 		
	private Date fabushijian;
	
	/**
	 * 兑换详情
	 */
					
	private String duihuanxiangqing;
	
	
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
