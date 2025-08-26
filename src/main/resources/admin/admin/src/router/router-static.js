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
	import news from '@/views/modules/news/list'
	import aboutus from '@/views/modules/aboutus/list'
	import huodongfenlei from '@/views/modules/huodongfenlei/list'
	import jifenhuizhang from '@/views/modules/jifenhuizhang/list'
	import discusszhiyuanzhehuodong from '@/views/modules/discusszhiyuanzhehuodong/list'
	import syslog from '@/views/modules/syslog/list'
	import jifenduihuan from '@/views/modules/jifenduihuan/list'
	import zhiyuanzhehuodong from '@/views/modules/zhiyuanzhehuodong/list'
	import huodongqiandao from '@/views/modules/huodongqiandao/list'
	import fankuijianyi from '@/views/modules/fankuijianyi/list'
	import huodongbaoming from '@/views/modules/huodongbaoming/list'
	import config from '@/views/modules/config/list'
	import zhiyuanzhe from '@/views/modules/zhiyuanzhe/list'
	import newstype from '@/views/modules/newstype/list'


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
		path: '/news',
		name: '公告资讯',
		component: news
	}
	,{
		path: '/aboutus',
		name: '关于我们',
		component: aboutus
	}
	,{
		path: '/huodongfenlei',
		name: '活动分类',
		component: huodongfenlei
	}
	,{
		path: '/jifenhuizhang',
		name: '积分徽章',
		component: jifenhuizhang
	}
	,{
		path: '/discusszhiyuanzhehuodong',
		name: '志愿者活动评论',
		component: discusszhiyuanzhehuodong
	}
	,{
		path: '/syslog',
		name: '系统日志',
		component: syslog
	}
	,{
		path: '/jifenduihuan',
		name: '积分兑换',
		component: jifenduihuan
	}
	,{
		path: '/zhiyuanzhehuodong',
		name: '志愿者活动',
		component: zhiyuanzhehuodong
	}
	,{
		path: '/huodongqiandao',
		name: '活动签到',
		component: huodongqiandao
	}
	,{
		path: '/fankuijianyi',
		name: '反馈建议',
		component: fankuijianyi
	}
	,{
		path: '/huodongbaoming',
		name: '活动报名',
		component: huodongbaoming
	}
	,{
		path: '/config',
		name: '轮播图管理',
		component: config
	}
	,{
		path: '/zhiyuanzhe',
		name: '志愿者',
		component: zhiyuanzhe
	}
	,{
		path: '/newstype',
		name: '公告资讯分类',
		component: newstype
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
