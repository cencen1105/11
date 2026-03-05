export default {
	baseUrl: 'http://localhost:8080/yx6xt44u26/',
	name: '/yx6xt44u26',
	indexNav: [
		// remenyouxi
		{
			name: '热门游戏',
			url: '/index/remenyouxi',
		},
		// youxigonglve
		{
			name: '游戏攻略',
			url: '/index/youxigonglve',
		},
		// youxisaishi
		{
			name: '游戏赛事',
			url: '/index/youxisaishi',
		},
		// youxishipin
		{
			name: '游戏视频',
			url: '/index/youxishipin',
		},
		// saishijieguo
		{
			name: '赛事结果',
			url: '/index/saishijieguo',
		},
		// news
		{
			name: '游戏资讯',
			url: '/index/news',
		},
		// forum
		{
			name: '游戏论坛',
			url: '/index/forum',
		},
		// {
		// 	name: '游戏资讯',
		// 	url: '/index/news'
		// },
		// {
		// 	name: '游戏论坛',
		// 	url: '/index/forum'
		// }, 
	],
	cateList: [
		{
			name: '热门游戏',
			refTable: 'youxileixing',
			refColumn: 'youxileixing',
		},
		{
			name: '游戏视频',
			refTable: 'shipinleixing',
			refColumn: 'shipinleixing',
		},
		{
			name: '游戏资讯',
			refTable: 'newstype',
			refColumn: 'typename',
		},
		{
			name: '游戏论坛',
			refTable: 'forumtype',
			refColumn: 'typename',
		},
	],
	payList: [
	],
}
