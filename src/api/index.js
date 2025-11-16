/*
 * 接口请求函数
 */
import ajax from './ajax'

const BASE_URL = '/api'

// [1、根据经纬度获取位置详情](#1根据经纬度获取位置详情)<br/>
export const reqPosition = (geohash) => ajax(BASE_URL + '/position/' + geohash)

// [2、获取食品分类列表](#2获取食品分类列表)<br/>
export const reqFoodCategorys = () => ajax(BASE_URL + '/index_category')

// [3、根据经纬度获取商铺列表](#3根据经纬度获取商铺列表)<br/>
export const reqShops = (longitude, latitude) => ajax(BASE_URL + `/shops`, {latitude, longitude})

// [4、根据经纬度和关键字搜索商铺列表](#4根据经纬度和关键字搜索商铺列表)<br/>
export const reqSearchShops = (geohash, keyword) => ajax(BASE_URL + '/search_shops', {geohash, keyword})

// [5、获取一次性验证码](#5获取一次性验证码)<br/>
export const reqCaptcha = () => ajax(BASE_URL + '/captcha')

// [6、用户名密码登陆](#6用户名密码登陆)<br/>
export const reqLoginByPwd = ({name, pwd, captcha}) => ajax(BASE_URL + 'login_pwd', {name, pwd, captcha}, 'POST')

// [7、发送短信验证码](#7发送短信验证码)<br/>
export const reqSendcode = (phone) => ajax(BASE_URL + '/sendcode', {phone})

// [8、手机号验证码登陆](#8手机号验证码登陆)<br/>
export const reqLoginByPhone = (phone, code) => ajax(BASE_URL + '/login_sms', {phone, code}, 'POST')

// [9、根据会话获取用户信息](#9根据会话获取用户信息)<br/>
export const reqUserInfo = () => ajax(BASE_URL + '/userinfo')

// [10、用户登出](#10用户登出)<br/>// 用户登出
export const reqLogOut = () => ajax(BASE_URL + '/logout')

// [11、用户注册](#11用户注册)<br/>
export const reqRegister = (phone, password, code) => ajax(BASE_URL + '/register', {phone, password, code}, 'POST')

// 提交订单
export const reqSubmitOrder = (order) => ajax(BASE_URL + '/submit_order', order, 'POST')

// 获取订单列表
export const reqOrders = (userId) => ajax(BASE_URL + `/orders/${userId}`)

// 获取商品
export const reqShopGoods = () => ajax(BASE_URL + '/shop_goods')

// 获取评价
export const reqShopRatings = () => ajax(BASE_URL + '/shop_ratings')

// 获取商家信息
export const reqShopInfo = () => ajax(BASE_URL + '/shop_info')
