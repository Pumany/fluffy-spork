package com.controller;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.*;
import java.lang.*;
import java.math.*;
import com.utils.*;
import java.util.stream.Collectors;
import javax.servlet.http.HttpServletRequest;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.annotation.IgnoreAuth;

import com.entity.QuxiaobaomingEntity;
import com.entity.view.QuxiaobaomingView;

import com.service.QuxiaobaomingService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.EncryptUtil;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 取消报名
 * 后端接口
 * @author 
 * @email 
 * @date 2025-11-26 16:02:39
 */
@RestController
@RequestMapping("/quxiaobaoming")
public class QuxiaobaomingController {
    @Autowired
    private QuxiaobaomingService quxiaobaomingService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,QuxiaobaomingEntity quxiaobaoming,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("yonghu")) {
			quxiaobaoming.setZhanghao((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        EntityWrapper<QuxiaobaomingEntity> ew = new EntityWrapper<QuxiaobaomingEntity>();


        //查询结果
		PageUtils page = quxiaobaomingService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, quxiaobaoming), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }


    /**
     * 前台列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,QuxiaobaomingEntity quxiaobaoming,
                @RequestParam(required = false) Double shengyumingestart,
                @RequestParam(required = false) Double shengyumingeend,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date kaishishijianstart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date kaishishijianend,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date jieshushijianstart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date jieshushijianend,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<QuxiaobaomingEntity> ew = new EntityWrapper<QuxiaobaomingEntity>();
        if(shengyumingestart!=null) ew.ge("shengyuminge", shengyumingestart);
        if(shengyumingeend!=null) ew.le("shengyuminge", shengyumingeend);
        if(kaishishijianstart!=null) ew.ge("kaishishijian", kaishishijianstart);
        if(kaishishijianend!=null) ew.le("kaishishijian", kaishishijianend);
        if(jieshushijianstart!=null) ew.ge("jieshushijian", jieshushijianstart);
        if(jieshushijianend!=null) ew.le("jieshushijian", jieshushijianend);

        //查询结果
		PageUtils page = quxiaobaomingService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, quxiaobaoming), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( QuxiaobaomingEntity quxiaobaoming){
       	EntityWrapper<QuxiaobaomingEntity> ew = new EntityWrapper<QuxiaobaomingEntity>();
      	ew.allEq(MPUtil.allEQMapPre( quxiaobaoming, "quxiaobaoming"));
        return R.ok().put("data", quxiaobaomingService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(QuxiaobaomingEntity quxiaobaoming){
        EntityWrapper< QuxiaobaomingEntity> ew = new EntityWrapper< QuxiaobaomingEntity>();
 		ew.allEq(MPUtil.allEQMapPre( quxiaobaoming, "quxiaobaoming"));
		QuxiaobaomingView quxiaobaomingView =  quxiaobaomingService.selectView(ew);
		return R.ok("查询取消报名成功").put("data", quxiaobaomingView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        QuxiaobaomingEntity quxiaobaoming = quxiaobaomingService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(quxiaobaoming,deSens);
        return R.ok().put("data", quxiaobaoming);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        QuxiaobaomingEntity quxiaobaoming = quxiaobaomingService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(quxiaobaoming,deSens);
        return R.ok().put("data", quxiaobaoming);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody QuxiaobaomingEntity quxiaobaoming, HttpServletRequest request){
        //ValidatorUtils.validateEntity(quxiaobaoming);
        quxiaobaomingService.insert(quxiaobaoming);
        return R.ok().put("data",quxiaobaoming.getId());
    }

    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody QuxiaobaomingEntity quxiaobaoming, HttpServletRequest request){
        //ValidatorUtils.validateEntity(quxiaobaoming);
        quxiaobaomingService.insert(quxiaobaoming);
        return R.ok().put("data",quxiaobaoming.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody QuxiaobaomingEntity quxiaobaoming, HttpServletRequest request){
        //ValidatorUtils.validateEntity(quxiaobaoming);
        //全部更新
        quxiaobaomingService.updateById(quxiaobaoming);
        return R.ok();
    }

    /**
     * 审核
     */
    @RequestMapping("/shBatch")
    @Transactional
    public R update(@RequestBody Long[] ids, @RequestParam String sfsh, @RequestParam String shhf){
        List<QuxiaobaomingEntity> list = new ArrayList<QuxiaobaomingEntity>();
        for(Long id : ids) {
            QuxiaobaomingEntity quxiaobaoming = quxiaobaomingService.selectById(id);
            quxiaobaoming.setSfsh(sfsh);
            quxiaobaoming.setShhf(shhf);
            list.add(quxiaobaoming);
        }
        quxiaobaomingService.updateBatchById(list);
        return R.ok();
    }




    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        quxiaobaomingService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }










}
