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
import remenyouxiList from '../pages/remenyouxi/list'
import remenyouxiDetail from '../pages/remenyouxi/detail'
import remenyouxiAdd from '../pages/remenyouxi/add'
import youxileixingList from '../pages/youxileixing/list'
import youxileixingDetail from '../pages/youxileixing/detail'
import youxileixingAdd from '../pages/youxileixing/add'
import youxigonglveList from '../pages/youxigonglve/list'
import youxigonglveDetail from '../pages/youxigonglve/detail'
import youxigonglveAdd from '../pages/youxigonglve/add'
import youxisaishiList from '../pages/youxisaishi/list'
import youxisaishiDetail from '../pages/youxisaishi/detail'
import youxisaishiAdd from '../pages/youxisaishi/add'
import youxishipinList from '../pages/youxishipin/list'
import youxishipinDetail from '../pages/youxishipin/detail'
import youxishipinAdd from '../pages/youxishipin/add'
import shipinleixingList from '../pages/shipinleixing/list'
import shipinleixingDetail from '../pages/shipinleixing/detail'
import shipinleixingAdd from '../pages/shipinleixing/add'
import baomingxinxiList from '../pages/baomingxinxi/list'
import baomingxinxiDetail from '../pages/baomingxinxi/detail'
import baomingxinxiAdd from '../pages/baomingxinxi/add'
import saishijieguoList from '../pages/saishijieguo/list'
import saishijieguoDetail from '../pages/saishijieguo/detail'
import saishijieguoAdd from '../pages/saishijieguo/add'
import News from '../pages/news/news-list'
import NewsDetail from '../pages/news/news-detail'
import newstypeList from '../pages/newstype/list'
import newstypeDetail from '../pages/newstype/detail'
import newstypeAdd from '../pages/newstype/add'
import Forum from '../pages/forum/list'
import ForumAdd from '../pages/forum/add'
import ForumDetail from '../pages/forum/detail'
import MyForumList from '../pages/forum/myForumList'
import forumtypeList from '../pages/forumtype/list'
import forumtypeDetail from '../pages/forumtype/detail'
import forumtypeAdd from '../pages/forumtype/add'
import discussremenyouxiList from '../pages/discussremenyouxi/list'
import discussremenyouxiDetail from '../pages/discussremenyouxi/detail'
import discussremenyouxiAdd from '../pages/discussremenyouxi/add'
import discussyouxigonglveList from '../pages/discussyouxigonglve/list'
import discussyouxigonglveDetail from '../pages/discussyouxigonglve/detail'
import discussyouxigonglveAdd from '../pages/discussyouxigonglve/add'
import discussyouxisaishiList from '../pages/discussyouxisaishi/list'
import discussyouxisaishiDetail from '../pages/discussyouxisaishi/detail'
import discussyouxisaishiAdd from '../pages/discussyouxisaishi/add'
import discussyouxishipinList from '../pages/discussyouxishipin/list'
import discussyouxishipinDetail from '../pages/discussyouxishipin/detail'
import discussyouxishipinAdd from '../pages/discussyouxishipin/add'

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
					path: 'remenyouxi',
					component: remenyouxiList
				},
				{
					path: 'remenyouxiDetail',
					component: remenyouxiDetail
				},
				{
					path: 'remenyouxiAdd',
					component: remenyouxiAdd
				},
				{
					path: 'youxileixing',
					component: youxileixingList
				},
				{
					path: 'youxileixingDetail',
					component: youxileixingDetail
				},
				{
					path: 'youxileixingAdd',
					component: youxileixingAdd
				},
				{
					path: 'youxigonglve',
					component: youxigonglveList
				},
				{
					path: 'youxigonglveDetail',
					component: youxigonglveDetail
				},
				{
					path: 'youxigonglveAdd',
					component: youxigonglveAdd
				},
				{
					path: 'youxisaishi',
					component: youxisaishiList
				},
				{
					path: 'youxisaishiDetail',
					component: youxisaishiDetail
				},
				{
					path: 'youxisaishiAdd',
					component: youxisaishiAdd
				},
				{
					path: 'youxishipin',
					component: youxishipinList
				},
				{
					path: 'youxishipinDetail',
					component: youxishipinDetail
				},
				{
					path: 'youxishipinAdd',
					component: youxishipinAdd
				},
				{
					path: 'shipinleixing',
					component: shipinleixingList
				},
				{
					path: 'shipinleixingDetail',
					component: shipinleixingDetail
				},
				{
					path: 'shipinleixingAdd',
					component: shipinleixingAdd
				},
				{
					path: 'baomingxinxi',
					component: baomingxinxiList
				},
				{
					path: 'baomingxinxiDetail',
					component: baomingxinxiDetail
				},
				{
					path: 'baomingxinxiAdd',
					component: baomingxinxiAdd
				},
				{
					path: 'saishijieguo',
					component: saishijieguoList
				},
				{
					path: 'saishijieguoDetail',
					component: saishijieguoDetail
				},
				{
					path: 'saishijieguoAdd',
					component: saishijieguoAdd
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
					path: 'discussremenyouxi',
					component: discussremenyouxiList
				},
				{
					path: 'discussremenyouxiDetail',
					component: discussremenyouxiDetail
				},
				{
					path: 'discussremenyouxiAdd',
					component: discussremenyouxiAdd
				},
				{
					path: 'discussyouxigonglve',
					component: discussyouxigonglveList
				},
				{
					path: 'discussyouxigonglveDetail',
					component: discussyouxigonglveDetail
				},
				{
					path: 'discussyouxigonglveAdd',
					component: discussyouxigonglveAdd
				},
				{
					path: 'discussyouxisaishi',
					component: discussyouxisaishiList
				},
				{
					path: 'discussyouxisaishiDetail',
					component: discussyouxisaishiDetail
				},
				{
					path: 'discussyouxisaishiAdd',
					component: discussyouxisaishiAdd
				},
				{
					path: 'discussyouxishipin',
					component: discussyouxishipinList
				},
				{
					path: 'discussyouxishipinDetail',
					component: discussyouxishipinDetail
				},
				{
					path: 'discussyouxishipinAdd',
					component: discussyouxishipinAdd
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
