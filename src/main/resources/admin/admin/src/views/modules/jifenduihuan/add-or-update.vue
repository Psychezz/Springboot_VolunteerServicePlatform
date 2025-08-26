<template>
	<div class="addEdit-block">
		<el-form
			class="add-update-preview"
			ref="ruleForm"
			:model="ruleForm"
			:rules="rules"
			label-width="180px"
		>
			<template >
				<el-form-item class="input" v-if="type!='info'"  label="徽章编号" prop="huizhangbianhao" >
					<el-input v-model="ruleForm.huizhangbianhao" placeholder="徽章编号" clearable  :readonly="ro.huizhangbianhao"></el-input>
				</el-form-item>
				<el-form-item v-else class="input" label="徽章编号" prop="huizhangbianhao" >
					<el-input v-model="ruleForm.huizhangbianhao" placeholder="徽章编号" readonly></el-input>
				</el-form-item>
				<el-form-item class="input" v-if="type!='info'"  label="徽章名称" prop="huizhangmingcheng" >
					<el-input v-model="ruleForm.huizhangmingcheng" placeholder="徽章名称" clearable  :readonly="ro.huizhangmingcheng"></el-input>
				</el-form-item>
				<el-form-item v-else class="input" label="徽章名称" prop="huizhangmingcheng" >
					<el-input v-model="ruleForm.huizhangmingcheng" placeholder="徽章名称" readonly></el-input>
				</el-form-item>
				<el-form-item class="upload" v-if="type!='info' && !ro.huizhangtupian" label="徽章图片" prop="huizhangtupian" >
					<file-upload
						tip="点击上传徽章图片"
						action="file/upload"
						:limit="3"
						:multiple="true"
						:fileUrls="ruleForm.huizhangtupian?ruleForm.huizhangtupian:''"
						@change="huizhangtupianUploadChange"
					></file-upload>
				</el-form-item>
				<el-form-item class="upload" v-else-if="ruleForm.huizhangtupian" label="徽章图片" prop="huizhangtupian" >
					<img v-if="ruleForm.huizhangtupian.substring(0,4)=='http'&&ruleForm.huizhangtupian.split(',w').length>1" class="upload-img" style="margin-right:20px;" v-bind:key="index" :src="ruleForm.huizhangtupian" width="100" height="100">
					<img v-else-if="ruleForm.huizhangtupian.substring(0,4)=='http'" class="upload-img" style="margin-right:20px;" v-bind:key="index" :src="ruleForm.huizhangtupian.split(',')[0]" width="100" height="100">
					<img v-else class="upload-img" style="margin-right:20px;" v-bind:key="index" v-for="(item,index) in ruleForm.huizhangtupian.split(',')" :src="$base.url+item" width="100" height="100">
				</el-form-item>
				<el-form-item class="input" v-if="type!='info'"  label="兑换数量" prop="huizhangshuliang" >
					<el-input v-model.number="ruleForm.huizhangshuliang" placeholder="兑换数量" clearable  :readonly="ro.huizhangshuliang"></el-input>
				</el-form-item>
				<el-form-item v-else class="input" label="兑换数量" prop="huizhangshuliang" >
					<el-input v-model="ruleForm.huizhangshuliang" placeholder="兑换数量" readonly></el-input>
				</el-form-item>
				<el-form-item class="input" v-if="type!='info'"  label="所需积分" prop="suoxujifen" >
					<el-input v-model.number="ruleForm.suoxujifen" placeholder="所需积分" clearable  :readonly="ro.suoxujifen"></el-input>
				</el-form-item>
				<el-form-item v-else class="input" label="所需积分" prop="suoxujifen" >
					<el-input v-model="ruleForm.suoxujifen" placeholder="所需积分" readonly></el-input>
				</el-form-item>
				<el-form-item class="input" v-if="type!='info'"  label="总积分" prop="jifen" >
					<el-input v-model="jifen" placeholder="总积分" readonly></el-input>
				</el-form-item>
				<el-form-item class="input" v-else-if="ruleForm.jifen" label="总积分" prop="jifen" >
					<el-input v-model="ruleForm.jifen" placeholder="总积分" readonly></el-input>
				</el-form-item>
				<el-form-item class="date" v-if="type!='info'" label="兑换时间" prop="duihuanshijian" >
					<el-date-picker
						format="yyyy 年 MM 月 dd 日"
						value-format="yyyy-MM-dd"
						v-model="ruleForm.duihuanshijian" 
						type="date"
						:readonly="ro.duihuanshijian"
						placeholder="兑换时间"
					></el-date-picker> 
				</el-form-item>
				<el-form-item class="input" v-else-if="ruleForm.duihuanshijian" label="兑换时间" prop="duihuanshijian" >
					<el-input v-model="ruleForm.duihuanshijian" placeholder="兑换时间" readonly></el-input>
				</el-form-item>
				<el-form-item class="input" v-if="type!='info'"  label="志愿者账号" prop="zhiyuanzhezhanghao" >
					<el-input v-model="ruleForm.zhiyuanzhezhanghao" placeholder="志愿者账号" clearable  :readonly="ro.zhiyuanzhezhanghao"></el-input>
				</el-form-item>
				<el-form-item v-else class="input" label="志愿者账号" prop="zhiyuanzhezhanghao" >
					<el-input v-model="ruleForm.zhiyuanzhezhanghao" placeholder="志愿者账号" readonly></el-input>
				</el-form-item>
				<el-form-item class="input" v-if="type!='info'"  label="志愿者姓名" prop="zhiyuanzhexingming" >
					<el-input v-model="ruleForm.zhiyuanzhexingming" placeholder="志愿者姓名" clearable  :readonly="ro.zhiyuanzhexingming"></el-input>
				</el-form-item>
				<el-form-item v-else class="input" label="志愿者姓名" prop="zhiyuanzhexingming" >
					<el-input v-model="ruleForm.zhiyuanzhexingming" placeholder="志愿者姓名" readonly></el-input>
				</el-form-item>
				<el-form-item class="input" v-if="type!='info'"  label="账户积分" prop="zhanghujifen" >
					<el-input v-model.number="ruleForm.zhanghujifen" placeholder="账户积分" clearable  :readonly="ro.zhanghujifen"></el-input>
				</el-form-item>
				<el-form-item v-else class="input" label="账户积分" prop="zhanghujifen" >
					<el-input v-model="ruleForm.zhanghujifen" placeholder="账户积分" readonly></el-input>
				</el-form-item>
			</template>
			<el-form-item class="textarea" v-if="type!='info'" label="备注" prop="beizhu" >
				<el-input
					style="min-width: 200px; max-width: 600px;"
					type="textarea"
					:rows="8"
					placeholder="备注"
					v-model="ruleForm.beizhu" >
				</el-input>
			</el-form-item>
			<el-form-item v-else-if="ruleForm.beizhu" label="备注" prop="beizhu" >
				<span class="text">{{ruleForm.beizhu}}</span>
			</el-form-item>
			<el-form-item class="btn">
				<el-button class="btn3"  v-if="type!='info'" type="success" @click="onSubmit">
					<span class="icon iconfont icon-xihuan"></span>
					提交
				</el-button>
				<el-button class="btn4" v-if="type!='info'" type="success" @click="back()">
					<span class="icon iconfont icon-xihuan"></span>
					取消
				</el-button>
				<el-button class="btn5" v-if="type=='info'" type="success" @click="back()">
					<span class="icon iconfont icon-xihuan"></span>
					返回
				</el-button>
			</el-form-item>
		</el-form>
    

	</div>
</template>
<script>
	import { 
		isIntNumer,
	} from "@/utils/validate";
	export default {
		data() {
			var validateIntNumber = (rule, value, callback) => {
				if(!value){
					callback();
				} else if (!isIntNumer(value)) {
					callback(new Error("请输入整数"));
				} else {
					callback();
				}
			};
			return {
				id: '',
				uObject: null,
				type: '',
			
			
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
						{ validator: validateIntNumber, trigger: 'blur' },
					],
					suoxujifen: [
						{ validator: validateIntNumber, trigger: 'blur' },
					],
					jifen: [
						{ validator: validateIntNumber, trigger: 'blur' },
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
						{ validator: validateIntNumber, trigger: 'blur' },
					],
				},
			};
		},
		props: ["parent"],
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
			this.ruleForm.duihuanshijian = this.getCurDate()
		},
		methods: {
			// 下载
			download(file){
				window.open(`${file}`)
			},
			// 初始化
			init(id,type) {
				if (id) {
					this.id = id;
					this.type = type;
				}
				if(this.type=='info'||this.type=='else'||this.type=='msg'){
					this.info(id);
				}else if(this.type=='logistics'){
					for(let x in this.ro) {
						this.ro[x] = true
					}
					this.logistics=false;
					this.info(id);
				}else if(this.type=='cross'){
					var obj = this.$storage.getObj('crossObj');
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
							this.ruleForm.huizhangtupian = obj[o];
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
					this.ruleForm.huizhangshuliang = 0
					this.ro.huizhangshuliang = false;
				}
				// 获取用户信息
				this.$http({
					url: `${this.$storage.get('sessionTable')}/session`,
					method: "get"
				}).then(({ data }) => {
					if (data && data.code === 0) {
						var json = data.data;
						this.uObject = data.data;
						if(((json.zhiyuanzhezhanghao!=''&&json.zhiyuanzhezhanghao) || json.zhiyuanzhezhanghao==0) && this.$storage.get("role")!="管理员"){
							this.ruleForm.zhiyuanzhezhanghao = json.zhiyuanzhezhanghao
							this.ro.zhiyuanzhezhanghao = true;
						}
						if(((json.zhiyuanzhexingming!=''&&json.zhiyuanzhexingming) || json.zhiyuanzhexingming==0) && this.$storage.get("role")!="管理员"){
							this.ruleForm.zhiyuanzhexingming = json.zhiyuanzhexingming
							this.ro.zhiyuanzhexingming = true;
						}
						if(((json.jifen!=''&&json.jifen) || json.jifen==0) && this.$storage.get("role")!="管理员"){
							this.ruleForm.zhanghujifen = json.jifen
							this.ro.zhanghujifen = true;
						}
					} else {
						this.$message.error(data.msg);
					}
				});
			
			},
			// 多级联动参数

			info(id) {
				this.$http({
					url: `jifenduihuan/info/${id}`,
					method: "get"
				}).then(({ data }) => {
					if (data && data.code === 0) {
						this.ruleForm = data.data;
						//解决前台上传图片后台不显示的问题
						let reg=new RegExp('../../../upload','g')//g代表全部
					} else {
						this.$message.error(data.msg);
					}
				});
			},

			// 提交
			async onSubmit() {
					this.ruleForm.jifen = this.jifen
					if(this.ruleForm.huizhangtupian!=null) {
						this.ruleForm.huizhangtupian = this.ruleForm.huizhangtupian.replace(new RegExp(this.$base.url,"g"),"");
					}
					if(parseInt(this.ruleForm.jifen)>parseInt(this.ruleForm.zhanghujifen)){
						this.$message.error("总积分不能超过账户积分");
						return
					}
					var objcross = this.$storage.getObj('crossObj');
					var table = this.$storage.getObj('crossTable');
					if(objcross!=null) {
						if(!this.ruleForm.huizhangshuliang){
							this.$message.error("兑换数量不能为空");
							return
						}
						objcross.huizhangshuliang = objcross.huizhangshuliang - this.ruleForm.huizhangshuliang
						if(objcross.huizhangshuliang<0){
							this.$message.error("兑换数量不足");
							return
						}
											}
					if(!this.ruleForm.id) {
						delete this.ruleForm.userid
					}
					await this.$refs["ruleForm"].validate(async valid => {
						if (valid) {
							if(this.type=='cross'){
								var statusColumnName = this.$storage.get('statusColumnName');
								var statusColumnValue = this.$storage.get('statusColumnValue');
								if(statusColumnName!='') {
									var obj = this.$storage.getObj('crossObj');
									if(statusColumnName && !statusColumnName.startsWith("[")) {
										for (var o in obj){
											if(o==statusColumnName){
												obj[o] = statusColumnValue;
											}
										}
										var table = this.$storage.get('crossTable');
										await this.$http({
											url: `${table}/update`,
											method: "post",
											data: obj
										}).then(({ data }) => {});
										await this.$http({
											url: `${table}/update`,
											method: "post",
											data: objcross
										}).then(({ data }) => {});
									}
								}
							}
							
							await this.$http({
								url: `jifenduihuan/${!this.ruleForm.id ? "save" : "update"}`,
								method: "post",
								data: this.ruleForm
							}).then(async ({ data }) => {
								if (data && data.code === 0) {
									if(this.uObject.jifen>=0){
										this.uObject.jifen = parseFloat(this.uObject.jifen) - parseFloat(this.ruleForm.jifen)
										await this.$http({url: `${this.$storage.get('sessionTable')}/update`,method: "post",data: this.uObject}).then(res => {});
									}
									this.$message({
										message: "操作成功",
										type: "success",
										duration: 1500,
										onClose: () => {
											this.parent.showFlag = true;
											this.parent.addOrUpdateFlag = false;
											this.parent.jifenduihuanCrossAddOrUpdateFlag = false;
											this.parent.search();
											this.parent.contentStyleChange();
										}
									});
									var table = this.$storage.get('crossTable');
									await this.$http({
										url: `${table}/update`,
										method: "post",
										data: objcross
									}).then(({ data }) => {});
								} else {
									this.$message.error(data.msg);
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
				this.parent.showFlag = true;
				this.parent.addOrUpdateFlag = false;
				this.parent.jifenduihuanCrossAddOrUpdateFlag = false;
				this.parent.contentStyleChange();
			},
			huizhangtupianUploadChange(fileUrls) {
				this.ruleForm.huizhangtupian = fileUrls;
			},
		}
	};
</script>
<style lang="scss" scoped>
	.addEdit-block {
		padding: 30px;
	}
	.add-update-preview {
		padding: 0px 35% 0px 10%;
		border-color: #eee;
		border-width: 0px 0 0;
		border-style: solid;
	}
	.amap-wrapper {
		width: 100%;
		height: 500px;
	}
	
	.search-box {
		position: absolute;
	}
	
	.el-date-editor.el-input {
		width: auto;
	}
	.add-update-preview /deep/ .el-form-item {
		border: 0px solid #eee;
		padding: 0;
		margin: 0 0 26px 0;
		display: inline-block;
		width: 100%;
	}
	.add-update-preview .el-form-item /deep/ .el-form-item__label {
		padding: 0 10px 0 0;
		color: #9E9E9E;
		font-weight: 600;
		width: 180px;
		font-size: 16px;
		line-height: 40px;
		text-align: right;
	}
	
	.add-update-preview .el-form-item /deep/ .el-form-item__content {
		margin-left: 180px;
	}
	.add-update-preview .el-form-item span.text {
		padding: 0 10px;
		color: #333;
		background: none;
		font-weight: 500;
		display: inline-block;
		font-size: 16px;
		line-height: 40px;
		min-width: 50%;
	}
	
	.add-update-preview .el-input {
		width: 100%;
	}
	.add-update-preview .el-input /deep/ .el-input__inner {
		border: 1px solid #E8E8E8;
		border-radius: 0px;
		padding: 0 12px;
		color: #000;
		width: 100%;
		font-size: 16px;
		min-width: 50%;
		height: 40px;
	}
	.add-update-preview .el-input /deep/ .el-input__inner[readonly="readonly"] {
		border: 1px solid #E8E8E8;
		cursor: not-allowed;
		border-radius: 0px;
		padding: 0 12px;
		color: #666;
		background: #eee;
		width: 100%;
		font-size: 16px;
		height: 40px;
	}
	.add-update-preview .el-input-number {
		text-align: left;
		width: 100%;
	}
	.add-update-preview .el-input-number /deep/ .el-input__inner {
		text-align: left;
		border: 1px solid #E8E8E8;
		border-radius: 0px;
		padding: 0 12px;
		color: #000;
		width: 100%;
		font-size: 16px;
		min-width: 50%;
		height: 40px;
	}
	.add-update-preview .el-input-number /deep/ .is-disabled .el-input__inner {
		text-align: left;
		border: 1px solid #E8E8E8;
		cursor: not-allowed;
		border-radius: 0px;
		padding: 0 12px;
		color: #666;
		background: #eee;
		width: 100%;
		font-size: 16px;
		height: 40px;
	}
	.add-update-preview .el-input-number /deep/ .el-input-number__decrease {
		display: none;
	}
	.add-update-preview .el-input-number /deep/ .el-input-number__increase {
		display: none;
	}
	.add-update-preview .el-select {
		width: 100%;
	}
	.add-update-preview .el-select /deep/ .el-input__inner {
		border: 1px solid #E8E8E8;
		border-radius: 0px;
		padding: 0 10px;
		color: #000;
		width: 100%;
		font-size: 16px;
		height: 40px;
	}
	.add-update-preview .el-select /deep/ .is-disabled .el-input__inner {
		border: 1px solid #E8E8E8;
		cursor: not-allowed;
		border-radius: 0px;
		padding: 0 12px;
		color: #666;
		background: #eee;
		width: 100%;
		font-size: 16px;
		height: 40px;
	}
	.add-update-preview .el-date-editor {
		width: 100%;
	}
	.add-update-preview .el-date-editor /deep/ .el-input__inner {
		border: 1px solid #E8E8E8;
		border-radius: 0px;
		padding: 0 10px 0 30px;
		color: #000;
		background: #fff;
		width: 100%;
		font-size: 16px;
		height: 40px;
	}
	.add-update-preview .el-date-editor /deep/ .el-input__inner[readonly="readonly"] {
		border: 1px solid #E8E8E8;
		cursor: not-allowed;
		border-radius: 0px;
		padding: 0 12px;
		color: #666;
		background: #eee;
		width: 100%;
		font-size: 16px;
		height: 40px;
	}
	.add-update-preview .viewBtn {
		border: 0px solid #ccc;
		cursor: pointer;
		border-radius: 0px;
		padding: 0 15px;
		margin: 0 20px 0 0;
		color: #fff;
		background: #9A9EF1;
		width: auto;
		font-size: 15px;
		line-height: 34px;
		height: 34px;
		.iconfont {
			margin: 0 2px;
			color: #fff;
			font-size: 16px;
			height: 34px;
		}
	}
	.add-update-preview .viewBtn:hover {
		opacity: 0.5;
	}
	.add-update-preview .downBtn {
		border: 1px solid #E8E8E8;
		cursor: pointer;
		border-radius: 0px;
		padding: 0 15px;
		margin: 0 20px 0 0;
		color: #fff;
		background: #817AC2;
		width: auto;
		font-size: 15px;
		line-height: 34px;
		height: 34px;
		.iconfont {
			margin: 0 2px;
			color: #fff;
			font-size: 16px;
			height: 34px;
		}
	}
	.add-update-preview .downBtn:hover {
		opacity: 0.5;
	}
	.add-update-preview .unBtn {
		border: 0;
		cursor: not-allowed;
		border-radius: 4px;
		padding: 0 20px;
		margin: 0 20px 0 0;
		outline: none;
		color: #999;
		background: #ccc;
		width: auto;
		font-size: 16px;
		line-height: 40px;
		height: 40px;
		.iconfont {
			margin: 0 2px;
			color: #fff;
			display: none;
			font-size: 14px;
			height: 34px;
		}
	}
	.add-update-preview .unBtn:hover {
		opacity: 1;
	}
	.add-update-preview /deep/ .el-upload--picture-card {
		background: transparent;
		border: 0;
		border-radius: 0;
		width: auto;
		height: auto;
		line-height: initial;
		vertical-align: middle;
	}
	
	.add-update-preview /deep/ .upload .upload-img {
		border: 0px solid #ccc;
		cursor: pointer;
		border-radius: 0px;
		color: #666;
		background: #fff;
		width: 120px;
		font-size: 28px;
		line-height: 120px;
		text-align: center;
		height: 120px;
	}
	
	.add-update-preview /deep/ .el-upload-list .el-upload-list__item {
		border: 0px solid #ccc;
		cursor: pointer;
		border-radius: 0px;
		color: #666;
		background: #fff;
		width: 120px;
		font-size: 28px;
		line-height: 120px;
		text-align: center;
		height: 120px;
	}
	
	.add-update-preview /deep/ .el-upload .el-icon-plus {
		border: 0px solid #ccc;
		cursor: pointer;
		border-radius: 0px;
		color: #666;
		background: #fff;
		width: 120px;
		font-size: 28px;
		line-height: 120px;
		text-align: center;
		height: 120px;
	}
	.add-update-preview /deep/ .el-upload__tip {
		color: #999;
		font-size: 15px;
	}
	
	.add-update-preview .el-textarea /deep/ .el-textarea__inner {
		border: 1px solid #E8E8E8;
		border-radius: 0px;
		padding: 12px;
		color: #666;
		background: #fff;
		width: auto;
		font-size: 14px;
		min-width: 600px;
		height: 120px;
	}
	.add-update-preview .el-textarea /deep/ .el-textarea__inner[readonly="readonly"] {
				border: 1px solid #E8E8E8;
				cursor: not-allowed;
				border-radius: 0px;
				padding: 12px;
				color: #666;
				background: #eee;
				width: auto;
				font-size: 14px;
				min-width: 600px;
				height: 120px;
			}
	.add-update-preview .el-form-item.btn {
		padding: 0;
		margin: 20px 0 0;
		width: 100%;
		.btn1 {
			border: 0px solid #ccc;
			cursor: pointer;
			border-radius: 4px;
			padding: 0 10px;
			margin: 0 10px 0 0;
			color: #fff;
			background: #157ed2;
			width: auto;
			font-size: 16px;
			min-width: 110px;
			height: 40px;
			.iconfont {
				margin: 0 2px;
				color: #fff;
				display: none;
				font-size: 14px;
				height: 40px;
			}
		}
		.btn1:hover {
			opacity: 0.8;
		}
		.btn2 {
			border: 0px solid #ccc;
			cursor: pointer;
			border-radius: 4px;
			padding: 0 10px;
			margin: 0 10px 0 0;
			color: #fff;
			background: #59b5ff;
			width: auto;
			font-size: 16px;
			min-width: 110px;
			height: 40px;
			.iconfont {
				margin: 0 2px;
				color: #fff;
				display: none;
				font-size: 14px;
				height: 34px;
			}
		}
		.btn2:hover {
			opacity: 0.8;
		}
		.btn3 {
			border: 0px solid #ccc;
			cursor: pointer;
			border-radius: 4px;
			padding: 0 10px;
			margin: 0 10px 0 0;
			color: #fff;
			background: #50adfd;
			width: auto;
			font-size: 16px;
			min-width: 110px;
			height: 40px;
			.iconfont {
				margin: 0 2px;
				color: #fff;
				display: none;
				font-size: 14px;
				height: 40px;
			}
		}
		.btn3:hover {
			opacity: 0.8;
		}
		.btn4 {
			border: 0px solid #ccc;
			cursor: pointer;
			border-radius: 4px;
			padding: 0 10px;
			margin: 0 10px 0 0;
			color: #fff;
			background: #3bc1ff;
			width: auto;
			font-size: 16px;
			min-width: 110px;
			height: 40px;
			.iconfont {
				margin: 0 2px;
				color: #fff;
				display: none;
				font-size: 14px;
				height: 40px;
			}
		}
		.btn4:hover {
			opacity: 0.8;
		}
		.btn5 {
			border: 0px solid #ccc;
			cursor: pointer;
			border-radius: 4px;
			padding: 0 10px;
			margin: 0 10px 0 0;
			color: #fff;
			background: #70ecff;
			width: auto;
			font-size: 16px;
			min-width: 110px;
			height: 40px;
			.iconfont {
				margin: 0 2px;
				color: #fff;
				display: none;
				font-size: 14px;
				height: 40px;
			}
		}
		.btn5:hover {
			opacity: 0.8;
		}
	}
</style>
