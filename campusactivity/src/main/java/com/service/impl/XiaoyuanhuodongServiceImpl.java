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


import com.dao.XiaoyuanhuodongDao;
import com.entity.XiaoyuanhuodongEntity;
import com.service.XiaoyuanhuodongService;
import com.entity.vo.XiaoyuanhuodongVO;
import com.entity.view.XiaoyuanhuodongView;

@Service("xiaoyuanhuodongService")
public class XiaoyuanhuodongServiceImpl extends ServiceImpl<XiaoyuanhuodongDao, XiaoyuanhuodongEntity> implements XiaoyuanhuodongService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<XiaoyuanhuodongEntity> page = this.selectPage(
                new Query<XiaoyuanhuodongEntity>(params).getPage(),
                new EntityWrapper<XiaoyuanhuodongEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<XiaoyuanhuodongEntity> wrapper) {
		  Page<XiaoyuanhuodongView> page =new Query<XiaoyuanhuodongView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<XiaoyuanhuodongVO> selectListVO(Wrapper<XiaoyuanhuodongEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public XiaoyuanhuodongVO selectVO(Wrapper<XiaoyuanhuodongEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<XiaoyuanhuodongView> selectListView(Wrapper<XiaoyuanhuodongEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public XiaoyuanhuodongView selectView(Wrapper<XiaoyuanhuodongEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
