export default {
	baseUrl: 'http://localhost:8080/campusactivity/',
	name: '/campusactivity',
	indexNav: [
		// huodongchangdi
		{
			name: '活动场地',
			url: '/index/huodongchangdi',
		},
		// xiaoyuanhuodong
		{
			name: '校园活动',
			url: '/index/xiaoyuanhuodong',
		},
		// news
		{
			name: '活动宣传',
			url: '/index/news',
		},
		// forum
		{
			name: '论坛',
			url: '/index/forum',
		},
		// {
		// 	name: '活动宣传',
		// 	url: '/index/news'
		// },
		// {
		// 	name: '论坛',
		// 	url: '/index/forum'
		// }, 
	],
	cateList: [
		{
			name: '活动场地',
			refTable: 'changdileixing',
			refColumn: 'changdileixing',
		},
		{
			name: '校园活动',
			refTable: 'huodongleixing',
			refColumn: 'huodongleixing',
		},
		{
			name: '论坛',
			refTable: 'forumtype',
			refColumn: 'typename',
		},
	],
	payList: [
	],
}
