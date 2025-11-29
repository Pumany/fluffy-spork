package com.entity.view;

import com.entity.HuodongbaomingEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.BeansException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.utils.EncryptUtil;
 

/**
 * 活动报名
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2025-11-26 16:02:39
 */
@TableName("huodongbaoming")
public class HuodongbaomingView  extends HuodongbaomingEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public HuodongbaomingView(){
	}
 
 	public HuodongbaomingView(HuodongbaomingEntity huodongbaomingEntity){
 	try {
			BeanUtils.copyProperties(this, huodongbaomingEntity);
		} catch (BeansException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
