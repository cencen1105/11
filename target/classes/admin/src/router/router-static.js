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
	import remenyouxi from '@/views/modules/remenyouxi/list'
	import youxileixing from '@/views/modules/youxileixing/list'
	import youxigonglve from '@/views/modules/youxigonglve/list'
	import youxisaishi from '@/views/modules/youxisaishi/list'
	import youxishipin from '@/views/modules/youxishipin/list'
	import shipinleixing from '@/views/modules/shipinleixing/list'
	import baomingxinxi from '@/views/modules/baomingxinxi/list'
	import saishijieguo from '@/views/modules/saishijieguo/list'
	import news from '@/views/modules/news/list'
	import newstype from '@/views/modules/newstype/list'
	import forum from '@/views/modules/forum/list'
	import forumtype from '@/views/modules/forumtype/list'
	import users from '@/views/modules/users/list'
	import discussremenyouxi from '@/views/modules/discussremenyouxi/list'
	import discussyouxigonglve from '@/views/modules/discussyouxigonglve/list'
	import discussyouxisaishi from '@/views/modules/discussyouxisaishi/list'
	import discussyouxishipin from '@/views/modules/discussyouxishipin/list'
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
		path: '/remenyouxi',
		name: '热门游戏',
		component: remenyouxi
	}
	,{
		path: '/youxileixing',
		name: '游戏类型',
		component: youxileixing
	}
	,{
		path: '/youxigonglve',
		name: '游戏攻略',
		component: youxigonglve
	}
	,{
		path: '/youxisaishi',
		name: '游戏赛事',
		component: youxisaishi
	}
	,{
		path: '/youxishipin',
		name: '游戏视频',
		component: youxishipin
	}
	,{
		path: '/shipinleixing',
		name: '视频类型',
		component: shipinleixing
	}
	,{
		path: '/baomingxinxi',
		name: '报名信息',
		component: baomingxinxi
	}
	,{
		path: '/saishijieguo',
		name: '赛事结果',
		component: saishijieguo
	}
	,{
		path: '/news',
		name: '游戏资讯',
		component: news
	}
	,{
		path: '/newstype',
		name: '资讯分类',
		component: newstype
	}
	,{
		path: '/forum',
		name: '游戏论坛',
		component: forum
	}
	,{
		path: '/forumtype',
		name: '论坛类型',
		component: forumtype
	}
	,{
		path: '/users',
		name: '管理员',
		component: users
	}
	,{
		path: '/discussremenyouxi',
		name: '热门游戏评论',
		component: discussremenyouxi
	}
	,{
		path: '/discussyouxigonglve',
		name: '游戏攻略评论',
		component: discussyouxigonglve
	}
	,{
		path: '/discussyouxisaishi',
		name: '游戏赛事评论',
		component: discussyouxisaishi
	}
	,{
		path: '/discussyouxishipin',
		name: '游戏视频评论',
		component: discussyouxishipin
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
