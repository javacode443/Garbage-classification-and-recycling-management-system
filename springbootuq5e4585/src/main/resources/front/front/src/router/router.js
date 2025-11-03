import VueRouter from 'vue-router'

//引入组件
import Index from '../pages'
import Home from '../pages/home/home'
import Login from '../pages/login/login'
import Register from '../pages/register/register'
import Center from '../pages/center/center'
import Messages from '../pages/messages/list'
import Storeup from '../pages/storeup/list'
import News from '../pages/news/news-list'
import NewsDetail from '../pages/news/news-detail'
import payList from '../pages/pay'

import yonghuList from '../pages/yonghu/list'
import yonghuDetail from '../pages/yonghu/detail'
import yonghuAdd from '../pages/yonghu/add'
import pianquguanliyuanList from '../pages/pianquguanliyuan/list'
import pianquguanliyuanDetail from '../pages/pianquguanliyuan/detail'
import pianquguanliyuanAdd from '../pages/pianquguanliyuan/add'
import lajixinxiList from '../pages/lajixinxi/list'
import lajixinxiDetail from '../pages/lajixinxi/detail'
import lajixinxiAdd from '../pages/lajixinxi/add'
import lajifenleiList from '../pages/lajifenlei/list'
import lajifenleiDetail from '../pages/lajifenlei/detail'
import lajifenleiAdd from '../pages/lajifenlei/add'
import lajizhandianList from '../pages/lajizhandian/list'
import lajizhandianDetail from '../pages/lajizhandian/detail'
import lajizhandianAdd from '../pages/lajizhandian/add'
import huishouyuyueList from '../pages/huishouyuyue/list'
import huishouyuyueDetail from '../pages/huishouyuyue/detail'
import huishouyuyueAdd from '../pages/huishouyuyue/add'
import huishoudingdanList from '../pages/huishoudingdan/list'
import huishoudingdanDetail from '../pages/huishoudingdan/detail'
import huishoudingdanAdd from '../pages/huishoudingdan/add'
import jifenzengjiaList from '../pages/jifenzengjia/list'
import jifenzengjiaDetail from '../pages/jifenzengjia/detail'
import jifenzengjiaAdd from '../pages/jifenzengjia/add'
import jifenkoujianList from '../pages/jifenkoujian/list'
import jifenkoujianDetail from '../pages/jifenkoujian/detail'
import jifenkoujianAdd from '../pages/jifenkoujian/add'
import lajishibieList from '../pages/lajishibie/list'
import lajishibieDetail from '../pages/lajishibie/detail'
import lajishibieAdd from '../pages/lajishibie/add'
import yuyuedizhiList from '../pages/yuyuedizhi/list'
import yuyuedizhiDetail from '../pages/yuyuedizhi/detail'
import yuyuedizhiAdd from '../pages/yuyuedizhi/add'
import newstypeList from '../pages/newstype/list'
import newstypeDetail from '../pages/newstype/detail'
import newstypeAdd from '../pages/newstype/add'

const originalPush = VueRouter.prototype.push
VueRouter.prototype.push = function push(location) {
	return originalPush.call(this, location).catch(err => err)
}

//配置路由
export default new VueRouter({
	routes:[
		{
      path: '/',
      redirect: '/index/home'
    },
		{
			path: '/index',
			component: Index,
			children:[
				{
					path: 'home',
					component: Home
				},
				{
					path: 'center',
					component: Center,
				},
				{
					path: 'pay',
					component: payList,
				},
				{
					path: 'messages',
					component: Messages
				},
				{
					path: 'storeup',
					component: Storeup
				},
				{
					path: 'news',
					component: News
				},
				{
					path: 'newsDetail',
					component: NewsDetail
				},
				{
					path: 'yonghu',
					component: yonghuList
				},
				{
					path: 'yonghuDetail',
					component: yonghuDetail
				},
				{
					path: 'yonghuAdd',
					component: yonghuAdd
				},
				{
					path: 'pianquguanliyuan',
					component: pianquguanliyuanList
				},
				{
					path: 'pianquguanliyuanDetail',
					component: pianquguanliyuanDetail
				},
				{
					path: 'pianquguanliyuanAdd',
					component: pianquguanliyuanAdd
				},
				{
					path: 'lajixinxi',
					component: lajixinxiList
				},
				{
					path: 'lajixinxiDetail',
					component: lajixinxiDetail
				},
				{
					path: 'lajixinxiAdd',
					component: lajixinxiAdd
				},
				{
					path: 'lajifenlei',
					component: lajifenleiList
				},
				{
					path: 'lajifenleiDetail',
					component: lajifenleiDetail
				},
				{
					path: 'lajifenleiAdd',
					component: lajifenleiAdd
				},
				{
					path: 'lajizhandian',
					component: lajizhandianList
				},
				{
					path: 'lajizhandianDetail',
					component: lajizhandianDetail
				},
				{
					path: 'lajizhandianAdd',
					component: lajizhandianAdd
				},
				{
					path: 'huishouyuyue',
					component: huishouyuyueList
				},
				{
					path: 'huishouyuyueDetail',
					component: huishouyuyueDetail
				},
				{
					path: 'huishouyuyueAdd',
					component: huishouyuyueAdd
				},
				{
					path: 'huishoudingdan',
					component: huishoudingdanList
				},
				{
					path: 'huishoudingdanDetail',
					component: huishoudingdanDetail
				},
				{
					path: 'huishoudingdanAdd',
					component: huishoudingdanAdd
				},
				{
					path: 'jifenzengjia',
					component: jifenzengjiaList
				},
				{
					path: 'jifenzengjiaDetail',
					component: jifenzengjiaDetail
				},
				{
					path: 'jifenzengjiaAdd',
					component: jifenzengjiaAdd
				},
				{
					path: 'jifenkoujian',
					component: jifenkoujianList
				},
				{
					path: 'jifenkoujianDetail',
					component: jifenkoujianDetail
				},
				{
					path: 'jifenkoujianAdd',
					component: jifenkoujianAdd
				},
				{
					path: 'lajishibie',
					component: lajishibieList
				},
				{
					path: 'lajishibieDetail',
					component: lajishibieDetail
				},
				{
					path: 'lajishibieAdd',
					component: lajishibieAdd
				},
				{
					path: 'yuyuedizhi',
					component: yuyuedizhiList
				},
				{
					path: 'yuyuedizhiDetail',
					component: yuyuedizhiDetail
				},
				{
					path: 'yuyuedizhiAdd',
					component: yuyuedizhiAdd
				},
				{
					path: 'newstype',
					component: newstypeList
				},
				{
					path: 'newstypeDetail',
					component: newstypeDetail
				},
				{
					path: 'newstypeAdd',
					component: newstypeAdd
				},
			]
		},
		{
			path: '/login',
			component: Login
		},
		{
			path: '/register',
			component: Register
		},
	]
})
