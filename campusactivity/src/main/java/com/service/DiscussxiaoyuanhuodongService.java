package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.DiscussxiaoyuanhuodongEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.DiscussxiaoyuanhuodongVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.DiscussxiaoyuanhuodongView;


/**
 * 评论
 *
 * @author 
 * @email 
 * @date 2025-11-26 16:02:40
 */
public interface DiscussxiaoyuanhuodongService extends IService<DiscussxiaoyuanhuodongEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<DiscussxiaoyuanhuodongVO> selectListVO(Wrapper<DiscussxiaoyuanhuodongEntity> wrapper);
   	
   	DiscussxiaoyuanhuodongVO selectVO(@Param("ew") Wrapper<DiscussxiaoyuanhuodongEntity> wrapper);
   	
   	List<DiscussxiaoyuanhuodongView> selectListView(Wrapper<DiscussxiaoyuanhuodongEntity> wrapper);
   	
   	DiscussxiaoyuanhuodongView selectView(@Param("ew") Wrapper<DiscussxiaoyuanhuodongEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<DiscussxiaoyuanhuodongEntity> wrapper);

   	

}

