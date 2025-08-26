export default {
	baseUrl: 'http://localhost:8080/springboot76xoigpg/',
	name: '/springboot76xoigpg',
	indexNav: [
		{
			name: '志愿者活动',
			url: '/index/zhiyuanzhehuodong',
		},
		{
			name: '积分徽章',
			url: '/index/jifenhuizhang',
		},
		{
			name: '公告资讯',
			url: '/index/news'
		},
	],
	cateList: [
		{
			name: '志愿者活动',
			refTable: 'huodongfenlei',
			refColumn: 'huodongfenlei',
		},
		{
			name: '公告资讯',
			refTable: 'newstype',
			refColumn: 'typename',
		},
	]
}
