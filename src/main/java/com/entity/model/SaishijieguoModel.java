package com.entity.model;

import com.entity.SaishijieguoEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

/**
 * 赛事结果
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2025-12-24 17:08:15
 */
public class SaishijieguoModel  implements Serializable {
	private static final long serialVersionUID = 1L;

	 			
	/**
	 * 赛事内容
	 */
	
	private String saishineirong;
		
	/**
	 * 比赛地点
	 */
	
	private String bisaididian;
		
	/**
	 * 比赛时间
	 */
	
	private String bisaishijian;
		
	/**
	 * 赛事图片
	 */
	
	private String saishitupian;
		
	/**
	 * 比赛排名
	 */
	
	private Integer bisaipaiming;
		
	/**
	 * 比赛奖品
	 */
	
	private String bisaijiangpin;
		
	/**
	 * 录入时间
	 */
		
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 
	private Date lurushijian;
		
	/**
	 * 账号
	 */
	
	private String zhanghao;
		
	/**
	 * 姓名
	 */
	
	private String xingming;
				
	
	/**
	 * 设置：赛事内容
	 */
	 
	public void setSaishineirong(String saishineirong) {
		this.saishineirong = saishineirong;
	}
	
	/**
	 * 获取：赛事内容
	 */
	public String getSaishineirong() {
		return saishineirong;
	}
				
	
	/**
	 * 设置：比赛地点
	 */
	 
	public void setBisaididian(String bisaididian) {
		this.bisaididian = bisaididian;
	}
	
	/**
	 * 获取：比赛地点
	 */
	public String getBisaididian() {
		return bisaididian;
	}
				
	
	/**
	 * 设置：比赛时间
	 */
	 
	public void setBisaishijian(String bisaishijian) {
		this.bisaishijian = bisaishijian;
	}
	
	/**
	 * 获取：比赛时间
	 */
	public String getBisaishijian() {
		return bisaishijian;
	}
				
	
	/**
	 * 设置：赛事图片
	 */
	 
	public void setSaishitupian(String saishitupian) {
		this.saishitupian = saishitupian;
	}
	
	/**
	 * 获取：赛事图片
	 */
	public String getSaishitupian() {
		return saishitupian;
	}
				
	
	/**
	 * 设置：比赛排名
	 */
	 
	public void setBisaipaiming(Integer bisaipaiming) {
		this.bisaipaiming = bisaipaiming;
	}
	
	/**
	 * 获取：比赛排名
	 */
	public Integer getBisaipaiming() {
		return bisaipaiming;
	}
				
	
	/**
	 * 设置：比赛奖品
	 */
	 
	public void setBisaijiangpin(String bisaijiangpin) {
		this.bisaijiangpin = bisaijiangpin;
	}
	
	/**
	 * 获取：比赛奖品
	 */
	public String getBisaijiangpin() {
		return bisaijiangpin;
	}
				
	
	/**
	 * 设置：录入时间
	 */
	 
	public void setLurushijian(Date lurushijian) {
		this.lurushijian = lurushijian;
	}
	
	/**
	 * 获取：录入时间
	 */
	public Date getLurushijian() {
		return lurushijian;
	}
				
	
	/**
	 * 设置：账号
	 */
	 
	public void setZhanghao(String zhanghao) {
		this.zhanghao = zhanghao;
	}
	
	/**
	 * 获取：账号
	 */
	public String getZhanghao() {
		return zhanghao;
	}
				
	
	/**
	 * 设置：姓名
	 */
	 
	public void setXingming(String xingming) {
		this.xingming = xingming;
	}
	
	/**
	 * 获取：姓名
	 */
	public String getXingming() {
		return xingming;
	}
			
}
