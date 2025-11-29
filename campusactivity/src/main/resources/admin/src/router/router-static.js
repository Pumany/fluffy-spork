import Vue from 'vue';
//配置路由
import VueRouter from 'vue-router'
Vue.use(VueRouter);
//1.创建组件
import Index from '@/views/index'
import Home from '@/views/home'
import Login from '@/views/login'
import NotFound from '@/views/404'
import UpdatePassword from '@/views/update-password'
import pay from '@/views/pay'
import register from '@/views/register'
import center from '@/views/center'
	import yonghu from '@/views/modules/yonghu/list'
	import huodongchangdi from '@/views/modules/huodongchangdi/list'
	import changdiyuyue from '@/views/modules/changdiyuyue/list'
	import changdileixing from '@/views/modules/changdileixing/list'
	import quxiaoyuyue from '@/views/modules/quxiaoyuyue/list'
	import xiaoyuanhuodong from '@/views/modules/xiaoyuanhuodong/list'
	import huodongleixing from '@/views/modules/huodongleixing/list'
	import huodongbaoming from '@/views/modules/huodongbaoming/list'
	import quxiaobaoming from '@/views/modules/quxiaobaoming/list'
	import news from '@/views/modules/news/list'
	import forum from '@/views/modules/forum/list'
	import forumtype from '@/views/modules/forumtype/list'
	import systemnotice from '@/views/modules/systemnotice/list'
	import users from '@/views/modules/users/list'
	import discussxiaoyuanhuodong from '@/views/modules/discussxiaoyuanhuodong/list'
import config from '@/views/modules/config/list'

//2.配置路由   注意：名字
export const routes = [{
	path: '/',
	name: '系统首页',
	component: Index,
	children: [{
		// 这里不设置值，是把main作为默认页面
		path: '/',
		name: '系统首页',
		component: Home,
		meta: {icon:'', title:'center', affix: true}
	}, {
		path: '/updatePassword',
		name: '修改密码',
		component: UpdatePassword,
		meta: {icon:'', title:'updatePassword'}
	}, {
		path: '/pay',
		name: '支付',
		component: pay,
		meta: {icon:'', title:'pay'}
	}, {
		path: '/center',
		name: '个人信息',
		component: center,
		meta: {icon:'', title:'center'}
	}
	,{
		path: '/yonghu',
		name: '用户',
		component: yonghu
	}
	,{
		path: '/huodongchangdi',
		name: '活动场地',
		component: huodongchangdi
	}
	,{
		path: '/changdiyuyue',
		name: '场地预约',
		component: changdiyuyue
	}
	,{
		path: '/changdileixing',
		name: '场地类型',
		component: changdileixing
	}
	,{
		path: '/quxiaoyuyue',
		name: '取消预约',
		component: quxiaoyuyue
	}
	,{
		path: '/xiaoyuanhuodong',
		name: '校园活动',
		component: xiaoyuanhuodong
	}
	,{
		path: '/huodongleixing',
		name: '活动类型',
		component: huodongleixing
	}
	,{
		path: '/huodongbaoming',
		name: '活动报名',
		component: huodongbaoming
	}
	,{
		path: '/quxiaobaoming',
		name: '取消报名',
		component: quxiaobaoming
	}
	,{
		path: '/news',
		name: '活动宣传',
		component: news
	}
	,{
		path: '/forum',
		name: '论坛',
		component: forum
	}
	,{
		path: '/forumtype',
		name: '论坛类型',
		component: forumtype
	}
	,{
		path: '/systemnotice',
		name: '系统公告',
		component: systemnotice
	}
	,{
		path: '/users',
		name: '管理员',
		component: users
	}
	,{
		path: '/discussxiaoyuanhuodong',
		name: '评论',
		component: discussxiaoyuanhuodong
	}
	,{
		path: '/config/:type',
		name: '配置管理',
		component: config
	}
	]
	},
	{
		path: '/login',
		name: 'login',
		component: Login,
		meta: {icon:'', title:'login'}
	},
	{
		path: '/register',
		name: 'register',
		component: register,
		meta: {icon:'', title:'register'}
	},
	{
		path: '*',
		component: NotFound
	}
]
//3.实例化VueRouter  注意：名字
const router = new VueRouter({
	mode: 'hash',
	/*hash模式改为history*/
	routes // （缩写）相当于 routes: routes
})
const originalPush = VueRouter.prototype.push
//修改原型对象中的push方法
VueRouter.prototype.push = function push(location) {
	return originalPush.call(this, location).catch(err => err)
}
export default router;
