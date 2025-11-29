package com.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.utils.PageUtils;
import com.utils.Query;


import com.dao.DiscussxiaoyuanhuodongDao;
import com.entity.DiscussxiaoyuanhuodongEntity;
import com.service.DiscussxiaoyuanhuodongService;
import com.entity.vo.DiscussxiaoyuanhuodongVO;
import com.entity.view.DiscussxiaoyuanhuodongView;

@Service("discussxiaoyuanhuodongService")
public class DiscussxiaoyuanhuodongServiceImpl extends ServiceImpl<DiscussxiaoyuanhuodongDao, DiscussxiaoyuanhuodongEntity> implements DiscussxiaoyuanhuodongService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<DiscussxiaoyuanhuodongEntity> page = this.selectPage(
                new Query<DiscussxiaoyuanhuodongEntity>(params).getPage(),
                new EntityWrapper<DiscussxiaoyuanhuodongEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<DiscussxiaoyuanhuodongEntity> wrapper) {
		  Page<DiscussxiaoyuanhuodongView> page =new Query<DiscussxiaoyuanhuodongView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<DiscussxiaoyuanhuodongVO> selectListVO(Wrapper<DiscussxiaoyuanhuodongEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public DiscussxiaoyuanhuodongVO selectVO(Wrapper<DiscussxiaoyuanhuodongEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<DiscussxiaoyuanhuodongView> selectListView(Wrapper<DiscussxiaoyuanhuodongEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public DiscussxiaoyuanhuodongView selectView(Wrapper<DiscussxiaoyuanhuodongEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
