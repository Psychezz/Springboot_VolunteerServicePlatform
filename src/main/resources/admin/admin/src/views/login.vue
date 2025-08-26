<template>
	<div>
		<div class="login-container">
			<el-form class="login_form animate__animated animate__slideInUp">
				<div class="login_form2">
					<div class="title-container">基于SpringBoot的社区志愿者服务平台设计与实现</div>
					<div v-if="loginType==1" class="list-item">
						<div class="lable">
							账号：
						</div>
						<input placeholder="请输入账号：" name="username" type="text" v-model="rulesForm.username">
					</div>
					<div v-if="loginType==1" class="list-item">
						<div class="lable">
							密码：
						</div>
						<div class="password-box">
							<input placeholder="请输入密码：" name="password" :type="showPassword?'text':'password'" v-model="rulesForm.password">
							<span class="icon iconfont" :class="showPassword?'icon-liulan13':'icon-liulan17'" @click="showPassword=!showPassword"></span>
						</div>
					</div>

					<div class="list-item select" v-if="roles.length>1">
						<div class="lable">
							角色：
						</div>
						<el-select v-model="rulesForm.role" placeholder="请选择角色：">
							<el-option v-if="loginType==1||(loginType==2&&item.roleName!='管理员')" v-for="item in roles" :key="item.roleName" :label="item.roleName" :value="item.roleName" />
						</el-select>
					</div>

		
					<div class="login-btn">
						<div class="login-btn1">
							<el-button v-if="loginType==1" type="primary" @click="login()" class="loginInBt">登录</el-button>
						</div>
						<div class="login-btn2">
						</div>
						<div class="login-btn3">
						</div>
					</div>
				</div>
				<div class="idea-box1"></div>
				<div class="idea-box2">WELCOME</div>
			</el-form>
		</div>
	</div>
</template>
<script>
	import 'animate.css'
	import menu from "@/utils/menu";
	export default {
		data() {
			return {
				verifyCheck2: false,
				flag: false,
				baseUrl:this.$base.url,
				loginType: 1,
				rulesForm: {
					username: "",
					password: "",
					role: "",
				},
				menus: [],
				roles: [],
				tableName: "",
				showPassword: false,
			};
		},
		mounted() {
			let menus = menu.list();
			this.menus = menus;

			for (let i = 0; i < this.menus.length; i++) {
				if (this.menus[i].hasBackLogin=='是') {
					this.roles.push(this.menus[i])
				}
			}

		},
		created() {

		},
		destroyed() {
		},
		components: {
		},
		methods: {

			//注册
			register(tableName){
				this.$storage.set("loginTable", tableName);
				this.$router.push({path:'/register',query:{pageFlag:'register'}})
			},
			// 登陆
			login() {

				if (!this.rulesForm.username) {
					this.$message.error("请输入用户名");
					return;
				}
				if (!this.rulesForm.password) {
					this.$message.error("请输入密码");
					return;
				}
				if(this.roles.length>1) {
					if (!this.rulesForm.role) {
						this.$message.error("请选择角色");
						return;
					}

					let menus = this.menus;
					for (let i = 0; i < menus.length; i++) {
						if (menus[i].roleName == this.rulesForm.role) {
							this.tableName = menus[i].tableName;
						}
					}
				} else {
					this.tableName = this.roles[0].tableName;
					this.rulesForm.role = this.roles[0].roleName;
				}
		
				this.loginPost()
			},
			loginPost() {
				this.$http({
					url: `${this.tableName}/login?username=${this.rulesForm.username}&password=${this.rulesForm.password}`,
					method: "post"
				}).then(({ data }) => {
					if (data && data.code === 0) {
						this.$storage.set("Token", data.token);
						this.$storage.set("role", this.rulesForm.role);
						this.$storage.set("sessionTable", this.tableName);
						this.$storage.set("adminName", this.rulesForm.username);
						this.$nextTick(()=>{
							this.$http({
								url: this.tableName + '/session',
								method: "get"
							}).then(({
								data
							}) => {
								if (data && data.code === 0) {
									if(this.tableName == 'zhiyuanzhe') {
										this.$storage.set('headportrait',data.data.touxiang)
									}
									if(this.tableName == 'users') {
										this.$storage.set('headportrait',data.data.image)
									}
									this.$storage.set('userForm',JSON.stringify(data.data))
									this.$storage.set('userid',data.data.id);
								} else {
									let message = this.$message
									message.error(data.msg);
								}
								this.$router.replace({ path: "/" });
							});
						})
					} else {
						this.$message.error(data.msg);
					}
				});
			},
		}
	}
</script>

<style lang="scss" scoped>
.login-container {
	min-height: 100vh;
	position: relative;
	background-repeat: no-repeat;
	background-position: center center;
	background-size: cover;
	background-repeat: no-repeat;
	background-size: cover;
	display: flex;
	width: 100%;
	min-height: 100vh;
	justify-content: center;
	align-items: center;
	background-image: url(http://codegen.caihongy.cn/20240925/9ab0145057954666835f79ae1f889724.png);
	background-position: center center;

	.login_form {
		padding: 60px 40px 60px 27%;
		margin: 0;
		z-index: 1000;
		display: flex;
		min-height: 68vh;
		flex-wrap: wrap;
		border-radius: 0;
		box-shadow: inset 0px 0px 0px 0px #000;
		flex-direction: column;
		background: url(http://codegen.caihongy.cn/20240925/74e9b43288544538bfb1625b5d926ea2.png) left center/40% 100% no-repeat #fff;
		width: 60%;
		align-items: flex-start;
		position: relative;
		height: auto;
		.login_form2 {
			width: 100%;
		}
		.title-container {
			padding: 0 0;
			margin: 0 0 20px 0;
			color: #AA7EC0;
			background: none;
			font-weight: 600;
			width: 100%;
			font-size: 30px;
			line-height: 50px;
			text-align: left;
		}
		.list-item {
			border: 1px solid #D8D8D8;
			padding: 0;
			margin: 0 0 40px;
			display: flex;
			width: calc(100% - 0px);
			border-width: 0 0 1px;
			align-items: center;
			position: relative;
			.lable {
				color: #000;
				width: 120px;
				font-size: 16px;
				line-height: 44px;
				text-align: left;
			}
			input {
				border: 0px solid #efeff7;
				border-radius: 4px;
				padding: 0 10px;
				color: #000;
				width: 100%;
				font-size: 16px;
				height: 44px;
			}
			input:focus {
				border: 0px solid #efeff7;
				padding: 0 10px;
				color: #000;
				width: 100%;
				font-size: 16px;
				height: 44px;
			}
			.password-box {
				display: flex;
				width: 100%;
				position: relative;
				align-items: center;
				input {
					border: 0px solid #efeff7;
					padding: 0 10px;
					color: #000;
					width: 100%;
					font-size: 16px;
					height: 44px;
				}
				input:focus {
					border: 0px solid #efeff7;
					padding: 0 10px;
					color: #000;
					width: 100%;
					font-size: 16px;
					height: 44px;
				}
				.iconfont {
					cursor: pointer;
					z-index: 1;
					color: #000;
					top: 0;
					font-size: 16px;
					line-height: 44px;
					position: absolute;
					right: 5px;
				}
			}
			input::placeholder {
				color: #999;
				font-size: 16px;
			}
			/deep/ .el-select {
				width: 100%;
			}
			/deep/ .el-select .el-input__inner {
				border: 0px solid rgba(64, 158, 255, 1);
				padding: 0 10px;
				color: #000;
				width: 100%;
				font-size: 16px;
				height: 44px;
			}
			/deep/ .el-select .is-focus .el-input__inner {
				border: 0px solid rgba(85, 170, 0, 1.0);
				padding: 0 10px;
				color: #000;
				width: 288px;
				font-size: 16px;
				height: 44px;
			}
			/deep/ .el-select .el-input__inner::placeholder{
				color: #999;
				font-size: 16px;
			}
		}
		.login-btn {
			margin: 20px auto;
			display: flex;
			width: 100%;
			justify-content: center;
			align-items: center;
			flex-wrap: wrap;
			.login-btn1 {
				width: 100%;
			}
			.login-btn2 {
				top: 78%;
				left: 0;
				display: flex;
				width: 40%;
				justify-content: space-around;
				align-items: center;
				position: absolute;
				flex-wrap: wrap;
			}
			.login-btn3 {
				left: 0;
				bottom: 25%;
				width: 40%;
				position: absolute;
			}
			.loginInBt {
				border: 0px solid rgba(0, 0, 0, 1);
				cursor: pointer;
				border-radius: 4px;
				padding: 0 10px;
				margin: 0 0 10px;
				color: #fff;
				background: linear-gradient( 135deg, #8B86C4 0%, #AA7EC0 100%);
				font-weight: 600;
				width: 100%;
				font-size: 36px;
				min-width: 68px;
				height: 80px;
			}
			.loginInBt:hover {
				opacity: 0.8;
			}
			.register {
				border: 2px solid #fff;
				cursor: pointer;
				border-radius: 10px;
				padding: 0 20px;
				margin: 0 0 10px;
				color: #fff;
				background: none;
				width: auto;
				font-size: 20px;
				height: 40px;
			}
			.register:hover {
				opacity: 0.5;
			}
			.forget {
				border: 0;
				cursor: pointer;
				border-radius: 0;
				padding: 0;
				margin: 0 10px 10px 0;
				color: #fff;
				background: none;
				width: 100%;
				font-size: 20px;
				text-align: center;
				height: 34px;
			}
			.forget:hover {
				opacity: 0.5;
			}
		}
	}
	.idea-box1 {
		top: 10%;
		left: 0;
		background: url(http://codegen.caihongy.cn/20240926/bfd550e9ed41440bba0dcaf2b4bedb36.png) center center /160px 160px no-repeat;
		font-weight: 600;
		width: 40%;
		font-size: 20px;
		position: absolute;
		height: 160px;
		order: -2;
	}
	.idea-box2 {
		margin: 5px 0 40px;
		color: #fff;
		top: 45%;
		left: 0;
		background: none;
		font-weight: bold;
		width: 40%;
		font-size: 36px;
		position: absolute;
		text-align: center;
		height: 30px;
		order: -1;
	}
}

</style>
