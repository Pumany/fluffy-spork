import VueRouter from 'vue-router'
//引入组件
import Index from '../pages'
import Home from '../pages/home/home'
import Login from '../pages/login/login'
import Register from '../pages/register/register'
import Center from '../pages/center/center'
import Storeup from '../pages/storeup/list'
import payList from '../pages/pay'

import yonghuList from '../pages/yonghu/list'
import yonghuDetail from '../pages/yonghu/detail'
import yonghuAdd from '../pages/yonghu/add'
import huodongchangdiList from '../pages/huodongchangdi/list'
import huodongchangdiDetail from '../pages/huodongchangdi/detail'
import huodongchangdiAdd from '../pages/huodongchangdi/add'
import changdiyuyueList from '../pages/changdiyuyue/list'
import changdiyuyueDetail from '../pages/changdiyuyue/detail'
import changdiyuyueAdd from '../pages/changdiyuyue/add'
import changdileixingList from '../pages/changdileixing/list'
import changdileixingDetail from '../pages/changdileixing/detail'
import changdileixingAdd from '../pages/changdileixing/add'
import quxiaoyuyueList from '../pages/quxiaoyuyue/list'
import quxiaoyuyueDetail from '../pages/quxiaoyuyue/detail'
import quxiaoyuyueAdd from '../pages/quxiaoyuyue/add'
import xiaoyuanhuodongList from '../pages/xiaoyuanhuodong/list'
import xiaoyuanhuodongDetail from '../pages/xiaoyuanhuodong/detail'
import xiaoyuanhuodongAdd from '../pages/xiaoyuanhuodong/add'
import huodongleixingList from '../pages/huodongleixing/list'
import huodongleixingDetail from '../pages/huodongleixing/detail'
import huodongleixingAdd from '../pages/huodongleixing/add'
import huodongbaomingList from '../pages/huodongbaoming/list'
import huodongbaomingDetail from '../pages/huodongbaoming/detail'
import huodongbaomingAdd from '../pages/huodongbaoming/add'
import quxiaobaomingList from '../pages/quxiaobaoming/list'
import quxiaobaomingDetail from '../pages/quxiaobaoming/detail'
import quxiaobaomingAdd from '../pages/quxiaobaoming/add'
import News from '../pages/news/news-list'
import NewsDetail from '../pages/news/news-detail'
import Forum from '../pages/forum/list'
import ForumAdd from '../pages/forum/add'
import ForumDetail from '../pages/forum/detail'
import MyForumList from '../pages/forum/myForumList'
import forumtypeList from '../pages/forumtype/list'
import forumtypeDetail from '../pages/forumtype/detail'
import forumtypeAdd from '../pages/forumtype/add'
import systemnoticeList from '../pages/systemnotice/list'
import systemnoticeDetail from '../pages/systemnotice/detail'
import systemnoticeAdd from '../pages/systemnotice/add'
import discussxiaoyuanhuodongList from '../pages/discussxiaoyuanhuodong/list'
import discussxiaoyuanhuodongDetail from '../pages/discussxiaoyuanhuodong/detail'
import discussxiaoyuanhuodongAdd from '../pages/discussxiaoyuanhuodong/add'

const originalPush = VueRouter.prototype.push
VueRouter.prototype.push = function push(location) {
	return originalPush.call(this, location).catch(err => err)
}

//配置路由
export default new VueRouter({
	routes:[
		{
      path: '/',
      redirect: '/index/home'
    },
		{
			path: '/index',
			component: Index,
			children:[
				{
					path: 'home',
					component: Home
				},
				{
					path: 'center',
					component: Center,
				},
				{
					path: 'pay',
					component: payList,
				},
				{
					path: 'storeup',
					component: Storeup
				},
				{
					path: 'yonghu',
					component: yonghuList
				},
				{
					path: 'yonghuDetail',
					component: yonghuDetail
				},
				{
					path: 'yonghuAdd',
					component: yonghuAdd
				},
				{
					path: 'huodongchangdi',
					component: huodongchangdiList
				},
				{
					path: 'huodongchangdiDetail',
					component: huodongchangdiDetail
				},
				{
					path: 'huodongchangdiAdd',
					component: huodongchangdiAdd
				},
				{
					path: 'changdiyuyue',
					component: changdiyuyueList
				},
				{
					path: 'changdiyuyueDetail',
					component: changdiyuyueDetail
				},
				{
					path: 'changdiyuyueAdd',
					component: changdiyuyueAdd
				},
				{
					path: 'changdileixing',
					component: changdileixingList
				},
				{
					path: 'changdileixingDetail',
					component: changdileixingDetail
				},
				{
					path: 'changdileixingAdd',
					component: changdileixingAdd
				},
				{
					path: 'quxiaoyuyue',
					component: quxiaoyuyueList
				},
				{
					path: 'quxiaoyuyueDetail',
					component: quxiaoyuyueDetail
				},
				{
					path: 'quxiaoyuyueAdd',
					component: quxiaoyuyueAdd
				},
				{
					path: 'xiaoyuanhuodong',
					component: xiaoyuanhuodongList
				},
				{
					path: 'xiaoyuanhuodongDetail',
					component: xiaoyuanhuodongDetail
				},
				{
					path: 'xiaoyuanhuodongAdd',
					component: xiaoyuanhuodongAdd
				},
				{
					path: 'huodongleixing',
					component: huodongleixingList
				},
				{
					path: 'huodongleixingDetail',
					component: huodongleixingDetail
				},
				{
					path: 'huodongleixingAdd',
					component: huodongleixingAdd
				},
				{
					path: 'huodongbaoming',
					component: huodongbaomingList
				},
				{
					path: 'huodongbaomingDetail',
					component: huodongbaomingDetail
				},
				{
					path: 'huodongbaomingAdd',
					component: huodongbaomingAdd
				},
				{
					path: 'quxiaobaoming',
					component: quxiaobaomingList
				},
				{
					path: 'quxiaobaomingDetail',
					component: quxiaobaomingDetail
				},
				{
					path: 'quxiaobaomingAdd',
					component: quxiaobaomingAdd
				},
				{
					path: 'news',
					component: News
				},
				{
					path: 'newsDetail',
					component: NewsDetail
				},
				{
					path: 'forum',
					component: Forum
				},
				{
					path: 'forumAdd',
					component: ForumAdd
				},
				{
					path: 'forumDetail',
					component: ForumDetail
				},
				{
					path: 'myForumList',
					component: MyForumList
				},
				{
					path: 'forumtype',
					component: forumtypeList
				},
				{
					path: 'forumtypeDetail',
					component: forumtypeDetail
				},
				{
					path: 'forumtypeAdd',
					component: forumtypeAdd
				},
				{
					path: 'systemnotice',
					component: systemnoticeList
				},
				{
					path: 'systemnoticeDetail',
					component: systemnoticeDetail
				},
				{
					path: 'systemnoticeAdd',
					component: systemnoticeAdd
				},
				{
					path: 'discussxiaoyuanhuodong',
					component: discussxiaoyuanhuodongList
				},
				{
					path: 'discussxiaoyuanhuodongDetail',
					component: discussxiaoyuanhuodongDetail
				},
				{
					path: 'discussxiaoyuanhuodongAdd',
					component: discussxiaoyuanhuodongAdd
				},
			]
		},
		{
			path: '/login',
			component: Login
		},
		{
			path: '/register',
			component: Register
		},
	]
})
