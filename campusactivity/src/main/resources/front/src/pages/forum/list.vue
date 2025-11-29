<template>
	<div class="forum-preview">
		<div class="forum-title">
			<div>论坛</div>
		</div>
		<el-form :inline="true" :model="formSearch" class="list-form-pv">
			<el-form-item class="search-item">
				<el-input v-model="title" placeholder="标题"></el-input>
			</el-form-item>
			<div class="search-btn-item">
				<el-button class="searchBtn" type="primary" @click="getForumList(1)">
					<span class="icon iconfont icon-fangdajing07"></span>
					查询
				</el-button>
				<el-button class="pubBtn" type="primary" @click="toForumAdd">
					<span class="icon iconfont icon-tianjia13"></span>
					发布帖子
				</el-button>
			</div>
		</el-form>
		<div class="category-list">
			<div class="item" @click="categoryClick(0)" :class="categoryIndex == 0 ? 'active' : ''">全部</div>
			<div v-for="(item,index) in categoryList" @click="categoryClick(index+1)" :key="index" class="item" :class="categoryIndex == index+1 ? 'active' : ''">{{item.typename}}</div>
		</div>
		<div class="z-box">
			<div class="section-content" v-for="item in forumList" :key="item.id" @click.stop="toForumDetail(item)">
				<img class="item-img" :src="$config.baseUrl + item.cover.split(',')[0]" @click.stop="imgPreView($config.baseUrl + item.cover.split(',')[0])" />
				<div class="item-title">{{item.title}}</div>
				<div class="item-user">发布人：{{item.isanon==1&&item.userid!=userid?'匿名':item.username}}</div>
				<div class="item-time">{{item.addtime}}</div>
			</div>
		</div>
		<el-pagination
			background
			id="pagination" class="pagination"
			:pager-count="7"
			:page-size="pageSize"
			:page-sizes="pageSizes"
			prev-text="<"
			next-text=">"
			:hide-on-single-page="true"
			:layout='["total","prev","pager","next","sizes","jumper"].join()'
			:total="total"
			@current-change="curChange"
			@size-change="sizeChange"
			@prev-click="prevClick"
			@next-click="nextClick"
			></el-pagination>
		<el-dialog title="预览图" :visible.sync="previewVisible" width="50%">
			<img :src="previewImg" alt="" style="width: 100%;">
		</el-dialog>
	</div>
</template>

<script>
	export default {
		//数据集合
		data() {
			return {
				formSearch: {},
				title: '',
				layouts: '',
				forumList: [],
				total: 1,
				pageSize: 10,
				pageSizes: [],
				totalPage: 1,
				previewImg: '',
				previewVisible: false,
				userid: Number(localStorage.getItem('frontUserid')),
				categoryIndex: 0,
				categoryList: [],
			}
		},
		created() {
			this.getCategoryList()
		},
		watch:{
			$route(newValue){
				this.getCategoryList()
			}
		},
		//方法集合
		methods: {
			getCategoryList(){
				this.$http.get('forumtype/list', {params: {
					limit: 1000
				}}).then(res => {
					if (res.data.code == 0) {
						this.categoryList = res.data.data.list
						if(this.$route.query.homeFenlei){
							for(let i=0;i<this.categoryList.length;i++) {
								if(this.$route.query.homeFenlei == this.categoryList[i].typename) {
									this.categoryIndex = i + 1;
									const currentRoute = this.$route;
									const routeWithoutQuery = { ...currentRoute };
									delete routeWithoutQuery.query;
									this.$router.replace(routeWithoutQuery)
									break;
								}
							}
						}
						this.getForumList(1);
					}
				});
			},
			categoryClick(index) {
				this.categoryIndex = index
				this.getForumList()
			},
			imgPreView(url){
				this.previewImg = url
				this.previewVisible = true
			},
			getForumList(page) {
				let params = {
					page,
					limit: this.pageSize,
					isdone: '开放',
					sort: 'istop,toptime',
					order: 'desc,desc',
					delflag: 0,
				};
				let searchWhere = {};
				if(this.title != '') searchWhere.title = '%' + this.title + '%';
				if(this.categoryIndex!=0){
					searchWhere.typename = this.categoryList[this.categoryIndex - 1].typename
				}
				this.$http.get('forum/flist', {params: Object.assign(params, searchWhere)}).then(res => {
					if (res.data.code == 0) {
						this.forumList = res.data.data.list;
						this.total = res.data.data.total;
						this.pageSize = Number(res.data.data.pageSize);
						this.totalPage = res.data.data.totalPage;
						if(this.pageSizes.length==0){
							this.pageSizes = [this.pageSize, this.pageSize*2, this.pageSize*3, this.pageSize*5];
						}
					}
				});
			},
			curChange(page) {
				this.getForumList(page);
			},
			prevClick(page) {
				this.getForumList(page);
			},
			sizeChange(size){
				this.pageSize = size
				this.getForumList(1);
			},
			nextClick(page) {
				this.getForumList(page);
			},
			toForumAdd() {
				this.$router.push('/index/forumAdd');
			},
			toForumDetail(item) {
				this.$router.push({path: '/index/forumDetail', query: {id: item.id}});
			}
		}
	}
</script>

<style rel="stylesheet/scss" lang="scss" scoped>
	.forum-preview {
				padding: 0 10%;
				margin: 0px auto;
				align-content: flex-start;
				background: none;
				display: flex;
				width: 100%;
				align-items: flex-start;
				position: relative;
				flex-wrap: wrap;
				.forum-title {
						margin: 20px auto;
						width: 100%;
						div {
								padding: 0;
								color: #ff6f3c;
								background: url() no-repeat left center / 40px 100%;
								font-weight: 600;
								display: block;
								width: 100%;
								font-size: 30px;
								border-color: #e61f4d;
								border-width: 0 0 0px;
								line-height: 40px;
								border-style: solid;
								text-align: center;
							}
		}
		.list-form-pv {
						padding: 10px;
						margin: 10px 0;
						background: none;
						display: flex;
						width: 100%;
						justify-content: center;
						align-items: center;
						flex-wrap: wrap;
						height: auto;
						.search-item {
								margin: 0 10px;
								/deep/ .el-form-item__content {
										display: flex;
										align-items: center;
									}
				.el-input {
										width: 100%;
									}
				.el-input /deep/ .el-input__inner {
										border: 1px solid #ddd;
										border-radius: 0px;
										padding: 0 10px;
										margin: 0;
										outline: none;
										color: #666;
										width: 500px;
										font-size: 16px;
										line-height: 42px;
										height: 42px;
									}
			}
			.search-btn-item {
								display: flex;
								.searchBtn {
										cursor: pointer;
										border: 0;
										border-radius: 0px;
										padding: 0px 15px;
										margin: 0 10px 0 0;
										outline: none;
										background: #ff6f3c;
										width: auto;
										font-size: 16px;
										line-height: 42px;
										height: 42px;
										.icon {
												margin: 0 5px 0 0;
												color: #fff;
											}
				}
				
				.searchBtn:hover {
										opacity: 0.8;
									}
				
				.pubBtn {
										cursor: pointer;
										border: 0;
										border-radius: 0px;
										padding: 0px 15px;
										margin: 0 10px 0 0;
										outline: none;
										color: #fff;
										background: #339933;
										width: auto;
										font-size: 16px;
										line-height: 42px;
										height: 42px;
										.icon {
												margin: 0 5px 0 0;
												color: #fff;
												font-size: 16px;
											}
				}
				
				.pubBtn:hover {
										opacity: 0.8;
									}
			}
		}
		.category-list {
						border: 0px solid #eee;
						padding: 90px 0 0;
						margin: 20px 30px 0 0;
						background: url(http://codegen.caihongy.cn/20251009/14e9104851cb4c37be3b59375a475286.png) no-repeat left top,#fff;
						display: flex;
						width: 250px;
						justify-content: center;
						flex-wrap: wrap;
						height: auto;
						order: 3;
						.item {
								cursor: pointer;
								border: 0;
								padding: 0 20px;
								margin: 0 0 10px;
								color: #fff;
								font-weight: 600;
								display: flex;
								font-size: 16px;
								border-color: #1f4542;
								line-height: 45px;
								border-radius: 0;
								background: url(http://codegen.caihongy.cn/20251009/1be961db22cd43b4900658427f304fd3.png) no-repeat 95% center,#ff6f3c;
								width: 100%;
								border-width: 0 0 0px;
								align-items: center;
								border-style: solid;
							}
			
			.item:hover {
								padding: 0 20px;
								color: #fff;
								background: url(http://codegen.caihongy.cn/20251009/1be961db22cd43b4900658427f304fd3.png) no-repeat 95% center,#ff6f3c90;
								font-weight: 600;
								width: 100%;
								font-size: 16px;
								line-height: 45px;
							}
			
			.item.active {
								padding: 0 20px;
								margin: 0 0 10px;
								color: #fff;
								background: url(http://codegen.caihongy.cn/20251009/1be961db22cd43b4900658427f304fd3.png) no-repeat 95% center,#ff6f3c90;
								font-weight: 600;
								width: 100%;
								font-size: 16px;
								border-color: #1f4542;
								border-width: 0 0 0px;
								line-height: 45px;
								border-style: solid;
							}
		}
		.z-box {
						padding: 0;
						margin: 20px 0 0 0;
						align-content: space-between;
						flex: 1;
						display: flex;
						width: calc(100% - 350px);
						flex-wrap: wrap;
						order: 4;
						.section-content {
								cursor: pointer;
								border-radius: 10px;
								padding: 20px;
								margin: 0 10px 20px;
								background: #fff;
								display: flex;
								width: calc(50% - 20px);
								border-color: #eee;
								border-width: 1px;
								align-items: center;
								border-style: solid;
								.item-img {
										border-radius: 4px;
										margin: 0 10px 0 0;
										width: 40px;
										transition: all .4s;
										height: 40px;
									}
				.item-title {
										color: #666;
										flex: 1;
										font-size: 16px;
									}
				.item-user {
										margin: 0 20px 0 0;
										color: #999;
										font-size: 15px;
									}
				.item-time {
										color: #999;
										font-size: 15px;
									}
			}
			.section-content:hover {
								.item-title {
										color: #ff6f3c;
									}
				.item-user {
										color: #ff6f3c;
									}
				.item-time {
										color: #ff6f3c;
									}
			}
		}
	}
</style>
