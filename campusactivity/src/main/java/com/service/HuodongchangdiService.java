package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.HuodongchangdiEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.HuodongchangdiVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.HuodongchangdiView;


/**
 * 活动场地
 *
 * @author 
 * @email 
 * @date 2025-11-26 16:02:38
 */
public interface HuodongchangdiService extends IService<HuodongchangdiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<HuodongchangdiVO> selectListVO(Wrapper<HuodongchangdiEntity> wrapper);
   	
   	HuodongchangdiVO selectVO(@Param("ew") Wrapper<HuodongchangdiEntity> wrapper);
   	
   	List<HuodongchangdiView> selectListView(Wrapper<HuodongchangdiEntity> wrapper);
   	
   	HuodongchangdiView selectView(@Param("ew") Wrapper<HuodongchangdiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<HuodongchangdiEntity> wrapper);

   	

    List<Map<String, Object>> selectValue(Map<String, Object> params,Wrapper<HuodongchangdiEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params,Wrapper<HuodongchangdiEntity> wrapper);

    List<Map<String, Object>> selectGroup(Map<String, Object> params,Wrapper<HuodongchangdiEntity> wrapper);



}

