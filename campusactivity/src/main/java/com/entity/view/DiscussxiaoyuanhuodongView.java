package com.entity.view;

import com.entity.DiscussxiaoyuanhuodongEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.BeansException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.utils.EncryptUtil;
 

/**
 * 评论
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2025-11-26 16:02:40
 */
@TableName("discussxiaoyuanhuodong")
public class DiscussxiaoyuanhuodongView  extends DiscussxiaoyuanhuodongEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public DiscussxiaoyuanhuodongView(){
	}
 
 	public DiscussxiaoyuanhuodongView(DiscussxiaoyuanhuodongEntity discussxiaoyuanhuodongEntity){
 	try {
			BeanUtils.copyProperties(this, discussxiaoyuanhuodongEntity);
		} catch (BeansException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
