















<template>
	<div class="add-update-preview">
		<el-form
			class="add-update-form"
			ref="ruleForm"
			:model="ruleForm"
			:rules="rules"
			label-width="200px"
			>
			<el-form-item class="add-item" label="活动主题" prop="huodongzhuti">
				<el-input v-model="ruleForm.huodongzhuti" 
					placeholder="活动主题" clearable :readonly="ro.huodongzhuti"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="活动名称" prop="huodongmingcheng">
				<el-input v-model="ruleForm.huodongmingcheng" 
					placeholder="活动名称" clearable :readonly="ro.huodongmingcheng"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="主办方" prop="zhubanfang">
				<el-input v-model="ruleForm.zhubanfang" 
					placeholder="主办方" clearable :readonly="ro.zhubanfang"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="活动地点" prop="huodongdidian">
				<el-input v-model="ruleForm.huodongdidian" 
					placeholder="活动地点" clearable :readonly="ro.huodongdidian"></el-input>
			</el-form-item>
			<el-form-item class="add-item"  label="活动类型" prop="huodongleixing">
				<el-select v-model="ruleForm.huodongleixing" placeholder="请选择活动类型" :disabled="ro.huodongleixing"  filterable>
					<el-option
						v-for="(item,index) in huodongleixingOptions"
						:key="index"
						:label="item"
						:value="item">
					</el-option>
				</el-select>
			</el-form-item>
			<el-form-item class="add-item" label="活动规模" prop="huodongguimo">
				<el-input v-model="ruleForm.huodongguimo" 
					placeholder="活动规模" clearable :readonly="ro.huodongguimo"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="活动封面" v-if="type!='cross' || (type=='cross' && !ro.huodongfengmian)" prop="huodongfengmian">
				<file-upload
					tip="点击上传活动封面"
					action="file/upload"
					:limit="3"
					:multiple="true"
					:disabled="ro.huodongfengmian"
					:fileUrls="ruleForm.huodongfengmian?ruleForm.huodongfengmian:''"
					@change="huodongfengmianUploadChange"
					></file-upload>
			</el-form-item>
			<el-form-item class="add-item" v-else label="活动封面" prop="huodongfengmian">
				<img v-if="ruleForm.huodongfengmian.substring(0,4)=='http'" class="upload-img" v-bind:key="index" :src="ruleForm.huodongfengmian.split(',')[0]">
				<img v-else class="upload-img" v-bind:key="index" v-for="(item,index) in ruleForm.huodongfengmian.split(',')" :src="baseUrl+item">
			</el-form-item>
			<el-form-item class="add-item" label="剩余名额" prop="shengyuminge">
				<el-input v-model.number="ruleForm.shengyuminge" 
					placeholder="剩余名额" clearable :readonly="ro.shengyuminge"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="开始时间" prop="kaishishijian">
				<el-date-picker
					:disabled="ro.kaishishijian"
					value-format="yyyy-MM-dd HH:mm:ss"
					v-model="ruleForm.kaishishijian" 
					type="datetime"
					:picker-options="kaishishijianPickerOptions"
					placeholder="开始时间">
				</el-date-picker>
			</el-form-item>
			<el-form-item class="add-item" label="结束时间" prop="jieshushijian">
				<el-date-picker
					:disabled="ro.jieshushijian"
					value-format="yyyy-MM-dd HH:mm:ss"
					v-model="ruleForm.jieshushijian" 
					type="datetime"
					:picker-options="jieshushijianPickerOptions"
					placeholder="结束时间">
				</el-date-picker>
			</el-form-item>
			<el-form-item class="add-item"  label="可报名状态" prop="kebaomingzhuangtai">
				<el-select v-model="ruleForm.kebaomingzhuangtai" placeholder="请选择可报名状态" :disabled="ro.kebaomingzhuangtai"  filterable>
					<el-option
						v-for="(item,index) in kebaomingzhuangtaiOptions"
						:key="index"
						:label="item"
						:value="item">
					</el-option>
				</el-select>
			</el-form-item>
			<el-form-item class="add-item" label="报名条件" prop="baomingtiaojian">
				<el-input v-model="ruleForm.baomingtiaojian" 
					placeholder="报名条件" clearable :readonly="ro.baomingtiaojian"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="简介" prop="jianjie">
				<el-input v-model="ruleForm.jianjie" 
					placeholder="简介" clearable :readonly="ro.jianjie"></el-input>
			</el-form-item>

			<el-form-item class="add-btn-item">
				<el-button class="submitBtn"  type="primary" @click="onSubmit">
					<span class="icon iconfont icon-xiugai17"></span>
					<span class="text">提交信息</span>
				</el-button>
				<el-button class="closeBtn" @click="back()">
					<span class="icon iconfont icon-shanchu8"></span>
					<span class="text">取消</span>
				</el-button>
			</el-form-item>
		</el-form>
	</div>
</template>

<script>
	export default {
		data() {
			return {
				id: '',
				baseUrl: '',
				ro:{
					huodongzhuti : false,
					huodongmingcheng : false,
					zhubanfang : false,
					huodongdidian : false,
					huodongleixing : false,
					huodongguimo : false,
					huodongfengmian : false,
					shengyuminge : false,
					kaishishijian : false,
					jieshushijian : false,
					kebaomingzhuangtai : false,
					baomingtiaojian : false,
					jianjie : false,
					clicktime : false,
					discussnum : false,
					storeupnum : false,
				},
				type: '',
				userTableName: localStorage.getItem('UserTableName'),
				ruleForm: {
					huodongzhuti: '',
					huodongmingcheng: '',
					zhubanfang: '',
					huodongdidian: '',
					huodongleixing: '',
					huodongguimo: '',
					huodongfengmian: '',
					shengyuminge: '',
					kaishishijian: '',
					jieshushijian: '',
					kebaomingzhuangtai: '进行中' ,
					baomingtiaojian: '',
					jianjie: '',
					clicktime: '',
					discussnum: '',
					storeupnum: '',
				},
				huodongleixingOptions: [],
				kebaomingzhuangtaiOptions: [],

				// 只能选择今天和之后日期
				kaishishijianPickerOptions: {
					disabledDate(time) {
						return time.getTime() < Date.now() - 8.64e7;
					}
				},
				// 只能选择今天和之后日期
				jieshushijianPickerOptions: {
					disabledDate(time) {
						return time.getTime() < Date.now() - 8.64e7;
					}
				},
				rules: {
					huodongzhuti: [
					],
					huodongmingcheng: [
					],
					zhubanfang: [
					],
					huodongdidian: [
					],
					huodongleixing: [
					],
					huodongguimo: [
					],
					huodongfengmian: [
					],
					shengyuminge: [
						{ validator: this.$validate.isIntNumer, trigger: 'blur' },
					],
					kaishishijian: [
						{ required: true, message: '开始时间不能为空', trigger: 'blur' },
					],
					jieshushijian: [
						{ required: true, message: '结束时间不能为空', trigger: 'blur' },
					],
					kebaomingzhuangtai: [
					],
					baomingtiaojian: [
					],
					jianjie: [
					],
					clicktime: [
					],
					discussnum: [
						{ validator: this.$validate.isIntNumer, trigger: 'blur' },
					],
					storeupnum: [
						{ validator: this.$validate.isIntNumer, trigger: 'blur' },
					],
				},
				centerType: false,
			};
		},
		computed: {
			sessionForm() {
				return JSON.parse(localStorage.getItem('sessionForm'))
			},



		},
		components: {
		},
		created() {
			if(this.$route.query.centerType){
				this.centerType = true
			}
			//this.bg();
			let type = this.$route.query.type ? this.$route.query.type : '';
			this.init(type);
			this.baseUrl = this.$config.baseUrl;
		},
		methods: {
			getMakeZero(s) {
				return s < 10 ? '0' + s : s;
			},
			// 下载
			download(file ){
				window.open(`${file}`)
			},
			// 初始化
			init(type) {
				this.type = type;
				if(type=='cross'){
					var obj = JSON.parse(localStorage.getItem('crossObj'));
					for (var o in obj){
						if(o=='huodongzhuti'){
							this.ruleForm.huodongzhuti = obj[o];
							this.ro.huodongzhuti = true;
							continue;
						}
						if(o=='huodongmingcheng'){
							this.ruleForm.huodongmingcheng = obj[o];
							this.ro.huodongmingcheng = true;
							continue;
						}
						if(o=='zhubanfang'){
							this.ruleForm.zhubanfang = obj[o];
							this.ro.zhubanfang = true;
							continue;
						}
						if(o=='huodongdidian'){
							this.ruleForm.huodongdidian = obj[o];
							this.ro.huodongdidian = true;
							continue;
						}
						if(o=='huodongleixing'){
							this.ruleForm.huodongleixing = obj[o];
							this.ro.huodongleixing = true;
							continue;
						}
						if(o=='huodongguimo'){
							this.ruleForm.huodongguimo = obj[o];
							this.ro.huodongguimo = true;
							continue;
						}
						if(o=='huodongfengmian'){
							this.ruleForm.huodongfengmian = obj[o]?obj[o].split(",")[0]:'';
							this.ro.huodongfengmian = true;
							continue;
						}
						if(o=='shengyuminge'){
							this.ruleForm.shengyuminge = obj[o];
							this.ro.shengyuminge = true;
							continue;
						}
						if(o=='kaishishijian'){
							this.ruleForm.kaishishijian = obj[o];
							this.ro.kaishishijian = true;
							continue;
						}
						if(o=='jieshushijian'){
							this.ruleForm.jieshushijian = obj[o];
							this.ro.jieshushijian = true;
							continue;
						}
						if(o=='kebaomingzhuangtai'){
							this.ruleForm.kebaomingzhuangtai = obj[o];
							this.ro.kebaomingzhuangtai = true;
							continue;
						}
						if(o=='baomingtiaojian'){
							this.ruleForm.baomingtiaojian = obj[o];
							this.ro.baomingtiaojian = true;
							continue;
						}
						if(o=='jianjie'){
							this.ruleForm.jianjie = obj[o];
							this.ro.jianjie = true;
							continue;
						}
						if(o=='clicktime'){
							this.ruleForm.clicktime = obj[o];
							this.ro.clicktime = true;
							continue;
						}
						if(o=='discussnum'){
							this.ruleForm.discussnum = obj[o];
							this.ro.discussnum = true;
							continue;
						}
						if(o=='storeupnum'){
							this.ruleForm.storeupnum = obj[o];
							this.ro.storeupnum = true;
							continue;
						}
					}
					this.ruleForm.kebaomingzhuangtai = '进行中'; 				}else if(type=='edit'){
					this.info()
				}
				// 获取用户信息
				this.$http.get(this.userTableName + '/session', {emulateJSON: true}).then(res => {
					if (res.data.code == 0) {
						var json = res.data.data;
					}
				});
				this.$http.get('option/huodongleixing/huodongleixing', {}).then(res => {
					if (res.data.code == 0) {
						this.huodongleixingOptions = res.data.data;
					}
				});
				this.kebaomingzhuangtaiOptions = "进行中,已结束".split(',')

				if (localStorage.getItem('raffleType') && localStorage.getItem('raffleType') != null) {
					localStorage.removeItem('raffleType')
					setTimeout(() => {
						this.onSubmit()
					}, 300)
				}
			},

			// 多级联动参数
			// 多级联动参数
			info() {
				this.$http.get(`xiaoyuanhuodong/detail/${this.$route.query.id}`, {emulateJSON: true}).then(res => {
					if (res.data.code == 0) {
						this.ruleForm = res.data.data;
					}
				});
			},
			// 提交
			async onSubmit() {
				if(!this.ruleForm.id) {
					delete this.ruleForm.userid
				}
				await this.$refs["ruleForm"].validate(async valid => {
					if(valid) {
						if(this.type=='cross'){
							var statusColumnName = localStorage.getItem('statusColumnName');
							var statusColumnValue = localStorage.getItem('statusColumnValue');
							if(statusColumnName && statusColumnName!='') {
								var obj = JSON.parse(localStorage.getItem('crossObj'));
								if(!statusColumnName.startsWith("[")) {
									for (var o in obj){
										if(o==statusColumnName){
											obj[o] = statusColumnValue;
										}
									}
									var table = localStorage.getItem('crossTable');
									await this.$http.post(table+'/update', obj).then(res => {});
								}
							}
						}

						await this.$http.post(`xiaoyuanhuodong/${this.ruleForm.id?'update':this.centerType?'save':'add'}`, this.ruleForm).then(async res => {
							if (res.data.code == 0) {
								await this.$message({
									message: '操作成功',
									type: 'success',
									duration: 1500,
									onClose: () => {
										this.$router.go(-1);
										
									}
								});
							} else {
								this.$message({
									message: res.data.msg,
									type: 'error',
									duration: 1500
								});
							}
						});
					}
				});
			},
			// 获取uuid
			getUUID () {
				return new Date().getTime();
			},
			// 返回
			back() {
				this.$router.go(-1);
			},
			huodongfengmianUploadChange(fileUrls) {
				this.ruleForm.huodongfengmian = fileUrls.replace(new RegExp(this.$config.baseUrl,"g"),"");
			},
		}
	};
</script>

<style rel="stylesheet/scss" lang="scss" scoped>
	.add-update-preview {
		padding: 20px 10% 40px;
		margin: 10px auto;
		background: none;
		width: 100%;
		position: relative;
		.add-update-form {
			border: 0px solid #eee;
			border-radius: 10px;
			padding: 40px 20% 20px 10%;
			background: #fff;
			width: 100%;
			position: relative;
			.add-item.el-form-item {
				padding: 0;
				margin: 0 0 24px;
				background: none;
				/deep/ .el-form-item__label {
					padding: 0 10px 0 0;
					color: #333;
					white-space: nowrap;
					font-weight: 500;
					width: 200px;
					font-size: 16px;
					line-height: 40px;
					text-align: right;
				}
				/deep/ .el-form-item__content {
					margin-left: 200px;
				}
				.el-input {
					width: 100%;
				}
				.el-input /deep/ .el-input__inner {
					border: 1px solid #eee;
					border-radius: 0px;
					padding: 0 12px;
					box-shadow: none;
					outline: none;
					color: #666;
					width: 100%;
					font-size: 16px;
					height: 40px;
				}
				.el-input /deep/ .el-input__inner[readonly="readonly"] {
					border: 0;
					cursor: not-allowed;
					border-radius: 4px;
					padding: 0 12px;
					box-shadow: none;
					outline: none;
					color: #999;
					width: 100%;
					font-size: 16px;
					height: 40px;
				}
				.el-input-number /deep/ .el-input__inner {
					text-align: left;
					border: 1px solid #eee;
					border-radius: 0px;
					padding: 0 12px;
					box-shadow: none;
					outline: none;
					color: #666;
					width: 100%;
					font-size: 16px;
					height: 40px;
				}
				.el-input-number /deep/ .is-disabled .el-input__inner {
					text-align: left;
					border: 0;
					cursor: not-allowed;
					border-radius: 4px;
					padding: 0 12px;
					box-shadow: none;
					outline: none;
					color: #999;
					width: 100%;
					font-size: 16px;
					height: 40px;
				}
				.el-input-number /deep/ .el-input-number__decrease {
					display: none;
				}
				.el-input-number /deep/ .el-input-number__increase {
					display: none;
				}
				.el-select {
					width: 100%;
				}
				.el-select /deep/ .el-input__inner {
					border: 1px solid #eee;
					border-radius: 0px;
					padding: 0 10px;
					box-shadow: none;
					outline: none;
					color: rgba(64, 158, 255, 1);
					width: 100%;
					font-size: 14px;
					height: 40px;
				}
				.el-select /deep/ .is-disabled .el-input__inner {
					border: 0;
					cursor: not-allowed;
					border-radius: 4px;
					padding: 0 10px;
					box-shadow: none;
					outline: none;
					color: #999;
					background: #eee;
					width: 100%;
					font-size: 14px;
					height: 40px;
				}
				.el-date-editor {
					width: 100%;
				}
				.el-date-editor /deep/ .el-input__inner {
					border: 1px solid #eee;
					border-radius: 0px;
					padding: 0 10px 0 30px;
					box-shadow: none;
					outline: none;
					color: #666;
					width: 100%;
					font-size: 16px;
					height: 40px;
				}
				.el-date-editor /deep/ .el-input__inner[readonly="readonly"] {
					border: 0;
					cursor: not-allowed;
					border-radius: 4px;
					padding: 0 10px 0 30px;
					box-shadow: none;
					outline: none;
					color: #999;
					background: #eee;
					width: 100%;
					font-size: 16px;
					height: 40px;
				}
				/deep/ .el-upload--picture-card {
					background: transparent;
					border: 0;
					border-radius: 0;
					width: auto;
					height: auto;
					line-height: initial;
					vertical-align: middle;
				}
				/deep/ .upload .upload-img {
					border: 1px solid #eee;
					cursor: pointer;
					border-radius: 0px;
					color: #999;
					width: 80px;
					font-size: 26px;
					line-height: 80px;
					text-align: center;
					height: 80px;
				}
				/deep/ .el-upload-list .el-upload-list__item {
					border: 1px solid #eee;
					cursor: pointer;
					border-radius: 0px;
					color: #999;
					width: 80px;
					font-size: 26px;
					line-height: 80px;
					text-align: center;
					height: 80px;
					font-size: 14px;
					line-height: 1.8;
				}
				/deep/ .el-upload .el-icon-plus {
					border: 1px solid #eee;
					cursor: pointer;
					border-radius: 0px;
					color: #999;
					width: 80px;
					font-size: 26px;
					line-height: 80px;
					text-align: center;
					height: 80px;
				}
				/deep/ .el-upload__tip {
					color: #666;
					font-size: 16px;
				}
				.el-textarea /deep/ .el-textarea__inner {
					border: 1px solid #eee;
					border-radius: 0px;
					padding: 12px;
					box-shadow: none;
					outline: none;
					color: #666;
					width: 100%;
					font-size: 16px;
					height: auto;
				}
				.el-textarea /deep/ .el-textarea__inner[readonly="readonly"] {
					border: 0;
					cursor: not-allowed;
					border-radius: 4px;
					padding: 12px;
					box-shadow: none;
					outline: none;
					color: #999;
					width: 100%;
					font-size: 16px;
					height: auto;
				}
				/deep/ .el-input__inner::placeholder {
					color: #123;
					font-size: 16px;
				}
				/deep/ textarea::placeholder {
					color: #123;
					font-size: 16px;
				}
				.editor {
					background-color: #fff;
					border-radius: 0;
					padding: 0;
					box-shadow: none;
					margin: 0;
					width: 100%;
					border-color: #ccc;
					border-width: 0;
					border-style: solid;
					height: auto;
				}
				.editor /deep/.ql-toolbar {
					border: 1px solid #eee;
					background: none;
					border-width: 1px 1px 0;
				}
				.editor /deep/.ql-container {
					border: 1px solid #eee;
					background: none;
					min-height: 180px;
				}
				.editor /deep/.ql-container .ql-blank::before {
					color: #999;
				}
				.upload-img {
					object-fit: cover;
					width: 120px;
					height: 120px;
				}
				.viewBtn {
					border: 0;
					cursor: pointer;
					padding: 0 20px;
					margin: 0;
					color: #fff;
					display: inline-block;
					font-size: 14px;
					line-height: 34px;
					border-radius: 4px;
					outline: none;
					background: #ff6f3c;
					width: auto;
					height: 34px;
				}
				.viewBtn:hover {
					opacity: 0.7;
				}
				.unviewBtn {
					border: 0;
					cursor: pointer;
					padding: 0 20px;
					margin: 0;
					color: #666;
					display: inline-block;
					font-size: 14px;
					line-height: 34px;
					border-radius: 4px;
					outline: none;
					background: #ddd;
					width: auto;
					height: 34px;
				}
				.unviewBtn:hover {
					opacity: 0.8;
				}
			}
			.add-btn-item {
				padding: 0;
				margin: 20px auto;
				width: 100%;
				text-align: center;
				.submitBtn {
					border: 0;
					cursor: pointer;
					border-radius: 0px;
					padding: 0 15px;
					margin: 0 20px 0 0;
					outline: none;
					background: #ff6f3c;
					display: inline-block;
					width: auto;
					font-size: 14px;
					line-height: 40px;
					height: 40px;
					.icon {
						color: rgba(255, 255, 255, 1);
					}
					.text {
						color: rgba(255, 255, 255, 1);
						font-size: 16px;
					}
				}
				.submitBtn:hover {
					opacity: 0.7;
					.icon {
						color: #fff;
					}
					.text {
						color: #fff;
					}
				}
				.closeBtn {
					border: 0;
					cursor: pointer;
					padding: 0 15px 0 10px;
					margin: 0 20px 0 0;
					display: inline-block;
					font-size: 16px;
					line-height: 40px;
					border-radius: 0px;
					outline: none;
					background: #ff6f3c20;
					width: auto;
					min-width: 120px;
					height: 40px;
					.icon {
						color: #ff6f3c;
						font-size: 18px;
					}
					.text {
						color: #ff6f3c;
						font-size: 16px;
					}
				}
				.closeBtn:hover {
					opacity: 0.7;
					.icon {
					}
					.text {
					}
				}
			}
		}
	}
	.el-date-editor.el-input {
		width: auto;
	}
</style>
