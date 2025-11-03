const base = {
    get() {
        return {
            url : "http://localhost:8080/springbootuq5e4585/",
            name: "springbootuq5e4585",
            // 退出到首页链接
            indexUrl: 'http://localhost:8080/springbootuq5e4585/front/dist/index.html'
        };
    },
    getProjectName(){
        return {
            projectName: "垃圾分类回收管理系统"
        } 
    }
}
export default base
