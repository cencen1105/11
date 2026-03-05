<template>
	<div class="home-preview">




		<!-- 新闻资讯 -->
		<div id="animate_newsnews" class="news animate__animated">
			<div class="news_title_box">
				<span class="news_title">游戏资讯</span>
				<span class="news_subhead">{{'news'.toUpperCase()}}</span>
			</div>
			<div class="list list29 index-pv1">
				<div class="list29-div">
					<div class="list-body-left">
						<div class="list-item1 animation-box" @click="toDetail('newsDetail', newsList[0])" v-if="newsList.length">
							<div class="img">
								<img :src="baseUrl + (newsList[0].picture?newsList[0].picture:'')">
							</div>
							<div class="infoBox">
								<div class="name">{{newsList[0].title}}</div>
								<div class="desc">{{newsList[0].introduction}}</div>
								<div class="time_item">
									<span class="icon iconfont icon-shijian21"></span>
									<span class="label">发布时间：</span>
									<span class="text">{{newsList[0].addtime.split(' ')[0]}}</span>
								</div>
								<div class="publisher_item">
									<span class="icon iconfont icon-geren16"></span>
									<span class="label">发布人：</span>
									<span class="text">{{newsList[0].name}}</span>
								</div>
							</div>
						</div>
						<div class="list-body">
							<div class="list-item animation-box" v-for="(item,index) in newsList" :key="index" @click="toDetail('newsDetail', item)" v-if="index>1&&index<(Number(3) + 2)">
								<div class="dian"></div>
								<div class="name">{{item.title}}</div>
								<div class="time-item">{{item.addtime.split(' ')[0]}}</div>
							</div>
						</div>
					</div>
					<div class="list-body-right">
						<div class="list-item1 animation-box" @click="toDetail('newsDetail', newsList[1])" v-if="newsList.length">
							<div class="img">
								<img :src="baseUrl + (newsList[1].picture?newsList[1].picture:'')">
							</div>
							<div class="infoBox">
								<div class="name">{{newsList[1].title}}</div>
								<div class="desc">{{newsList[1].introduction}}</div>
								<div class="time_item">
									<span class="icon iconfont icon-shijian21"></span>
									<span class="label">发布时间：</span>
									<span class="text">{{newsList[1].addtime.split(' ')[0]}}</span>
								</div>
								<div class="publisher_item">
									<span class="icon iconfont icon-geren16"></span>
									<span class="label">发布人：</span>
									<span class="text">{{newsList[1].name}}</span>
								</div>
							</div>
						</div>
						<div class="list-body">
							<div class="list-item animation-box" v-for="(item,index) in newsList" :key="index" @click="toDetail('newsDetail', item)" v-if="index>=(Number(3) + 2)&&index<(Number(3) + Number(3) + 2)">
								<div class="dian"></div>
								<div class="name">{{item.title}}</div>
								<div class="time-item">{{item.addtime.split(' ')[0]}}</div>
							</div>
						</div>
					</div>
				</div>
			</div>
			<div class="moreBtn" @click="moreBtn('news')">
				<span class="text">查看更多</span>
				<i class="icon iconfont icon-jiantou25"></i>
			</div>
		</div>
		<!-- 新闻资讯 -->
		<!-- 商品推荐 -->
		<div id="animate_recommendremenyouxi" class="recommend animate__animated">
			<div class="recommend_title_box">
				<span class="recommend_title">热门游戏推荐</span>
				<span class="recommend_subhead">{{'remenyouxi'.toUpperCase()}} RECOMMEND</span>
			</div>
			<div class="list list23 index-pv1">
				<div class="list-body">
					<div class="list-body-top" v-if="remenyouxiRecommend.length>0">
						<div class="img">
							<img v-if="preHttp(remenyouxiRecommend[0].youxitupian)" :src="remenyouxiRecommend[0].youxitupian.split(',')[0]" alt="" />
							<img v-else :src="baseUrl + (remenyouxiRecommend[0].youxitupian?remenyouxiRecommend[0].youxitupian.split(',')[0]:'')" alt="" />
						</div>
						<div class="infoBox">
							<div class="name">{{remenyouxiRecommend[0].youximingcheng}}</div>
							<div class="name">开发商:{{remenyouxiRecommend[0].kaifashang}}</div>
							<div class="name">收费模式:{{remenyouxiRecommend[0].shoufeimoshi}}</div>
							<div class="desc ql-snow ql-editor" v-html="remenyouxiRecommend[0].youxiwanfa"></div>

							<div class="centerInfo">
								<div class="time_item">
									<span class="icon iconfont icon-shijian21"></span>
									<span class="label">发布时间：</span>
									<span class="text">{{remenyouxiRecommend[0].addtime.split(' ')[0]}}</span>
								</div>
								<div class="like_item">
									<span class="icon iconfont icon-zan10"></span>
									<span class="label">点赞数：</span>
									<span class="text">{{remenyouxiRecommend[0].thumbsupnum}}</span>
								</div>
								<div class="collect_item">
									<span class="icon iconfont icon-shoucang10"></span>
									<span class="label">收藏量：</span>
									<span class="text">{{remenyouxiRecommend[0].storeupnum}}</span>
								</div>
								<div class="view_item">
									<span class="icon iconfont icon-chakan2"></span>
									<span class="label">点击量：</span>
									<span class="text">{{remenyouxiRecommend[0].clicknum}}</span>
								</div>
							</div>
							<div class="bottomInfo">
								<div class="more_btn" @click="toDetail('remenyouxiDetail', remenyouxiRecommend[0])">
									<span class="text">查看更多</span>
									<span class="icon iconfont icon-gengduo1"></span>
								</div>
							</div>
						</div>
					</div>
					<div class="list-body-bottom" v-if="remenyouxiRecommend.length>1">
						<div v-if="index>0&&index< Number(7)" class="list-item" v-for="(item,index) in remenyouxiRecommend" :key="index" @click="toDetail('remenyouxiDetail', item)">
							<div class="img">
								<img v-if="preHttp(item.youxitupian)" :src="item.youxitupian.split(',')[0]" alt="" />
								<img v-else :src="baseUrl + (item.youxitupian?item.youxitupian.split(',')[0]:'')" alt="" />
							</div>
							<div class="infoBox">
								<div class="name">{{item.youximingcheng}}</div>
								<div class="name">开发商:{{item.kaifashang}}</div>
								<div class="name">收费模式:{{item.shoufeimoshi}}</div>
							</div>
						</div>
					</div>
				</div>
			</div>
			<div class="moreBtn" @click="moreBtn('remenyouxi')">
				<span class="text">查看更多</span>
				<i class="icon iconfont icon-gengduo1"></i>
			</div>
		</div>
		<!-- 商品推荐 -->
	</div>
</template>

<script>
import 'animate.css'
import Swiper from "swiper";

	export default {
		//数据集合
		data() {
			return {
				baseUrl: '',
				newsList: [],
				remenyouxiRecommend: [],



				recommendIndex23remenyouxi: 0,
				recommendList23remenyouxi: [],
				recommendColumn23remenyouxi: '',


			}
		},
		created() {
			this.baseUrl = this.$config.baseUrl;
			this.getNewsList();
			this.getList();
			this.remenyouxiRecommendCate()
		},
		mounted() {
			window.addEventListener('scroll', this.handleScroll)
			setTimeout(()=>{
				this.handleScroll()
			},100)
			
			this.swiperChanges()
		},
		beforeDestroy() {
			window.removeEventListener('scroll', this.handleScroll)
		},
		computed: {
			username() {
				return localStorage.getItem('username')
			}
		},
		//方法集合
		methods: {
			swiperChanges() {
				setTimeout(()=>{
				},750)
			},

			remenyouxiRecommendCate(){
				this.$http.get('youxileixing/list',{
					params: {
						limit: Number(6)
					}
				}).then(res => {
					if (res.data.code == 0) {
						this.recommendList23remenyouxi = res.data.data.list
					}
				});
				this.recommendColumn23remenyouxi = 'youxileixing'
			},
			async recommendIndexClick23(index, name) {
				this['recommendIndex23' + name] = index
				await this.getList()
			},

			handleScroll() {
				let arr = [
					{id:'about',css:'animate__'},
					{id:'system',css:'animate__'},
					{id:'animate_recommendremenyouxi',css:'animate__'},
					{id:'animate_newsnews',css:'animate__'},
				]
			
				for (let i in arr) {
					let doc = document.getElementById(arr[i].id)
					if (doc) {
						let top = doc.offsetTop
						let win_top = window.innerHeight + window.pageYOffset
						// console.log(top,win_top)
						if (win_top > top && doc.classList.value.indexOf(arr[i].css) < 0) {
							// console.log(doc)
							doc.classList.add(arr[i].css)
						}
					}
				}
			},
			preHttp(str) {
				return str && str.substr(0,4)=='http';
			},
			preHttp2(str) {
				return str && str.split(',w').length>1;
			},
			getNewsList() {
				let data = {
					page: 1,
					limit: 5,
					sort: 'addtime',
					order: 'desc'
				}
				this.$http.get('news/list', {params: data}).then(res => {
					if (res.data.code == 0) {
						this.newsList = res.data.data.list;
					
					}
				});
			},
			getList() {
				let autoSortUrl = "";
				let data = {}
				autoSortUrl = "remenyouxi/autoSort";
				if(localStorage.getItem('frontToken')) {
					autoSortUrl = "remenyouxi/autoSort2";
				}
				data = {
					page: 1,
					limit: 6,
				}
				if(this.recommendIndex23remenyouxi != 0){
					data.youxileixing = this.recommendList23remenyouxi[this.recommendIndex23remenyouxi - 1].youxileixing
				}
				this.$http.get(autoSortUrl, {params: data}).then(res => {
					if (res.data.code == 0) {
						this.remenyouxiRecommend = res.data.data.list;
					}
				});
			
			},
			toDetail(path, item) {
				this.$router.push({path: '/index/' + path, query: {id: item.id}});
			},
			moreBtn(path) {
				this.$router.push({path: '/index/' + path});
			}
		}
	}
</script>

<style rel="stylesheet/scss" lang="scss" scoped>
	.home-preview {
		padding: 0;
		margin: 0 auto;
		overflow: hidden;
		display: flex;
		width: 100%;
		justify-content: space-between;
		flex-wrap: wrap;
		.news {
			padding: 0px 10% 40px;
			margin: 0 auto;
			background: none;
			width: 100%;
			position: relative;
			order: 10;
			.news_title_box {
				padding: 0 0 0 40px;
				margin: 30px 0 30px 0;
				background: url(http://codegen.caihongy.cn/20251211/bc94113c89904f5fbfb69bcfecad7022.png) no-repeat left ;
				display: block;
				width: 100%;
				justify-content: center;
				align-items: left;
				flex-wrap: wrap;
				height: auto;
				.news_title {
					padding: 0;
					color: #009740;
					background: none;
					font-weight: 600;
					display: block;
					letter-spacing: 10px;
					width: 100%;
					font-size: 30px;
					line-height: 1.5;
					text-align: left;
				}
				.news_subhead {
					margin: 0;
					color: #CBCBCB;
					font-weight: 500;
					display: none;
					width: 100%;
					font-size: 20px;
					line-height: 2;
					text-align: center;
				}
			}
			.index-pv1 .animation-box:hover {
				transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, -4px, 0px);
				-webkit-perspective: 1000px;
				perspective: 1000px;
				transition: 0.3s;
				z-index: 1;
			}
			.index-pv1 .animation-box img:hover {
				transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
				-webkit-perspective: 1000px;
				perspective: 1000px;
				transition: 0.3s;
			}
			.list29 {
				padding: 0px 0;
				overflow: hidden;
				color: #666;
				background: none;
				clear: both;
				width: 100%;
				font-size: 12px;
				.list29-div {
					padding: 30px;
					margin: 0 auto;
					overflow: hidden;
					background: none;
					width: 100%;
					clear: both;
					.list-body-left {
						width: 48%;
						float: left;
						.list-item1 {
							border: 1px solid #969696;
							cursor: pointer;
							padding: 0 0 20px;
							margin: 0 0 10px;
							display: flex;
							width: 100%;
							border-width: 0 0 1px;
							.img {
								display: block;
								width: auto;
								float: left;
								height: auto;
								img {
									margin: 0 20px 0 0;
									object-fit: cover;
									display: block;
									width: 210px;
									height: 158px;
								}
							}
							.infoBox {
								.name {
									margin: 0 0 10px;
									overflow: hidden;
									color: #181818;
									white-space: nowrap;
									font-size: 18px;
									line-height: 24px;
									text-overflow: ellipsis;
									transition: all .3s;
									height: 24px;
								}
								.desc {
									margin: 0 0 5px;
									overflow: hidden;
									color: #000;
									font-weight: 300;
									font-size: 14px;
									line-height: 24px;
									height: 72px;
								}
								.time_item {
									padding: 0 10px 0 0;
									display: inline-block;
									.iconfont {
										margin: 0 2px 0 0;
										line-height: 1.5;
									}
									.label {
										line-height: 1.5;
									}
									.text {
										line-height: 1.5;
									}
								}
								.publisher_item {
									padding: 0 10px 0 0;
									display: inline-block;
									.iconfont {
										margin: 0 2px 0 0;
										line-height: 1.5;
									}
									.label {
										line-height: 1.5;
									}
									.text {
										line-height: 1.5;
									}
								}
								.like_item {
									padding: 0 10px 0 0;
									display: inline-block;
									.iconfont {
										margin: 0 2px 0 0;
										line-height: 1.5;
									}
									.label {
										line-height: 1.5;
									}
									.text {
										line-height: 1.5;
									}
								}
								.collect_item {
									padding: 0 10px 0 0;
									display: inline-block;
									.iconfont {
										margin: 0 2px 0 0;
										line-height: 1.5;
									}
									.label {
										line-height: 1.5;
									}
									.text {
										line-height: 1.5;
									}
								}
								.view_item {
									padding: 0 10px 0 0;
									display: inline-block;
									.iconfont {
										margin: 0 2px 0 0;
										line-height: 1.5;
									}
									.label {
										line-height: 1.5;
									}
									.text {
										line-height: 1.5;
									}
								}
							}
						}
						.list-body {
							line-height: 55px;
							.list-item {
								cursor: pointer;
								overflow: hidden;
								display: flex;
								width: 100%;
								line-height: 40px;
								justify-content: space-between;
								align-items: center;
								.dian {
									border-radius: 100%;
									margin: -1px 10px 0 0;
									background: #434343;
									display: inline-block;
									vertical-align: middle;
									width: 8px;
									position: relative;
									height: 8px;
								}
								.name {
									overflow: hidden;
									color: #181818;
									white-space: nowrap;
									flex: 1;
									display: block;
									font-size: 16px;
									text-overflow: ellipsis;
								}
								.time-item {
									color: #666;
									font-weight: 300;
									font-size: 14px;
									float: right;
								}
							}
						}
					}
					.list-body-right {
						width: 48%;
						float: right;
						.list-item1 {
							border: 1px solid #969696;
							cursor: pointer;
							padding: 0 0 20px;
							margin: 0 0 10px;
							display: flex;
							width: 100%;
							border-width: 0 0 1px;
							.img {
								display: block;
								width: auto;
								float: left;
								height: auto;
								img {
									margin: 0 20px 0 0;
									object-fit: cover;
									width: 210px;
									height: 158px;
								}
							}
							.infoBox {
								.name {
									margin: 0 0 10px;
									overflow: hidden;
									color: #181818;
									white-space: nowrap;
									font-size: 18px;
									line-height: 24px;
									text-overflow: ellipsis;
									transition: all .3s;
									height: 24px;
								}
								.desc {
									margin: 0 0 5px;
									overflow: hidden;
									color: #000;
									font-weight: 300;
									font-size: 14px;
									line-height: 24px;
									height: 72px;
								}
								.time_item {
									padding: 0 10px 0 0;
									display: inline-block;
									.iconfont {
										margin: 0 2px 0 0;
										line-height: 1.5;
									}
									.label {
										line-height: 1.5;
									}
									.text {
										line-height: 1.5;
									}
								}
								.publisher_item {
									padding: 0 10px 0 0;
									display: inline-block;
									.iconfont {
										margin: 0 2px 0 0;
										line-height: 1.5;
									}
									.label {
										line-height: 1.5;
									}
									.text {
										line-height: 1.5;
									}
								}
								.like_item {
									padding: 0 10px 0 0;
									display: inline-block;
									.iconfont {
										margin: 0 2px 0 0;
										line-height: 1.5;
									}
									.label {
										line-height: 1.5;
									}
									.text {
										line-height: 1.5;
									}
								}
								.collect_item {
									padding: 0 10px 0 0;
									display: inline-block;
									.iconfont {
										margin: 0 2px 0 0;
										line-height: 1.5;
									}
									.label {
										line-height: 1.5;
									}
									.text {
										line-height: 1.5;
									}
								}
								.view_item {
									padding: 0 10px 0 0;
									display: inline-block;
									.iconfont {
										margin: 0 2px 0 0;
										line-height: 1.5;
									}
									.label {
										line-height: 1.5;
									}
									.text {
										line-height: 1.5;
									}
								}
							}
						}
						.list-body {
							line-height: 55px;
							.list-item {
								cursor: pointer;
								overflow: hidden;
								display: flex;
								width: 100%;
								line-height: 40px;
								justify-content: space-between;
								align-items: center;
								.dian {
									border-radius: 100%;
									margin: -1px 10px 0 0;
									background: #434343;
									display: inline-block;
									vertical-align: middle;
									width: 8px;
									position: relative;
									height: 8px;
								}
								.name {
									overflow: hidden;
									color: #181818;
									white-space: nowrap;
									flex: 1;
									display: block;
									font-size: 16px;
									text-overflow: ellipsis;
								}
								.time-item {
									color: #666;
									font-weight: 300;
									font-size: 14px;
									float: right;
								}
							}
						}
					}
				}
			}
			.moreBtn {
				border: 0px solid #ddd;
				cursor: pointer;
				margin: 30px auto 0;
				display: none;
				line-height: 40px;
				right: 7%;
				border-radius: 0px;
				top: 10px;
				background: #6aac5a;
				width: 120px;
				justify-content: center;
				position: absolute;
				text-align: center;
				.text {
					margin: 0 5px 0 0;
					color: #fff;
					font-size: 16px;
					order: 2;
				}
				.icon {
					color: #999;
					background: none;
					display: none;
					width: 23px;
					font-size: 16px;
					height: 7px;
				}
			}
		}
		.recommend {
			padding: 0 10%;
			margin: 0 auto 0;
			background: none;
			width: 100%;
			position: relative;
			order: 1;
			.recommend_title_box {
				padding: 0 0 0 40px;
				margin: 20px auto;
				background: url(http://codegen.caihongy.cn/20251211/bc94113c89904f5fbfb69bcfecad7022.png) no-repeat left ;
				display: flex;
				width: 100%;
				justify-content: left;
				flex-wrap: wrap;
				.recommend_title {
					padding: 0;
					color: #009740;
					background: none;
					font-weight: 600;
					display: block;
					letter-spacing: 10px;
					width: 100%;
					font-size: 30px;
					line-height: 1.5;
					text-align: left;
				}
				.recommend_subhead {
					margin: 0;
					color: #CBCBCB;
					font-weight: 500;
					display: none;
					width: auto;
					font-size: 20px;
					line-height: 30px;
					text-align: center;
				}
			}
			.index-pv1 .animation-box {
				transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
				z-index: initial;
			}
			
			.index-pv1 .animation-box:hover {
				transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, -4px, 0px);
				-webkit-perspective: 1000px;
				perspective: 1000px;
				transition: 0.3s;
				z-index: 1;
			}
			
			.index-pv1 .animation-box img {
				transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
			}
			
			.index-pv1 .animation-box img:hover {
				transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
				-webkit-perspective: 1000px;
				perspective: 1000px;
				transition: 0.3s;
			}
			.list23 {
				padding: 0;
				margin: 0 auto;
				overflow: hidden;
				background: none;
				width: 100%;
				.tab_view {
					margin: 20px 0 0;
					display: none;
					justify-content: center;
					align-items: center;
					.tab {
						border: 1px solid #ccc;
						border-radius: 5px;
						padding: 2px 10px;
						margin: 0 10px;
						background: #fff;
						display: flex;
						align-items: center;
						transition: 0.3s;
						img {
							border-radius: 50%;
							margin: 0 10px 0 0;
							width: 40px;
							transition: 0.3s;
							height: 40px;
						}
						.text {
							color: #000;
							display: block;
							font-size: 16px;
							line-height: 50px;
							transition: 0.3s;
							text-align: center;
							height: 50px;
						}
					}
					.tab:hover {
						border: 1px solid #3bb778;
						background: #009740;
						img {
							border-radius: 50%;
						}
						.text {
							color: #fff;
						}
					}
					.tab.tabActive {
						border: 1px solid #3bb778;
						background: #3bb778;
						img {
							border-radius: 50%;
						}
						.text {
							color: #fff;
						}
					}
				}
				.list-body {
					margin: 30px 0 0;
					.list-body-top {
						display: flex;
						justify-content: space-between;
						align-items: center;
						.img {
							overflow: hidden;
							width: 600px;
							height: 450px;
							img {
								object-fit: cover;
								width: 100%;
								transition: all 0.3s;
								height: 100%;
							}
						}
						.infoBox {
							background-color: #fff;
							padding: 40px 55px;
							flex: 1;
							display: flex;
							align-items: center;
							flex-wrap: wrap;
							height: 450px;
							.name {
								overflow: hidden;
								white-space: nowrap;
								width: 100%;
								font-size: 26px;
								line-height: 2;
								text-overflow: ellipsis;
							}
							.desc {
								color: #808080;
								width: 100%;
								font-size: 16px;
							}
							.centerInfo {
								color: #333;
								display: flex;
								width: 100%;
								font-size: 14px;
								flex-wrap: wrap;
								.time_item {
									padding: 0 10px 0 0;
									.icon {
										margin: 0 2px 0 0;
										line-height: 1.5;
									}
									.label {
										line-height: 1.5;
									}
									.text {
										line-height: 1.5;
									}
								}
								.publisher_item {
									padding: 0 10px 0 0;
									.icon {
										margin: 0 2px 0 0;
										line-height: 1.5;
									}
									.label {
										line-height: 1.5;
									}
									.text {
										line-height: 1.5;
									}
								}
								.like_item {
									padding: 0 10px 0 0;
									.icon {
										margin: 0 2px 0 0;
										line-height: 1.5;
									}
									.label {
										line-height: 1.5;
									}
									.text {
										line-height: 1.5;
									}
								}
								.collect_item {
									padding: 0 10px 0 0;
									.icon {
										margin: 0 2px 0 0;
										line-height: 1.5;
									}
									.label {
										line-height: 1.5;
									}
									.text {
										line-height: 1.5;
									}
								}
								.view_item {
									padding: 0;
									.icon {
										margin: 0 2px 0 0;
										line-height: 1.5;
									}
									.label {
										line-height: 1.5;
									}
									.text {
										line-height: 1.5;
									}
								}
							}
							.bottomInfo {
								display: flex;
								width: 100%;
								justify-content: space-between;
								align-items: center;
								.more_btn {
									border-radius: 24px;
									color: #fff;
									background: #3bb778;
									display: flex;
									width: 150px;
									font-size: 16px;
									line-height: 48px;
									justify-content: center;
									align-items: center;
									transition: 0.2s;
									text-align: center;
									height: 48px;
									.text {
										padding: 0 5px 0 0;
										color: #fff;
										font-size: 16px;
									}
									.icon {
										color: #f5f5f5;
										font-size: 12px;
									}
								}
								.more_btn:hover {
									background: #ffb123;
									.text {
										color: #fff;
									}
									.icon {
										color: #fff;
									}
								}
								.price {
									margin: 10px 0 0;
									color: #6f6f6f;
									font-size: 16px;
									.price_text {
										color: #f00;
										font-weight: bold;
										display: inline-block;
										font-size: 30px;
									}
								}
							}
						}
					}
					.list-body-bottom {
						margin: 25px 0 0 -10px;
						display: flex;
						width: calc(100% + 20px);
						flex-wrap: wrap;
						.list-item {
							margin: 0 10px 20px;
							width: calc(33.33% - 20px);
							.img {
								overflow: hidden;
								width: 100%;
								height: auto;
								img {
									object-fit: cover;
									width: 100%;
									transition: 0.3s;
									height: 240px;
								}
							}
							.infoBox {
								padding: 5px 10px;
								background: #fff;
								display: block;
								width: 100%;
								justify-content: space-between;
								align-items: center;
								transition: 0.3s;
								height: auto;
								.name {
									font-weight: 600;
									width: 100%;
									font-size: 15px;
									line-height: 30px;
									transition: 0.3s;
								}
								.price {
									color: #6f6f6f;
									width: 100%;
									font-size: 16px;
									transition: 0.3s;
									text-align: right;
									.price_text {
										color: #f00;
										font-weight: bold;
										display: inline-block;
										font-size: 24px;
										transition: 0.3s;
									}
								}
							}
						}
						.list-item:hover {
							cursor: pointer;
							.img {
								img {
									transform: scale(1.1);
								}
							}
							.infoBox {
								background: #009740;
								.name {
									color: #fff;
								}
								.price {
									color: #fff;
									.price_text {
										color: #fff;
									}
								}
							}
						}
					}
				}
			}
			.moreBtn {
				border: 0px solid #ddd;
				cursor: pointer;
				margin: 0px auto;
				display: none;
				line-height: 40px;
				right: 10%;
				border-radius: 0px;
				top: 50px;
				background: #6aac5a;
				width: 120px;
				justify-content: center;
				position: absolute;
				text-align: center;
				.text {
					margin: 0 5px 0 0;
					color: #fff;
					font-size: 16px;
					order: 2;
				}
				.icon {
					margin: 0 10px 0 0;
					color: #fff;
					display: none;
					width: auto;
					font-size: 18px;
					height: 7px;
				}
			}
		}
	}
</style>
