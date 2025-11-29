package com.dao;

import com.entity.HuodongchangdiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.HuodongchangdiVO;
import com.entity.view.HuodongchangdiView;


/**
 * 活动场地
 * 
 * @author 
 * @email 
 * @date 2025-11-26 16:02:38
 */
public interface HuodongchangdiDao extends BaseMapper<HuodongchangdiEntity> {
	
	List<HuodongchangdiVO> selectListVO(@Param("ew") Wrapper<HuodongchangdiEntity> wrapper);
	
	HuodongchangdiVO selectVO(@Param("ew") Wrapper<HuodongchangdiEntity> wrapper);
	
	List<HuodongchangdiView> selectListView(@Param("ew") Wrapper<HuodongchangdiEntity> wrapper);

	List<HuodongchangdiView> selectListView(Pagination page,@Param("ew") Wrapper<HuodongchangdiEntity> wrapper);

	
	HuodongchangdiView selectView(@Param("ew") Wrapper<HuodongchangdiEntity> wrapper);
	

    List<Map<String, Object>> selectValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<HuodongchangdiEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<HuodongchangdiEntity> wrapper);

    List<Map<String, Object>> selectGroup(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<HuodongchangdiEntity> wrapper);



}
