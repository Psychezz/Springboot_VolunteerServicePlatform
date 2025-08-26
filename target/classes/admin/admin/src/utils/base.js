const base = {
    get() {
        return {
            url : "http://localhost:8080/springboot76xoigpg/",
            name: "springboot76xoigpg",
            // 退出到首页链接
            indexUrl: 'http://localhost:8080/springboot76xoigpg/front/dist/index.html'
        };
    },
    getProjectName(){
        return {
            projectName: "基于SpringBoot的社区志愿者服务平台设计与实现"
        } 
    }
}
export default base
