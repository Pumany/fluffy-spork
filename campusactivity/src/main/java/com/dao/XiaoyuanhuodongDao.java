package com.dao;

import com.entity.XiaoyuanhuodongEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.XiaoyuanhuodongVO;
import com.entity.view.XiaoyuanhuodongView;


/**
 * 校园活动
 * 
 * @author 
 * @email 
 * @date 2025-11-26 16:02:38
 */
public interface XiaoyuanhuodongDao extends BaseMapper<XiaoyuanhuodongEntity> {
	
	List<XiaoyuanhuodongVO> selectListVO(@Param("ew") Wrapper<XiaoyuanhuodongEntity> wrapper);
	
	XiaoyuanhuodongVO selectVO(@Param("ew") Wrapper<XiaoyuanhuodongEntity> wrapper);
	
	List<XiaoyuanhuodongView> selectListView(@Param("ew") Wrapper<XiaoyuanhuodongEntity> wrapper);

	List<XiaoyuanhuodongView> selectListView(Pagination page,@Param("ew") Wrapper<XiaoyuanhuodongEntity> wrapper);

	
	XiaoyuanhuodongView selectView(@Param("ew") Wrapper<XiaoyuanhuodongEntity> wrapper);
	

}
