import VueRouter from 'vue-router'
//引入组件
import Index from '../pages'
import Home from '../pages/home/home'
import Login from '../pages/login/login'
import Register from '../pages/register/register'
import Center from '../pages/center/center'
import Storeup from '../pages/storeup/list'
import News from '../pages/news/news-list'
import NewsDetail from '../pages/news/news-detail'
import payList from '../pages/pay'

import zhiyuanzheList from '../pages/zhiyuanzhe/list'
import zhiyuanzheDetail from '../pages/zhiyuanzhe/detail'
import zhiyuanzheAdd from '../pages/zhiyuanzhe/add'
import huodongfenleiList from '../pages/huodongfenlei/list'
import huodongfenleiDetail from '../pages/huodongfenlei/detail'
import huodongfenleiAdd from '../pages/huodongfenlei/add'
import zhiyuanzhehuodongList from '../pages/zhiyuanzhehuodong/list'
import zhiyuanzhehuodongDetail from '../pages/zhiyuanzhehuodong/detail'
import zhiyuanzhehuodongAdd from '../pages/zhiyuanzhehuodong/add'
import huodongbaomingList from '../pages/huodongbaoming/list'
import huodongbaomingDetail from '../pages/huodongbaoming/detail'
import huodongbaomingAdd from '../pages/huodongbaoming/add'
import huodongqiandaoList from '../pages/huodongqiandao/list'
import huodongqiandaoDetail from '../pages/huodongqiandao/detail'
import huodongqiandaoAdd from '../pages/huodongqiandao/add'
import fankuijianyiList from '../pages/fankuijianyi/list'
import fankuijianyiDetail from '../pages/fankuijianyi/detail'
import fankuijianyiAdd from '../pages/fankuijianyi/add'
import jifenhuizhangList from '../pages/jifenhuizhang/list'
import jifenhuizhangDetail from '../pages/jifenhuizhang/detail'
import jifenhuizhangAdd from '../pages/jifenhuizhang/add'
import jifenduihuanList from '../pages/jifenduihuan/list'
import jifenduihuanDetail from '../pages/jifenduihuan/detail'
import jifenduihuanAdd from '../pages/jifenduihuan/add'
import syslogList from '../pages/syslog/list'
import syslogDetail from '../pages/syslog/detail'
import syslogAdd from '../pages/syslog/add'
import newstypeList from '../pages/newstype/list'
import newstypeDetail from '../pages/newstype/detail'
import newstypeAdd from '../pages/newstype/add'
import aboutusList from '../pages/aboutus/list'
import aboutusDetail from '../pages/aboutus/detail'
import aboutusAdd from '../pages/aboutus/add'
import discusszhiyuanzhehuodongList from '../pages/discusszhiyuanzhehuodong/list'
import discusszhiyuanzhehuodongDetail from '../pages/discusszhiyuanzhehuodong/detail'
import discusszhiyuanzhehuodongAdd from '../pages/discusszhiyuanzhehuodong/add'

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
					path: 'news',
					component: News
				},
				{
					path: 'newsDetail',
					component: NewsDetail
				},
				{
					path: 'zhiyuanzhe',
					component: zhiyuanzheList
				},
				{
					path: 'zhiyuanzheDetail',
					component: zhiyuanzheDetail
				},
				{
					path: 'zhiyuanzheAdd',
					component: zhiyuanzheAdd
				},
				{
					path: 'huodongfenlei',
					component: huodongfenleiList
				},
				{
					path: 'huodongfenleiDetail',
					component: huodongfenleiDetail
				},
				{
					path: 'huodongfenleiAdd',
					component: huodongfenleiAdd
				},
				{
					path: 'zhiyuanzhehuodong',
					component: zhiyuanzhehuodongList
				},
				{
					path: 'zhiyuanzhehuodongDetail',
					component: zhiyuanzhehuodongDetail
				},
				{
					path: 'zhiyuanzhehuodongAdd',
					component: zhiyuanzhehuodongAdd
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
					path: 'huodongqiandao',
					component: huodongqiandaoList
				},
				{
					path: 'huodongqiandaoDetail',
					component: huodongqiandaoDetail
				},
				{
					path: 'huodongqiandaoAdd',
					component: huodongqiandaoAdd
				},
				{
					path: 'fankuijianyi',
					component: fankuijianyiList
				},
				{
					path: 'fankuijianyiDetail',
					component: fankuijianyiDetail
				},
				{
					path: 'fankuijianyiAdd',
					component: fankuijianyiAdd
				},
				{
					path: 'jifenhuizhang',
					component: jifenhuizhangList
				},
				{
					path: 'jifenhuizhangDetail',
					component: jifenhuizhangDetail
				},
				{
					path: 'jifenhuizhangAdd',
					component: jifenhuizhangAdd
				},
				{
					path: 'jifenduihuan',
					component: jifenduihuanList
				},
				{
					path: 'jifenduihuanDetail',
					component: jifenduihuanDetail
				},
				{
					path: 'jifenduihuanAdd',
					component: jifenduihuanAdd
				},
				{
					path: 'syslog',
					component: syslogList
				},
				{
					path: 'syslogDetail',
					component: syslogDetail
				},
				{
					path: 'syslogAdd',
					component: syslogAdd
				},
				{
					path: 'newstype',
					component: newstypeList
				},
				{
					path: 'newstypeDetail',
					component: newstypeDetail
				},
				{
					path: 'newstypeAdd',
					component: newstypeAdd
				},
				{
					path: 'aboutus',
					component: aboutusList
				},
				{
					path: 'aboutusDetail',
					component: aboutusDetail
				},
				{
					path: 'aboutusAdd',
					component: aboutusAdd
				},
				{
					path: 'discusszhiyuanzhehuodong',
					component: discusszhiyuanzhehuodongList
				},
				{
					path: 'discusszhiyuanzhehuodongDetail',
					component: discusszhiyuanzhehuodongDetail
				},
				{
					path: 'discusszhiyuanzhehuodongAdd',
					component: discusszhiyuanzhehuodongAdd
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
