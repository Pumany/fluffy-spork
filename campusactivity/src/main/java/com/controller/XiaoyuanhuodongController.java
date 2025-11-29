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
import com.utils.UserBasedCollaborativeFiltering;

import com.entity.XiaoyuanhuodongEntity;
import com.entity.view.XiaoyuanhuodongView;

import com.service.XiaoyuanhuodongService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.EncryptUtil;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;
import com.service.StoreupService;
import com.entity.StoreupEntity;

/**
 * 校园活动
 * 后端接口
 * @author 
 * @email 
 * @date 2025-11-26 16:02:38
 */
@RestController
@RequestMapping("/xiaoyuanhuodong")
public class XiaoyuanhuodongController {
    @Autowired
    private XiaoyuanhuodongService xiaoyuanhuodongService;

    @Autowired
    private StoreupService storeupService;









    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,XiaoyuanhuodongEntity xiaoyuanhuodong,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date kaishishijianstart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date kaishishijianend,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<XiaoyuanhuodongEntity> ew = new EntityWrapper<XiaoyuanhuodongEntity>();
        if(kaishishijianstart!=null) ew.ge("kaishishijian", kaishishijianstart);
        if(kaishishijianend!=null) ew.le("kaishishijian", kaishishijianend);


        //查询结果
		PageUtils page = xiaoyuanhuodongService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, xiaoyuanhuodong), params), params));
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
    public R list(@RequestParam Map<String, Object> params,XiaoyuanhuodongEntity xiaoyuanhuodong,
                @RequestParam(required = false) Double shengyumingestart,
                @RequestParam(required = false) Double shengyumingeend,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date kaishishijianstart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date kaishishijianend,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date jieshushijianstart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date jieshushijianend,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date clicktimestart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date clicktimeend,
                @RequestParam(required = false) Double discussnumstart,
                @RequestParam(required = false) Double discussnumend,
                @RequestParam(required = false) Double storeupnumstart,
                @RequestParam(required = false) Double storeupnumend,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<XiaoyuanhuodongEntity> ew = new EntityWrapper<XiaoyuanhuodongEntity>();
        if(shengyumingestart!=null) ew.ge("shengyuminge", shengyumingestart);
        if(shengyumingeend!=null) ew.le("shengyuminge", shengyumingeend);
        if(kaishishijianstart!=null) ew.ge("kaishishijian", kaishishijianstart);
        if(kaishishijianend!=null) ew.le("kaishishijian", kaishishijianend);
        if(jieshushijianstart!=null) ew.ge("jieshushijian", jieshushijianstart);
        if(jieshushijianend!=null) ew.le("jieshushijian", jieshushijianend);
        if(clicktimestart!=null) ew.ge("clicktime", clicktimestart);
        if(clicktimeend!=null) ew.le("clicktime", clicktimeend);
        if(discussnumstart!=null) ew.ge("discussnum", discussnumstart);
        if(discussnumend!=null) ew.le("discussnum", discussnumend);
        if(storeupnumstart!=null) ew.ge("storeupnum", storeupnumstart);
        if(storeupnumend!=null) ew.le("storeupnum", storeupnumend);

        //查询结果
		PageUtils page = xiaoyuanhuodongService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, xiaoyuanhuodong), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( XiaoyuanhuodongEntity xiaoyuanhuodong){
       	EntityWrapper<XiaoyuanhuodongEntity> ew = new EntityWrapper<XiaoyuanhuodongEntity>();
      	ew.allEq(MPUtil.allEQMapPre( xiaoyuanhuodong, "xiaoyuanhuodong"));
        return R.ok().put("data", xiaoyuanhuodongService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(XiaoyuanhuodongEntity xiaoyuanhuodong){
        EntityWrapper< XiaoyuanhuodongEntity> ew = new EntityWrapper< XiaoyuanhuodongEntity>();
 		ew.allEq(MPUtil.allEQMapPre( xiaoyuanhuodong, "xiaoyuanhuodong"));
		XiaoyuanhuodongView xiaoyuanhuodongView =  xiaoyuanhuodongService.selectView(ew);
		return R.ok("查询校园活动成功").put("data", xiaoyuanhuodongView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        XiaoyuanhuodongEntity xiaoyuanhuodong = xiaoyuanhuodongService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(xiaoyuanhuodong,deSens);
        return R.ok().put("data", xiaoyuanhuodong);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        XiaoyuanhuodongEntity xiaoyuanhuodong = xiaoyuanhuodongService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(xiaoyuanhuodong,deSens);
        return R.ok().put("data", xiaoyuanhuodong);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody XiaoyuanhuodongEntity xiaoyuanhuodong, HttpServletRequest request){
        //验证字段唯一性，否则返回错误信息
        if(xiaoyuanhuodongService.selectCount(new EntityWrapper<XiaoyuanhuodongEntity>().eq("huodongzhuti", xiaoyuanhuodong.getHuodongzhuti()))>0) {
            return R.error("活动主题已存在");
        }
        //ValidatorUtils.validateEntity(xiaoyuanhuodong);
        xiaoyuanhuodongService.insert(xiaoyuanhuodong);
        return R.ok().put("data",xiaoyuanhuodong.getId());
    }

    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody XiaoyuanhuodongEntity xiaoyuanhuodong, HttpServletRequest request){
        //验证字段唯一性，否则返回错误信息
        if(xiaoyuanhuodongService.selectCount(new EntityWrapper<XiaoyuanhuodongEntity>().eq("huodongzhuti", xiaoyuanhuodong.getHuodongzhuti()))>0) {
            return R.error("活动主题已存在");
        }
        //ValidatorUtils.validateEntity(xiaoyuanhuodong);
        xiaoyuanhuodongService.insert(xiaoyuanhuodong);
        return R.ok().put("data",xiaoyuanhuodong.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody XiaoyuanhuodongEntity xiaoyuanhuodong, HttpServletRequest request){
        //ValidatorUtils.validateEntity(xiaoyuanhuodong);
        //验证字段唯一性，否则返回错误信息
        if(xiaoyuanhuodongService.selectCount(new EntityWrapper<XiaoyuanhuodongEntity>().ne("id", xiaoyuanhuodong.getId()).eq("huodongzhuti", xiaoyuanhuodong.getHuodongzhuti()))>0) {
            return R.error("活动主题已存在");
        }
        //全部更新
        xiaoyuanhuodongService.updateById(xiaoyuanhuodong);
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        xiaoyuanhuodongService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }

	/**
     * 前台智能排序
     */
	@IgnoreAuth
    @RequestMapping("/autoSort")
    public R autoSort(@RequestParam Map<String, Object> params,XiaoyuanhuodongEntity xiaoyuanhuodong, HttpServletRequest request,String pre){
        EntityWrapper<XiaoyuanhuodongEntity> ew = new EntityWrapper<XiaoyuanhuodongEntity>();
        Map<String, Object> newMap = new HashMap<String, Object>();
        Map<String, Object> param = new HashMap<String, Object>();
        // 组装参数
		Iterator<Map.Entry<String, Object>> it = param.entrySet().iterator();
		while (it.hasNext()) {
			Map.Entry<String, Object> entry = it.next();
			String key = entry.getKey();
			String newKey = entry.getKey();
			if (pre.endsWith(".")) {
				newMap.put(pre + newKey, entry.getValue());
			} else if (StringUtils.isEmpty(pre)) {
				newMap.put(newKey, entry.getValue());
			} else {
				newMap.put(pre + "." + newKey, entry.getValue());
			}
		}
		params.put("sort", "clicktime");
        params.put("order", "desc");

		PageUtils page = xiaoyuanhuodongService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, xiaoyuanhuodong), params), params));
        return R.ok().put("data", page);
    }



    /**
     * 协同算法（基于用户的协同算法：购买、收藏、关注）
     */
    @RequestMapping("/autoSort2")
    public R autoSort2(@RequestParam Map<String, Object> params,XiaoyuanhuodongEntity xiaoyuanhuodong, HttpServletRequest request){
        String userId = request.getSession().getAttribute("userId").toString();
        Integer limit = params.get("limit") == null ? 10 : Integer.parseInt(params.get("limit").toString());
        // 创建协同过滤对象
        UserBasedCollaborativeFiltering filter = new UserBasedCollaborativeFiltering();
        //用户行为数据
        List<UserBasedCollaborativeFiltering.UserBehavior> userBehaviors = new ArrayList<>();
        // 查询收藏/关注数据
        userBehaviors.addAll(storeupService.selectList(new EntityWrapper<StoreupEntity>().eq("type", 1 ).eq("tablename", "xiaoyuanhuodong")).stream().map(storeup -> {
            UserBasedCollaborativeFiltering.UserBehavior userBehavior = new UserBasedCollaborativeFiltering.UserBehavior();
            userBehavior.setUserId(storeup.getUserid().toString());
            userBehavior.setItemId(storeup.getRefid().toString());
            return userBehavior;
        }).collect(Collectors.toList()));
        // 为指定用户推荐物品
        List<String> recommendations = filter.recommendItems(userBehaviors, "userId", "itemId", userId, limit);

        // 输出推荐结果
        System.out.println("Recommendations for " + userId + ":");
        for (String item : recommendations) {
            System.out.println(item);
        }

        EntityWrapper<XiaoyuanhuodongEntity> ew = new EntityWrapper<XiaoyuanhuodongEntity>();
        ew.in("id", recommendations);
                                                                        if(recommendations!=null && recommendations.size()>0 && recommendations.size()>0) {
            ew.last("order by FIELD(id, "+String.join(",", recommendations)+")");
        }
        // 根据协同结果查询结果并返回
        PageUtils page = xiaoyuanhuodongService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, xiaoyuanhuodong), params), params));
        List<XiaoyuanhuodongEntity> pageList = (List<XiaoyuanhuodongEntity>)page.getList();
        if(recommendations!=null && recommendations.size()>0 && pageList.size()<limit) {
            int toAddNum = limit-pageList.size();
            ew = new EntityWrapper<XiaoyuanhuodongEntity>();
            ew.notIn("id", recommendations);
            ew.orderBy("id", false);
            ew.last("limit "+toAddNum);
            pageList.addAll(xiaoyuanhuodongService.selectList(ew));
        } else if(pageList.size()>limit) {
            pageList = pageList.subList(0, limit);
        }
        page.setList(pageList);

        return R.ok().put("data", page);
    }






}
