// 后端服务
const express = require('express');
const bodyParser = require('body-parser');
const cors = require('cors');
const app = express();
const port = 3000;

// 模拟数据库
const users = [];
const orders = [];
let captcha = '1234';

// 中间件
app.use(cors());
app.use(bodyParser.json());
app.use(bodyParser.urlencoded({ extended: true }));

// 获取一次性验证码
app.get('/captcha', (req, res) => {
  // 生成随机验证码
  captcha = Math.random().toString(36).substr(2, 4).toUpperCase();
  res.send(captcha);
});

// 发送短信验证码
app.get('/sendcode', (req, res) => {
  const { phone } = req.query;
  // 这里需要接入真实的短信服务，如阿里云、腾讯云等
  console.log(`向手机 ${phone} 发送验证码: 123456`);
  res.json({ code: 0, msg: '验证码发送成功' });
});

// 手机号验证码登录
app.post('/login_sms', (req, res) => {
  const { phone, code } = req.body;
  // 验证验证码，这里简单模拟
  if (code === '123456') {
    let user = users.find(u => u.phone === phone);
    if (!user) {
      // 自动注册
      user = { id: Date.now(), phone, name: `用户${phone.slice(-4)}`, createTime: new Date() };
      users.push(user);
    }
    res.json({ code: 0, data: user });
  } else {
    res.json({ code: 1, msg: '验证码错误' });
  }
});

// 用户名密码登录
app.post('/login_pwd', (req, res) => {
  const { name, pwd, captcha: inputCaptcha } = req.body;
  // 验证图形验证码
  if (inputCaptcha.toUpperCase() !== captcha) {
    return res.json({ code: 1, msg: '图形验证码错误' });
  }
  const user = users.find(u => u.name === name && u.pwd === pwd);
  if (user) {
    res.json({ code: 0, data: user });
  } else {
    res.json({ code: 1, msg: '用户名或密码错误' });
  }
});

// 根据会话获取用户信息
app.get('/userinfo', (req, res) => {
  // 这里应该从session或token中获取用户信息
  // 简单模拟
  res.json({ code: 0, data: { id: 1, phone: '13800138000', name: '测试用户' } });
});

// 用户登出
app.get('/logout', (req, res) => {
  res.json({ code: 0 });
});

// 根据经纬度获取位置详情
app.get('/position/:geohash', (req, res) => {
  res.json({ 
    code: 0, 
    data: { 
      address: '北京市海淀区', 
      city: '北京市', 
      latitude: '40.10038', 
      longitude: '116.36867'
    }
  });
});

// 获取食品分类列表
app.get('/index_category', (req, res) => {
  res.json({ 
    code: 0, 
    data: [
      { id: 1, name: '美食', icon: 'https://fuss10.elemecdn.com/c/6c/9a/c0e1b3950766b46727bc739a8f494jpeg.jpeg' },
      { id: 2, name: '甜点', icon: 'https://fuss10.elemecdn.com/c/6c/9a/c0e1b3950766b46727bc739a8f494jpeg.jpeg' },
      { id: 3, name: '超市', icon: 'https://fuss10.elemecdn.com/c/6c/9a/c0e1b3950766b46727bc739a8f494jpeg.jpeg' }
    ]
  });
});

// 根据经纬度获取商铺列表
app.get('/shops', (req, res) => {
  res.json({ 
    code: 0, 
    data: [
      { id: 1, name: '测试商家', address: '北京市海淀区', latitude: '40.10038', longitude: '116.36867', score: 4.5 },
      { id: 2, name: '测试商家2', address: '北京市朝阳区', latitude: '40.10038', longitude: '116.36867', score: 4.2 }
    ]
  });
});

// 获取商品
app.get('/shop_goods', (req, res) => {
  res.json({ 
    code: 0, 
    data: [
      { 
        name: '优惠', 
        foods: [
          { name: '南瓜粥', price: 9, sellCount: 91 },
          { name: '鸡蛋灌饼', price: 12, sellCount: 120 }
        ]
      }
    ]
  });
});

// 获取商家信息
app.get('/shop_info', (req, res) => {
  res.json({ 
    code: 0, 
    data: { 
      name: '测试商家', 
      description: '测试商家描述', 
      deliveryTime: 28, 
      score: 4.2
    }
  });
});

// 获取评价
app.get('/shop_ratings', (req, res) => {
  res.json({ 
    code: 0, 
    data: []
  });
});

// 提交订单
app.post('/submit_order', (req, res) => {
  const { userId, foods, totalPrice } = req.body;
  const order = { 
    id: Date.now(), 
    userId, 
    foods, 
    totalPrice, 
    status: '待配送', 
    createTime: new Date()
  };
  orders.push(order);
  res.json({ code: 0, data: order });
});

// 获取订单列表
app.get('/orders/:userId', (req, res) => {
  const { userId } = req.params;
  const userOrders = orders.filter(order => order.userId == userId);
  res.json({ code: 0, data: userOrders });
});

app.listen(port, () => {
  console.log(`后端服务运行在 http://localhost:${port}`);
});