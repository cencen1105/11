package com.entity.view;

import com.entity.DiscussyouxishipinEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.BeansException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.utils.EncryptUtil;
 

/**
 * 游戏视频评论
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2025-12-24 17:08:16
 */
@TableName("discussyouxishipin")
public class DiscussyouxishipinView  extends DiscussyouxishipinEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public DiscussyouxishipinView(){
	}
 
 	public DiscussyouxishipinView(DiscussyouxishipinEntity discussyouxishipinEntity){
 	try {
			BeanUtils.copyProperties(this, discussyouxishipinEntity);
		} catch (BeansException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
