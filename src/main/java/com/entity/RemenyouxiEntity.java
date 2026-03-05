package com.entity;

import com.baomidou.mybatisplus.annotations.TableId;
import com.baomidou.mybatisplus.annotations.TableName;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.BeansException;
import org.springframework.format.annotation.DateTimeFormat;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.baomidou.mybatisplus.annotations.TableField;
import com.baomidou.mybatisplus.enums.FieldFill;
import com.baomidou.mybatisplus.enums.IdType;


/**
 * 热门游戏
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2025-12-24 17:08:14
 */
@TableName("remenyouxi")
public class RemenyouxiEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public RemenyouxiEntity() {
		
	}
	
	public RemenyouxiEntity(T t) {
		try {
			BeanUtils.copyProperties(this, t);
		} catch (BeansException e) {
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
	 * 游戏名称
	 */
					
	private String youximingcheng;
	
	/**
	 * 游戏类型
	 */
					
	private String youxileixing;
	
	/**
	 * 游戏版本
	 */
					
	private String youxibanben;
	
	/**
	 * 开发商
	 */
					
	private String kaifashang;
	
	/**
	 * 收费模式
	 */
					
	private String shoufeimoshi;
	
	/**
	 * 运行设备
	 */
					
	private String yunxingshebei;
	
	/**
	 * 游戏玩法
	 */
					
	private String youxiwanfa;
	
	/**
	 * 游戏图片
	 */
					
	private String youxitupian;
	
	/**
	 * 游戏视频
	 */
					
	private String youxishipin;
	
	/**
	 * 发布日期
	 */
				
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd")
	@DateTimeFormat 		
	private Date faburiqi;
	
	/**
	 * 赞
	 */
					
	private Integer thumbsupnum;
	
	/**
	 * 踩
	 */
					
	private Integer crazilynum;
	
	/**
	 * 最近点击时间
	 */
				
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 		
	private Date clicktime;
	
	/**
	 * 点击次数
	 */
					
	private Integer clicknum;
	
	/**
	 * 评论数
	 */
					
	private Integer discussnum;
	
	/**
	 * 评分
	 */
					
	private Double totalscore;
	
	/**
	 * 收藏数
	 */
					
	private Integer storeupnum;
	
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
	 * 设置：游戏名称
	 */
	public void setYouximingcheng(String youximingcheng) {
		this.youximingcheng = youximingcheng;
	}
	/**
	 * 获取：游戏名称
	 */
	public String getYouximingcheng() {
		return youximingcheng;
	}
	/**
	 * 设置：游戏类型
	 */
	public void setYouxileixing(String youxileixing) {
		this.youxileixing = youxileixing;
	}
	/**
	 * 获取：游戏类型
	 */
	public String getYouxileixing() {
		return youxileixing;
	}
	/**
	 * 设置：游戏版本
	 */
	public void setYouxibanben(String youxibanben) {
		this.youxibanben = youxibanben;
	}
	/**
	 * 获取：游戏版本
	 */
	public String getYouxibanben() {
		return youxibanben;
	}
	/**
	 * 设置：开发商
	 */
	public void setKaifashang(String kaifashang) {
		this.kaifashang = kaifashang;
	}
	/**
	 * 获取：开发商
	 */
	public String getKaifashang() {
		return kaifashang;
	}
	/**
	 * 设置：收费模式
	 */
	public void setShoufeimoshi(String shoufeimoshi) {
		this.shoufeimoshi = shoufeimoshi;
	}
	/**
	 * 获取：收费模式
	 */
	public String getShoufeimoshi() {
		return shoufeimoshi;
	}
	/**
	 * 设置：运行设备
	 */
	public void setYunxingshebei(String yunxingshebei) {
		this.yunxingshebei = yunxingshebei;
	}
	/**
	 * 获取：运行设备
	 */
	public String getYunxingshebei() {
		return yunxingshebei;
	}
	/**
	 * 设置：游戏玩法
	 */
	public void setYouxiwanfa(String youxiwanfa) {
		this.youxiwanfa = youxiwanfa;
	}
	/**
	 * 获取：游戏玩法
	 */
	public String getYouxiwanfa() {
		return youxiwanfa;
	}
	/**
	 * 设置：游戏图片
	 */
	public void setYouxitupian(String youxitupian) {
		this.youxitupian = youxitupian;
	}
	/**
	 * 获取：游戏图片
	 */
	public String getYouxitupian() {
		return youxitupian;
	}
	/**
	 * 设置：游戏视频
	 */
	public void setYouxishipin(String youxishipin) {
		this.youxishipin = youxishipin;
	}
	/**
	 * 获取：游戏视频
	 */
	public String getYouxishipin() {
		return youxishipin;
	}
	/**
	 * 设置：发布日期
	 */
	public void setFaburiqi(Date faburiqi) {
		this.faburiqi = faburiqi;
	}
	/**
	 * 获取：发布日期
	 */
	public Date getFaburiqi() {
		return faburiqi;
	}
	/**
	 * 设置：赞
	 */
	public void setThumbsupnum(Integer thumbsupnum) {
		this.thumbsupnum = thumbsupnum;
	}
	/**
	 * 获取：赞
	 */
	public Integer getThumbsupnum() {
		return thumbsupnum;
	}
	/**
	 * 设置：踩
	 */
	public void setCrazilynum(Integer crazilynum) {
		this.crazilynum = crazilynum;
	}
	/**
	 * 获取：踩
	 */
	public Integer getCrazilynum() {
		return crazilynum;
	}
	/**
	 * 设置：最近点击时间
	 */
	public void setClicktime(Date clicktime) {
		this.clicktime = clicktime;
	}
	/**
	 * 获取：最近点击时间
	 */
	public Date getClicktime() {
		return clicktime;
	}
	/**
	 * 设置：点击次数
	 */
	public void setClicknum(Integer clicknum) {
		this.clicknum = clicknum;
	}
	/**
	 * 获取：点击次数
	 */
	public Integer getClicknum() {
		return clicknum;
	}
	/**
	 * 设置：评论数
	 */
	public void setDiscussnum(Integer discussnum) {
		this.discussnum = discussnum;
	}
	/**
	 * 获取：评论数
	 */
	public Integer getDiscussnum() {
		return discussnum;
	}
	/**
	 * 设置：评分
	 */
	public void setTotalscore(Double totalscore) {
		this.totalscore = totalscore;
	}
	/**
	 * 获取：评分
	 */
	public Double getTotalscore() {
		return totalscore;
	}
	/**
	 * 设置：收藏数
	 */
	public void setStoreupnum(Integer storeupnum) {
		this.storeupnum = storeupnum;
	}
	/**
	 * 获取：收藏数
	 */
	public Integer getStoreupnum() {
		return storeupnum;
	}
}
