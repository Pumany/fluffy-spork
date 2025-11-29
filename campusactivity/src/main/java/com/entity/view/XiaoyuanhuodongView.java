package com.entity.view;

import com.entity.XiaoyuanhuodongEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.BeansException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.utils.EncryptUtil;
 

/**
 * 校园活动
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2025-11-26 16:02:38
 */
@TableName("xiaoyuanhuodong")
public class XiaoyuanhuodongView  extends XiaoyuanhuodongEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public XiaoyuanhuodongView(){
	}
 
 	public XiaoyuanhuodongView(XiaoyuanhuodongEntity xiaoyuanhuodongEntity){
 	try {
			BeanUtils.copyProperties(this, xiaoyuanhuodongEntity);
		} catch (BeansException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
