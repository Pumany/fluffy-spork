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


import com.dao.HuodongchangdiDao;
import com.entity.HuodongchangdiEntity;
import com.service.HuodongchangdiService;
import com.entity.vo.HuodongchangdiVO;
import com.entity.view.HuodongchangdiView;

@Service("huodongchangdiService")
public class HuodongchangdiServiceImpl extends ServiceImpl<HuodongchangdiDao, HuodongchangdiEntity> implements HuodongchangdiService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<HuodongchangdiEntity> page = this.selectPage(
                new Query<HuodongchangdiEntity>(params).getPage(),
                new EntityWrapper<HuodongchangdiEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<HuodongchangdiEntity> wrapper) {
		  Page<HuodongchangdiView> page =new Query<HuodongchangdiView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<HuodongchangdiVO> selectListVO(Wrapper<HuodongchangdiEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public HuodongchangdiVO selectVO(Wrapper<HuodongchangdiEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<HuodongchangdiView> selectListView(Wrapper<HuodongchangdiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public HuodongchangdiView selectView(Wrapper<HuodongchangdiEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}

    @Override
    public List<Map<String, Object>> selectValue(Map<String, Object> params, Wrapper<HuodongchangdiEntity> wrapper) {
        return baseMapper.selectValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params, Wrapper<HuodongchangdiEntity> wrapper) {
        return baseMapper.selectTimeStatValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectGroup(Map<String, Object> params, Wrapper<HuodongchangdiEntity> wrapper) {
        return baseMapper.selectGroup(params, wrapper);
    }




}
