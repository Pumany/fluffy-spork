package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.XiaoyuanhuodongEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.XiaoyuanhuodongVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.XiaoyuanhuodongView;


/**
 * 校园活动
 *
 * @author 
 * @email 
 * @date 2025-11-26 16:02:38
 */
public interface XiaoyuanhuodongService extends IService<XiaoyuanhuodongEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<XiaoyuanhuodongVO> selectListVO(Wrapper<XiaoyuanhuodongEntity> wrapper);
   	
   	XiaoyuanhuodongVO selectVO(@Param("ew") Wrapper<XiaoyuanhuodongEntity> wrapper);
   	
   	List<XiaoyuanhuodongView> selectListView(Wrapper<XiaoyuanhuodongEntity> wrapper);
   	
   	XiaoyuanhuodongView selectView(@Param("ew") Wrapper<XiaoyuanhuodongEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<XiaoyuanhuodongEntity> wrapper);

   	

}

