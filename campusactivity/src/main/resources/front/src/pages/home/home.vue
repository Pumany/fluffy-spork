<template>
	<div class="home-preview">




		<!-- 新闻资讯 -->
		<div id="animate_newsnews" class="news animate__animated">
			<div class="news_title_box">
				<span class="news_title">活动宣传</span>
				<span class="news_subhead">{{'news'.toUpperCase()}}</span>
			</div>
			<div class="list list11 index-pv1">
				<div class="left_box">
					<div class="list-item" v-for="(item,index) in newsList" :key="index" v-if="index<Number(2)" @click="toDetail('newsDetail', item)">
						<div class="img"><img :src="baseUrl + (item.picture?item.picture.split(',')[0]:'')" alt=""></div>
						<div class="infoBox">
							<div class="name">{{item.title}}</div>
							<div class="time">{{item.addtime.split(' ')[0]}}</div>
							<div class="desc">{{ item.introduction }}</div>
							<div class="publisher_item">
								<span class="icon iconfont icon-geren16"></span>
								<span class="label">发布人：</span>
								<span class="text">{{item.name}}</span>
							</div>
						</div>
					</div>
				</div>
				<div class="right_box">
					<div class="list-item" :class="newsIndex11==index?'list-item-active':''"  @mouseenter="newsTabClick11(index)" v-for="(item,index) in newsList" :key="index" v-if="index>=Number(2)&&index<(Number(2) + Number(4))">
						<div class="name">{{item.title}}</div>
						<div class="list-item2" @click="toDetail('newsDetail', item)">
							<div class="desc">{{ item.introduction }}</div>
							<div class="time_item">
								<span class="icon iconfont icon-shijian21"></span>
								<span class="label">发布时间：</span>
								<span class="text">{{item.addtime.split(' ')[0]}}</span>
							</div>
							<div class="publisher_item">
								<span class="icon iconfont icon-geren16"></span>
								<span class="label">发布人：</span>
								<span class="text">{{item.name}}</span>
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
		<div id="animate_recommendhuodongchangdi" class="recommend animate__animated">
			<div class="recommend_title_box">
				<span class="recommend_title">活动场地推荐</span>
				<span class="recommend_subhead">{{'huodongchangdi'.toUpperCase()}} RECOMMEND</span>
			</div>
			<div class="list list20 index-pv1">
				<div class="list-body">
					<div class="list-item" v-for="(item,index) in huodongchangdiRecommend" :key="index" @click="toDetail('huodongchangdiDetail', item)">
						<div class="img">
							<img v-if="preHttp(item.changdifengmian)" :src="item.changdifengmian.split(',')[0]" alt="" />
							<img v-else :src="baseUrl + (item.changdifengmian?item.changdifengmian.split(',')[0]:'')" alt="" />
						</div>
						<div class="infoBox">
							<div class="name">{{item.changdimingcheng}}</div>
							<div class="name">{{item.changdiweizhi}}</div>
							<div class="time_item">
								<span class="icon iconfont icon-shijian21"></span>
								<span class="label">发布时间：</span>
								<span class="text">{{item.addtime.split(' ')[0]}}</span>
							</div>
							<div class="collect_item">
								<span class="icon iconfont icon-shoucang10"></span>
								<span class="label">收藏量：</span>
								<span class="text">{{item.storeupnum}}</span>
							</div>
						</div>
					</div>
				</div>
			</div>
			<div class="moreBtn" @click="moreBtn('huodongchangdi')">
				<span class="text">查看更多</span>
				<i class="icon iconfont icon-gengduo1"></i>
			</div>
		</div>
		<!-- 商品推荐 -->
		<!-- 商品推荐 -->
		<div id="animate_recommendxiaoyuanhuodong" class="recommend animate__animated">
			<div class="recommend_title_box">
				<span class="recommend_title">校园活动推荐</span>
				<span class="recommend_subhead">{{'xiaoyuanhuodong'.toUpperCase()}} RECOMMEND</span>
			</div>
			<div class="list list20 index-pv1">
				<div class="list-body">
					<div class="list-item" v-for="(item,index) in xiaoyuanhuodongRecommend" :key="index" @click="toDetail('xiaoyuanhuodongDetail', item)">
						<div class="img">
							<img v-if="preHttp(item.huodongfengmian)" :src="item.huodongfengmian.split(',')[0]" alt="" />
							<img v-else :src="baseUrl + (item.huodongfengmian?item.huodongfengmian.split(',')[0]:'')" alt="" />
						</div>
						<div class="infoBox">
							<div class="name">{{item.huodongzhuti}}</div>
							<div class="name">{{item.huodongmingcheng}}</div>
							<div class="time_item">
								<span class="icon iconfont icon-shijian21"></span>
								<span class="label">发布时间：</span>
								<span class="text">{{item.addtime.split(' ')[0]}}</span>
							</div>
							<div class="collect_item">
								<span class="icon iconfont icon-shoucang10"></span>
								<span class="label">收藏量：</span>
								<span class="text">{{item.storeupnum}}</span>
							</div>
						</div>
					</div>
				</div>
			</div>
			<div class="moreBtn" @click="moreBtn('xiaoyuanhuodong')">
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
				huodongchangdiRecommend: [],
				xiaoyuanhuodongRecommend: [],


				newsIndex11: Number(2),



			}
		},
		created() {
			this.baseUrl = this.$config.baseUrl;
			this.getNewsList();
			this.getList();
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
			newsTabClick11(index){
				this.newsIndex11 = index
			},
			swiperChanges() {
				setTimeout(()=>{
				},750)
			},


			handleScroll() {
				let arr = [
					{id:'about',css:'animate__'},
					{id:'system',css:'animate__'},
					{id:'animate_recommendhuodongchangdi',css:'animate__'},
					{id:'animate_recommendxiaoyuanhuodong',css:'animate__'},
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
					limit: 8,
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
				autoSortUrl = "huodongchangdi/autoSort";
				if(localStorage.getItem('frontToken')) {
					autoSortUrl = "huodongchangdi/autoSort2";
				}
				data = {
					page: 1,
					limit: 6,
				}
				this.$http.get(autoSortUrl, {params: data}).then(res => {
					if (res.data.code == 0) {
						this.huodongchangdiRecommend = res.data.data.list;
					}
				});
				autoSortUrl = "xiaoyuanhuodong/autoSort";
				if(localStorage.getItem('frontToken')) {
					autoSortUrl = "xiaoyuanhuodong/autoSort2";
				}
				data = {
					page: 1,
					limit: 6,
				}
				this.$http.get(autoSortUrl, {params: data}).then(res => {
					if (res.data.code == 0) {
						this.xiaoyuanhuodongRecommend = res.data.data.list;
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
		margin: 0 auto;
		overflow: hidden;
		display: flex;
		width: 100%;
		justify-content: space-between;
		flex-wrap: wrap;
		.news {
			padding: 0px 10% 40px;
			margin: 0 auto;
			background: #fff;
			width: 100%;
			position: relative;
			order: 12;
			.news_title_box {
				margin: 20px auto;
				background: none;
				display: flex;
				width: 100%;
				flex-wrap: wrap;
				.news_title {
					padding: 0;
					color: #ff6f3c;
					background: none;
					font-weight: 600;
					display: block;
					width: 100%;
					font-size: 30px;
					line-height: 1.5;
					text-align: center;
				}
				.news_subhead {
					margin: 0;
					color: #2b2b2b;
					font-weight: 500;
					display: block;
					width: 100%;
					font-size: 16px;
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
			.list11 {
				padding: 0px;
				margin: 30px auto 0;
				overflow: hidden;
				color: #999;
				background: none;
				display: flex;
				width: 100%;
				font-size: 14px;
				justify-content: space-between;
				.left_box {
					width: 49%;
					.list-item {
						cursor: pointer;
						padding: 10px;
						margin: 0 0 20px;
						overflow: hidden;
						background: #fff;
						display: flex;
						width: 100%;
						justify-content: space-between;
						.img {
							width: auto;
							img {
								object-fit: cover;
								width: 185px;
								transition: all 0.3s;
								height: 178px;
							}
						}
						.infoBox {
							align-content: center;
							display: flex;
							width: calc(100% - 205px);
							align-items: center;
							flex-wrap: wrap;
							.name {
								overflow: hidden;
								color: #000;
								white-space: nowrap;
								font-weight: bold;
								width: 100%;
								font-size: 16px;
								line-height: 26px;
								text-overflow: ellipsis;
							}
							.time {
								margin: 10px 0;
								color: #999;
								width: 100%;
								font-size: 12px;
							}
							.desc {
								margin: 0 0 10px;
								overflow: hidden;
								color: #666;
								width: 100%;
								line-height: 24px;
								height: 48px;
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
						}
					}
					.list-item:hover {
						.img {
							img {
								transform: scale(1.05);
							}
						}
						.infoBox {
							.name {
								color: #ff6f3c;
							}
						}
					}
				}
				.right_box {
					padding: 0;
					overflow: hidden;
					width: 49%;
					height: auto;
					.list-item {
						cursor: pointer;
						background: none;
						display: flex;
						position: relative;
						flex-wrap: wrap;
						.name {
							cursor: pointer;
							padding: 0 50px 0 25px;
							overflow: hidden;
							color: #333;
							white-space: nowrap;
							background: #fff;
							font-weight: 600;
							width: 100%;
							font-size: 16px;
							line-height: 40px;
							position: relative;
							text-overflow: ellipsis;
						}
						.name::before {
							color: #ff6f3c;
							top: 0;
							font-weight: normal;
							font-size: 22px;
							line-height: 40px;
							position: absolute;
							right: 25px;
							content: "+";
						}
						.list-item2 {
							border: 0px dashed #bbbbbb;
							padding: 0 25px;
							margin: 0;
							overflow: hidden;
							background: #fff;
							display: block;
							border-width: 0 0 0px;
							opacity: 0;
							transition: all 0.5s;
							height: 0;
							.desc {
								padding: 0 10px;
								margin: 10px 0;
								overflow: hidden;
								color: #666;
								width: 100%;
								font-size: 14px;
								line-height: 24px;
								height: 72px;
							}
							.time_item {
								padding: 0 10px;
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
								padding: 0 10px;
								margin: 5px 0 0;
								display: inline-block;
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
								padding: 0 10px;
								margin: 5px 0 0;
								display: inline-block;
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
								padding: 0 10px;
								margin: 5px 0 0;
								display: inline-block;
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
								padding: 0 10px;
								margin: 5px 0 0;
								display: inline-block;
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
					}
					.list-item.list-item-active {
						.name {
							color: #fff;
							background: #ff6f3c;
						}
						.name::before {
							color: #fff;
							content: "-";
						}
						.list-item2 {
							padding: 0 25px 16px;
							margin: 0 0 10px;
							display: block;
							opacity: 1;
							transition: all 0.5s;
							height: 244px;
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
			padding: 0 10% 60px;
			margin: 0 auto 0;
			background: #fff;
			width: 100%;
			position: relative;
			order: 1;
			.recommend_title_box {
				margin: 20px auto;
				background: none;
				display: flex;
				width: 100%;
				justify-content: center;
				flex-wrap: wrap;
				.recommend_title {
					padding: 0;
					color: rgba(255,111,60,1);
					background: none;
					font-weight: 600;
					display: block;
					width: 100%;
					font-size: 30px;
					line-height: 1.5;
					text-align: center;
				}
				.recommend_subhead {
					margin: 0;
					color: #2b2b2b;
					font-weight: 500;
					display: block;
					width: auto;
					font-size: 18px;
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
			.list20 {
				margin: 0px auto;
				overflow: hidden;
				color: #666;
				background: none;
				width: 100%;
				clear: both;
				font-size: 14px;
				.list-body {
					margin: 10px auto 0 -10px;
					display: flex;
					width: calc(100% + 20px);
					position: relative;
					flex-wrap: wrap;
					.list-item {
						border: 0px solid #fff;
						margin: 0 10px 15px;
						z-index: 99;
						overflow: hidden;
						width: calc(33.33% - 20px);
						position: relative;
						height: 350px;
						.img {
							border: 0px solid #fff;
							width: 100%;
							height: 100%;
							img {
								object-fit: cover;
								width: 100%;
								height: 100%;
							}
						}
						.infoBox {
							padding: 12px 0;
							bottom: -300px;
							display: flex;
							transition: all 0.5s;
							flex-wrap: wrap;
							flex-direction: column;
							left: 0px;
							background: rgba(205,205,205,.8);
							width: 100%;
							justify-content: flex-start;
							align-items: center;
							position: absolute;
							text-align: center;
							height: 350px;
							.name {
								padding: 0px 10px;
								overflow: hidden;
								color: #333;
								white-space: nowrap;
								display: block;
								width: 100%;
								font-size: 15px;
								line-height: 30px;
								text-overflow: ellipsis;
								height: 30px;
							}
							.price {
								padding: 0px 10px;
								color: #f00;
								font-size: 16px;
								line-height: 30px;
							}
							.time_item {
								padding: 0;
								.icon {
									margin: 0 2px 0 0;
									line-height: 30px;
								}
								.label {
									line-height: 30px;
								}
								.text {
									line-height: 30px;
								}
							}
							.publisher_item {
								padding: 0;
								.icon {
									margin: 0 2px 0 0;
									line-height: 30px;
								}
								.label {
									line-height: 30px;
								}
								.text {
									line-height: 30px;
								}
							}
							.like_item {
								padding: 0;
								.icon {
									margin: 0 2px 0 0;
									line-height: 30px;
								}
								.label {
									line-height: 30px;
								}
								.text {
									line-height: 30px;
								}
							}
							.collect_item {
								padding: 0;
								.icon {
									margin: 0 2px 0 0;
									line-height: 30px;
								}
								.label {
									line-height: 30px;
								}
								.text {
									line-height: 30px;
								}
							}
							.view_item {
								padding: 0;
								.icon {
									margin: 0 2px 0 0;
									line-height: 30px;
								}
								.label {
									line-height: 30px;
								}
								.text {
									line-height: 30px;
								}
							}
						}
					}
					.list-item:hover {
						border: 0px solid #339933;
						cursor: pointer;
						.img {
							border: 0px solid #68bf68;
							img {
								transform: scale(1.05);
								transition: all 0.5s ease-out;
							}
						}
						.infoBox {
							bottom: 0;
							background: rgba(255,255,255,.8);
							justify-content: center;
							height: 350px;
						}
					}
				}
			}
			.moreBtn {
				border: 0px solid #ddd;
				cursor: pointer;
				border-radius: 0px;
				margin: 0px auto 0;
				top: 0;
				background: #6aac5a;
				display: none;
				width: 120px;
				line-height: 40px;
				justify-content: center;
				position: absolute;
				right: 7%;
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
