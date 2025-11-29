package com.dao;

import com.entity.DiscussxiaoyuanhuodongEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.DiscussxiaoyuanhuodongVO;
import com.entity.view.DiscussxiaoyuanhuodongView;


/**
 * 评论
 * 
 * @author 
 * @email 
 * @date 2025-11-26 16:02:40
 */
public interface DiscussxiaoyuanhuodongDao extends BaseMapper<DiscussxiaoyuanhuodongEntity> {
	
	List<DiscussxiaoyuanhuodongVO> selectListVO(@Param("ew") Wrapper<DiscussxiaoyuanhuodongEntity> wrapper);
	
	DiscussxiaoyuanhuodongVO selectVO(@Param("ew") Wrapper<DiscussxiaoyuanhuodongEntity> wrapper);
	
	List<DiscussxiaoyuanhuodongView> selectListView(@Param("ew") Wrapper<DiscussxiaoyuanhuodongEntity> wrapper);

	List<DiscussxiaoyuanhuodongView> selectListView(Pagination page,@Param("ew") Wrapper<DiscussxiaoyuanhuodongEntity> wrapper);

	
	DiscussxiaoyuanhuodongView selectView(@Param("ew") Wrapper<DiscussxiaoyuanhuodongEntity> wrapper);
	

}
