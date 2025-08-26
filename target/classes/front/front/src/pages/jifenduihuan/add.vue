<template>
	<div class="add-update-preview">
		<el-form
			class="add-update-form"
			ref="ruleForm"
			:model="ruleForm"
			:rules="rules"
			label-width="180px"
			>
			<el-form-item class="add-item" label="徽章编号" prop="huizhangbianhao">
				<el-input v-model="ruleForm.huizhangbianhao" 
					placeholder="徽章编号" clearable :disabled=" false  ||ro.huizhangbianhao"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="徽章名称" prop="huizhangmingcheng">
				<el-input v-model="ruleForm.huizhangmingcheng" 
					placeholder="徽章名称" clearable :disabled=" false  ||ro.huizhangmingcheng"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="徽章图片" v-if="type!='cross' || (type=='cross' && !ro.huizhangtupian)" prop="huizhangtupian">
				<file-upload
					tip="点击上传徽章图片"
					action="file/upload"
					:limit="3"
					:multiple="true"
					:fileUrls="ruleForm.huizhangtupian?ruleForm.huizhangtupian:''"
					@change="huizhangtupianUploadChange"
					></file-upload>
			</el-form-item>
			<el-form-item class="add-item" v-else label="徽章图片" prop="huizhangtupian">
				<img v-if="ruleForm.huizhangtupian.substring(0,4)=='http'" class="upload-img" v-bind:key="index" :src="ruleForm.huizhangtupian.split(',')[0]">
				<img v-else class="upload-img" v-bind:key="index" v-for="(item,index) in ruleForm.huizhangtupian.split(',')" :src="baseUrl+item">
			</el-form-item>
			<el-form-item class="add-item" label="兑换数量" prop="huizhangshuliang">
				<el-input v-model.number="ruleForm.huizhangshuliang" 
					placeholder="兑换数量" clearable :disabled=" false  ||ro.huizhangshuliang"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="所需积分" prop="suoxujifen">
				<el-input v-model.number="ruleForm.suoxujifen" 
					placeholder="所需积分" clearable :disabled=" false  ||ro.suoxujifen"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="总积分" prop="jifen">
				<el-input v-model="jifen" placeholder="总积分" disabled></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="兑换时间" prop="duihuanshijian">
				<el-date-picker
					:disabled=" false  ||ro.duihuanshijian"
					format="yyyy 年 MM 月 dd 日"
					value-format="yyyy-MM-dd"
					v-model="ruleForm.duihuanshijian" 
					type="date"
					placeholder="兑换时间">
				</el-date-picker> 
			</el-form-item>
			<el-form-item class="add-item" label="志愿者账号" prop="zhiyuanzhezhanghao">
				<el-input v-model="ruleForm.zhiyuanzhezhanghao" 
					placeholder="志愿者账号" clearable :disabled=" false  ||ro.zhiyuanzhezhanghao"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="志愿者姓名" prop="zhiyuanzhexingming">
				<el-input v-model="ruleForm.zhiyuanzhexingming" 
					placeholder="志愿者姓名" clearable :disabled=" false  ||ro.zhiyuanzhexingming"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="账户积分" prop="zhanghujifen">
				<el-input v-model.number="ruleForm.zhanghujifen" 
					placeholder="账户积分" clearable :disabled=" false  ||ro.zhanghujifen"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="备注" prop="beizhu">
				<el-input
					type="textarea"
					:rows="8"
					:disabled=" false  ||ro.beizhu"
					placeholder="备注"
					v-model="ruleForm.beizhu">
					</el-input>
			</el-form-item>

			<el-form-item class="add-btn-item">
				<el-button class="submitBtn"  type="primary" @click="onSubmit">
					<span class="icon iconfont icon-kaitongfuwu"></span>
					<span class="text">提交</span>
				</el-button>
				<el-button class="closeBtn" @click="back()">
					<span class="icon iconfont icon-shanchu1"></span>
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
				uObject: null,
				baseUrl: '',
				ro:{
					huizhangbianhao : false,
					huizhangmingcheng : false,
					huizhangtupian : false,
					huizhangshuliang : false,
					suoxujifen : false,
					jifen : false,
					duihuanshijian : false,
					beizhu : false,
					zhiyuanzhezhanghao : false,
					zhiyuanzhexingming : false,
					zhanghujifen : false,
				},
				type: '',
				userTableName: localStorage.getItem('UserTableName'),
				ruleForm: {
					huizhangbianhao: '',
					huizhangmingcheng: '',
					huizhangtupian: '',
					huizhangshuliang: '',
					suoxujifen: '',
					jifen: '',
					duihuanshijian: '',
					beizhu: '',
					zhiyuanzhezhanghao: '',
					zhiyuanzhexingming: '',
					zhanghujifen: '',
				},


				rules: {
					huizhangbianhao: [
					],
					huizhangmingcheng: [
					],
					huizhangtupian: [
					],
					huizhangshuliang: [
						{ validator: this.$validate.isIntNumer, trigger: 'blur' },
					],
					suoxujifen: [
						{ validator: this.$validate.isIntNumer, trigger: 'blur' },
					],
					jifen: [
						{ validator: this.$validate.isIntNumer, trigger: 'blur' },
					],
					duihuanshijian: [
					],
					beizhu: [
					],
					zhiyuanzhezhanghao: [
					],
					zhiyuanzhexingming: [
					],
					zhanghujifen: [
						{ validator: this.$validate.isIntNumer, trigger: 'blur' },
					],
				},
				centerType: false,
			};
		},
		computed: {


			jifen:{
				get: function () {
					return 1*this.ruleForm.huizhangshuliang*this.ruleForm.suoxujifen
				}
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
			this.ruleForm.duihuanshijian = this.getCurDate()
		},
		methods: {
			getMakeZero(s) {
				return s < 10 ? '0' + s : s;
			},
			// 下载
			download(file){
				window.open(`${file}`)
			},
			// 初始化
			init(type) {
				this.type = type;
				if(type=='cross'){
					var obj = JSON.parse(localStorage.getItem('crossObj'));
					for (var o in obj){
						if(o=='huizhangbianhao'){
							this.ruleForm.huizhangbianhao = obj[o];
							this.ro.huizhangbianhao = true;
							continue;
						}
						if(o=='huizhangmingcheng'){
							this.ruleForm.huizhangmingcheng = obj[o];
							this.ro.huizhangmingcheng = true;
							continue;
						}
						if(o=='huizhangtupian'){
							this.ruleForm.huizhangtupian = obj[o]?obj[o].split(",")[0]:'';
							this.ro.huizhangtupian = true;
							continue;
						}
						if(o=='huizhangshuliang'){
							this.ruleForm.huizhangshuliang = obj[o];
							this.ro.huizhangshuliang = true;
							continue;
						}
						if(o=='suoxujifen'){
							this.ruleForm.suoxujifen = obj[o];
							this.ro.suoxujifen = true;
							continue;
						}
						if(o=='jifen'){
							this.ruleForm.jifen = obj[o];
							this.ro.jifen = true;
							continue;
						}
						if(o=='duihuanshijian'){
							this.ruleForm.duihuanshijian = obj[o];
							this.ro.duihuanshijian = true;
							continue;
						}
						if(o=='beizhu'){
							this.ruleForm.beizhu = obj[o];
							this.ro.beizhu = true;
							continue;
						}
						if(o=='zhiyuanzhezhanghao'){
							this.ruleForm.zhiyuanzhezhanghao = obj[o];
							this.ro.zhiyuanzhezhanghao = true;
							continue;
						}
						if(o=='zhiyuanzhexingming'){
							this.ruleForm.zhiyuanzhexingming = obj[o];
							this.ro.zhiyuanzhexingming = true;
							continue;
						}
						if(o=='zhanghujifen'){
							this.ruleForm.zhanghujifen = obj[o];
							this.ro.zhanghujifen = true;
							continue;
						}
					}
					this.ruleForm.huizhangshuliang = 0;
					this.ro.huizhangshuliang = false;
				}else if(type=='edit'){
					this.info()
				}
				// 获取用户信息
				this.$http.get(this.userTableName + '/session', {emulateJSON: true}).then(res => {
					if (res.data.code == 0) {
						var json = res.data.data;
						this.uObject = res.data.data;
						if((json.zhiyuanzhezhanghao!=''&&json.zhiyuanzhezhanghao) || json.zhiyuanzhezhanghao==0){
							this.ruleForm.zhiyuanzhezhanghao = json.zhiyuanzhezhanghao;
							this.ro.zhiyuanzhezhanghao = true;
						}
						if((json.zhiyuanzhexingming!=''&&json.zhiyuanzhexingming) || json.zhiyuanzhexingming==0){
							this.ruleForm.zhiyuanzhexingming = json.zhiyuanzhexingming;
							this.ro.zhiyuanzhexingming = true;
						}
						if((json.jifen!=''&&json.jifen) || json.jifen==0){
							this.ruleForm.zhanghujifen = json.jifen;
							this.ro.zhanghujifen = true;
						}
					}
				});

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
				this.$http.get(`jifenduihuan/detail/${this.$route.query.id}`, {emulateJSON: true}).then(res => {
					if (res.data.code == 0) {
						this.ruleForm = res.data.data;
					}
				});
			},
			// 提交
			async onSubmit() {
				if((parseFloat(this.uObject.jifen) - parseFloat(this.ruleForm.jifen)) < 0){
					this.$message({
						message: "您的总积分不足",
						type: 'error',
						duration: 1500
					});
					return false
				}
				this.ruleForm.jifen = this.jifen
				if(!this.ruleForm.huizhangshuliang&&this.ruleForm.huizhangshuliang!=0){
					this.$message.error("兑换数量不能为空");
					return
				}
				var obj = JSON.parse(localStorage.getItem('crossObj'));
				var table = localStorage.getItem('crossTable');
				obj.huizhangshuliang = obj.huizhangshuliang - this.ruleForm.huizhangshuliang
				if(obj.huizhangshuliang<0){
					this.$message.error("兑换数量不足");
					return
				}
				if(this.ruleForm.jifen>this.ruleForm.zhanghujifen){
					this.$message.error("总积分不能超过账户积分");
					return
				}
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
						// 跨表计算
						var obj = JSON.parse(localStorage.getItem('crossObj'));
						var table = localStorage.getItem('crossTable');

						obj.huizhangshuliang = Number((parseFloat(obj.huizhangshuliang) - parseFloat(this.ruleForm.huizhangshuliang)).toFixed(2))

						await this.$http.post(table+`/update`,obj).then(res => {});
						await this.$http.post(`jifenduihuan/${this.ruleForm.id?'update':this.centerType?'save':'add'}`, this.ruleForm).then(async res => {
							if (res.data.code == 0) {
								if(this.uObject.jifen>=0){
									this.uObject.jifen = Number((parseFloat(this.uObject.jifen) - parseFloat(this.ruleForm.jifen)).toFixed(2))
									await this.$http.post(this.userTableName+'/update', this.uObject).then(res => {});
									localStorage.setItem('sessionForm',JSON.stringify(this.uObject))
								}
								this.$message({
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
			huizhangtupianUploadChange(fileUrls) {
				this.ruleForm.huizhangtupian = fileUrls.replace(new RegExp(this.$config.baseUrl,"g"),"");
			},
		}
	};
</script>

<style rel="stylesheet/scss" lang="scss" scoped>
	.add-update-preview {
		padding: 30px calc((100% - 1200px)/2);
		margin: 0px auto;
		background: #EDF0FA;
		width: 100%;
		position: relative;
		.add-update-form {
			border: 1px solid #44446D;
			border-radius: 0;
			padding: 40px 80px 30px 30px;
			background: #CCDAF1;
			width: 100%;
			position: relative;
			.add-item.el-form-item {
				padding: 10px;
				margin: 0 0 10px;
				background: none;
				display: inline-block;
				width: 100%;
				/deep/ .el-form-item__label {
					padding: 0 10px 0 0;
					margin: 0;
					color: #2C3657;
					font-weight: 500;
					width: 180px;
					font-size: 16px;
					line-height: 50px;
					text-align: right;
				}
				/deep/ .el-form-item__content {
					margin-left: 180px;
				}
				.el-input {
					width: 100%;
				}
				.el-input /deep/ .el-input__inner {
					border: 0px solid #BBB09B;
					border-radius: 10px;
					padding: 0 12px;
					box-shadow: 0 0 0px rgba(64, 158, 255, .5);
					outline: none;
					color: #000;
					background: #FFFFFF;
					width: 100%;
					font-size: 15px;
					line-height: 50px;
					height: 50px;
				}
				.el-input /deep/ .el-input__inner[readonly="readonly"] {
					border: 0px solid #BBB09B;
					cursor: not-allowed;
					border-radius: 10px;
					padding: 0 12px;
					box-shadow: 0 0 0px rgba(85, 85, 127, 0.5);
					outline: none;
					color: #000;
					background: #FFFFFF;
					width: 100%;
					font-size: 15px;
					height: 50px;
				}
				.el-input-number /deep/ .el-input__inner {
					text-align: left;
					border: 0px solid #BBB09B;
					border-radius: 10px;
					padding: 0 12px;
					box-shadow: 0 0 0px rgba(64, 158, 255, .5);
					outline: none;
					color: #000;
					background: #FFFFFF;
					width: 100%;
					font-size: 15px;
					line-height: 50px;
					height: 50px;
				}
				.el-input-number /deep/ .is-disabled .el-input__inner {
					text-align: left;
					border: 0px solid #BBB09B;
					cursor: not-allowed;
					border-radius: 10px;
					padding: 0 12px;
					box-shadow: 0 0 0px rgba(85, 85, 127, 0.5);
					outline: none;
					color: #000;
					background: #FFFFFF;
					width: 100%;
					font-size: 15px;
					height: 50px;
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
					border: 0px solid #BBB09B;
					border-radius: 10px;
					padding: 0 10px;
					box-shadow: 0 0 0px rgba(64, 158, 255, .5);
					outline: none;
					color: #000;
					width: 100%;
					font-size: 15px;
					height: 50px;
				}
				.el-select /deep/ .is-disabled .el-input__inner {
					border: 0px solid #BBB09B;
					cursor: not-allowed;
					border-radius: 10px;
					padding: 0 10px;
					box-shadow: 0 0 0px rgba(85, 85, 127, 0.5);
					outline: none;
					color: #000;
					background: #FFFFFF;
					width: 100%;
					font-size: 15px;
					height: 50px;
				}
				.el-date-editor {
					width: 100%;
				}
				.el-date-editor /deep/ .el-input__inner {
					border: 0px solid #BBB09B;
					border-radius: 10px;
					padding: 0 10px 0 30px;
					box-shadow: 0 0 0px rgba(64, 158, 255, .5);
					outline: none;
					color: #000;
					width: 100%;
					font-size: 15px;
					height: 50px;
				}
				.el-date-editor /deep/ .el-input__inner[readonly="readonly"] {
					border: 0px solid #BBB09B;
					cursor: not-allowed;
					border-radius: 10px;
					padding: 0 10px 0 30px;
					box-shadow: 0 0 0px rgba(85, 85, 127, 0.5);
					outline: none;
					color: #000;
					background: #FFFFFF;
					width: 100%;
					font-size: 15px;
					height: 50px;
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
					border: 0px solid #BBB09B;
					cursor: pointer;
					border-radius: 6px;
					color: #000;
					background: #FFFFFF;
					width: 150px;
					font-size: 32px;
					line-height: 60px;
					text-align: center;
					height: 60px;
				}
				/deep/ .el-upload-list .el-upload-list__item {
					border: 0px solid #BBB09B;
					cursor: pointer;
					border-radius: 6px;
					color: #000;
					background: #FFFFFF;
					width: 150px;
					font-size: 32px;
					line-height: 60px;
					text-align: center;
					height: 60px;
					font-size: 14px;
					line-height: 1.8;
				}
				/deep/ .el-upload .el-icon-plus {
					border: 0px solid #BBB09B;
					cursor: pointer;
					border-radius: 6px;
					color: #000;
					background: #FFFFFF;
					width: 150px;
					font-size: 32px;
					line-height: 60px;
					text-align: center;
					height: 60px;
				}
				/deep/ .el-upload__tip {
					color: #333;
					line-height: 1;
				}
				.el-textarea /deep/ .el-textarea__inner {
					border: 0px solid #BBB09B;
					border-radius: 10px;
					padding: 12px;
					box-shadow: 0 0 0px rgba(64, 158, 255, .5);
					outline: none;
					color: #000;
					width: 100%;
					font-size: 14px;
					height: 120px;
				}
				.el-textarea /deep/ .el-textarea__inner[readonly="readonly"] {
					border: 0px solid #BBB09B;
					cursor: not-allowed;
					border-radius: 10px;
					padding: 12px;
					box-shadow: 0 0 0px rgba(64, 158, 255, .5);
					outline: none;
					color: #000;
					background: #fff;
					width: 100%;
					font-size: 14px;
					height: 120px;
				}
				/deep/ .el-input__inner::placeholder {
					color: #999;
					font-size: 15px;
				}
				/deep/ textarea::placeholder {
					color: #999;
					font-size: 15px;
				}
				.editor {
					background-color: #fff;
					border-radius: 0;
					padding: 0;
					box-shadow: 0 0 0px rgba(75,223,201,.5);
					margin: 0;
					width: 100%;
					border-color: #ccc;
					border-width: 0;
					border-style: solid;
					height: auto;
				}
				.upload-img {
					border-radius: 10px;
					width: 100px;
					height: 100px;
				}
				.viewBtn {
					border: 0;
					cursor: pointer;
					padding: 0 10px;
					margin: 0;
					color: #44446D;
					display: inline-block;
					font-size: 14px;
					line-height: 30px;
					border-radius: 10px;
					outline: none;
					background: #FFFFFF;
					width: auto;
					height: 30px;
				}
				.viewBtn:hover {
					background: #BBB09B90;
				}
				.unviewBtn {
					border: 0;
					cursor: not-allowed;
					padding: 0 10px;
					margin: 0;
					color: #44446D;
					display: inline-block;
					font-size: 14px;
					line-height: 30px;
					border-radius: 10px;
					outline: none;
					background: #FFFFFF;
					width: auto;
					height: 30px;
				}
				.unviewBtn:hover {
					background: #AAA190;
				}
			}
			.add-btn-item {
				padding: 0;
				margin: 0;
				display: flex;
				justify-content: center;
				text-align: center;
				.submitBtn {
					border: 0;
					cursor: pointer;
					border-radius: 20px;
					padding: 0 35px;
					margin: 0 20px 0 0;
					outline: none;
					background: #44446D;
					display: inline-block;
					width: 150px;
					font-size: 14px;
					line-height: 50px;
					height: 50px;
					.icon {
						color: rgba(255, 255, 255, 1);
						display: none;
					}
					.text {
						color: rgba(255, 255, 255, 1);
					}
				}
				.submitBtn:hover {
					opacity: 0.5;
					.icon {
						color: #000;
					}
					.text {
						color: #fff;
					}
				}
				.closeBtn {
					border: 0;
					cursor: pointer;
					border-radius: 20px;
					padding: 0 35px;
					margin: 0 20px 0 0;
					outline: none;
					background: #BBB09B;
					display: inline-block;
					width: 150px;
					font-size: 14px;
					line-height: 50px;
					height: 50px;
					.icon {
						color: rgba(64, 158, 255, 1);
						display: none;
					}
					.text {
						color: #fff;
					}
				}
				.closeBtn:hover {
					opacity: 0.5;
					.icon {
						color: rgba(64, 158, 255, 0.5);
					}
					.text {
						color: #fff;
					}
				}
			}
		}
	}
	.el-date-editor.el-input {
		width: auto;
	}
</style>
