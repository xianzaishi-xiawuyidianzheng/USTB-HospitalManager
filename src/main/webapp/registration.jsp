<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%--解决样式丢失--%>
<%
    String contextPath = request.getContextPath();
    String basePath = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort() + contextPath + "/";
%>
<base href="<%=basePath%>">
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>登录注册</title>
    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
            font-family: 'Segoe UI', 'Microsoft YaHei', sans-serif;
        }

        :root {
            --primary: #1a73e8;
            --primary-light: #4285f4;
            --primary-dark: #0d47a1;
            --secondary: #34a853;
            --accent: #fbbc05;
            --error: #e53935;
            --dark: #202124;
            --light: #f8f9fa;
            --gray: #5f6368;
            --light-gray: #dadce0;
            --card-shadow: 0 6px 20px rgba(0, 0, 0, 0.1);
            --transition: all 0.3s ease;
        }

        body {
            background: linear-gradient(135deg, #1a73e8, #4285f4);
            color: var(--dark);
            line-height: 1.6;
            min-height: 100vh;
            display: flex;
            justify-content: center;
            align-items: center;
            padding: 20px;
        }

        .container {
            display: flex;
            max-width: 1000px;
            width: 100%;
            background: white;
            border-radius: 20px;
            box-shadow: var(--card-shadow);
            overflow: hidden;
            height: 600px;
        }

        .welcome-panel {
            flex: 1;
            background: linear-gradient(135deg, var(--primary), var(--primary-dark));
            color: white;
            padding: 50px;
            display: flex;
            flex-direction: column;
            justify-content: center;
            position: relative;
            overflow: hidden;
        }

        .welcome-panel::before {
            content: "";
            position: absolute;
            width: 300px;
            height: 300px;
            border-radius: 50%;
            background: rgba(255, 255, 255, 0.1);
            top: -100px;
            right: -100px;
        }

        .welcome-panel::after {
            content: "";
            position: absolute;
            width: 200px;
            height: 200px;
            border-radius: 50%;
            background: rgba(255, 255, 255, 0.1);
            bottom: -80px;
            left: -80px;
        }

        .welcome-content {
            position: relative;
            z-index: 2;
        }

        .welcome-panel h1 {
            font-size: 2.5rem;
            margin-bottom: 20px;
        }

        .welcome-panel p {
            font-size: 1.1rem;
            opacity: 0.9;
            margin-bottom: 30px;
            max-width: 400px;
        }

        .features {
            list-style: none;
            margin-top: 40px;
        }

        .features li {
            display: flex;
            align-items: center;
            margin-bottom: 20px;
            font-size: 1rem;
        }

        .features li i {
            background: rgba(255, 255, 255, 0.2);
            width: 40px;
            height: 40px;
            border-radius: 50%;
            display: flex;
            align-items: center;
            justify-content: center;
            margin-right: 15px;
            font-size: 1.2rem;
        }

        .auth-container {
            flex: 1;
            padding: 50px;
            display: flex;
            flex-direction: column;
            justify-content: center;
        }

        .tabs {
            display: flex;
            margin-bottom: 30px;
            border-bottom: 2px solid var(--light-gray);
        }

        .tab {
            padding: 15px 25px;
            font-size: 1.1rem;
            font-weight: 600;
            cursor: pointer;
            color: var(--gray);
            transition: var(--transition);
            position: relative;
        }

        .tab.active {
            color: var(--primary);
        }

        .tab.active::after {
            content: "";
            position: absolute;
            bottom: -2px;
            left: 0;
            width: 100%;
            height: 4px;
            background: var(--primary);
            border-radius: 2px;
        }

        .auth-form {
            display: none;
        }

        .auth-form.active {
            display: block;
            animation: fadeIn 0.5s ease;
        }

        @keyframes fadeIn {
            from { opacity: 0; transform: translateY(10px); }
            to { opacity: 1; transform: translateY(0); }
        }

        .form-header {
            margin-bottom: 30px;
        }

        .form-header h2 {
            font-size: 1.8rem;
            color: var(--primary);
            margin-bottom: 10px;
        }

        .form-header p {
            color: var(--gray);
            font-size: 1rem;
        }

        .form-group {
            margin-bottom: 25px;
        }

        .form-group label {
            display: block;
            margin-bottom: 8px;
            font-weight: 500;
            color: var(--dark);
        }

        .form-group input {
            width: 100%;
            padding: 15px 20px;
            border: 1px solid var(--light-gray);
            border-radius: 10px;
            font-size: 1rem;
            transition: var(--transition);
        }

        .form-group input:focus {
            border-color: var(--primary);
            outline: none;
            box-shadow: 0 0 0 3px rgba(26, 115, 232, 0.1);
        }

        .form-group input.error {
            border-color: var(--error);
        }

        .form-error {
            color: var(--error);
            font-size: 0.9rem;
            margin-top: 5px;
            display: block;
        }

        .remember-forgot {
            display: flex;
            justify-content: space-between;
            align-items: center;
            margin-bottom: 25px;
        }

        .remember {
            display: flex;
            align-items: center;
        }

        .remember input {
            width: 18px;
            height: 18px;
            margin-right: 10px;
            accent-color: var(--primary);
        }

        .remember label {
            font-size: 0.95rem;
            color: var(--gray);
        }

        .forgot-password {
            color: var(--primary);
            text-decoration: none;
            font-size: 0.95rem;
            transition: var(--transition);
        }

        .forgot-password:hover {
            text-decoration: underline;
        }

        .auth-btn {
            width: 100%;
            padding: 15px;
            background: var(--primary);
            color: white;
            border: none;
            border-radius: 10px;
            font-size: 1.1rem;
            font-weight: 600;
            cursor: pointer;
            transition: var(--transition);
            margin-bottom: 25px;
        }

        .auth-btn:hover {
            background: var(--primary-light);
            transform: translateY(-3px);
            box-shadow: 0 5px 15px rgba(26, 115, 232, 0.3);
        }

        .divider {
            display: flex;
            align-items: center;
            margin: 25px 0;
            color: var(--gray);
        }

        .divider::before,
        .divider::after {
            content: "";
            flex: 1;
            border-bottom: 1px solid var(--light-gray);
        }

        .divider span {
            padding: 0 15px;
            font-size: 0.9rem;
        }

        .social-login {
            display: flex;
            justify-content: center;
            gap: 15px;
            margin-bottom: 25px;
        }

        .social-btn {
            width: 50px;
            height: 50px;
            border-radius: 50%;
            display: flex;
            align-items: center;
            justify-content: center;
            background: var(--light);
            color: var(--gray);
            border: 1px solid var(--light-gray);
            font-size: 1.2rem;
            cursor: pointer;
            transition: var(--transition);
        }

        .social-btn:hover {
            background: var(--primary-light);
            color: white;
            transform: translateY(-3px);
        }

        .switch-auth {
            text-align: center;
            font-size: 1rem;
            color: var(--gray);
        }

        .switch-auth a {
            color: var(--primary);
            text-decoration: none;
            font-weight: 600;
            margin-left: 5px;
            transition: var(--transition);
        }

        .switch-auth a:hover {
            text-decoration: underline;
        }

        /* 响应式调整 */
        @media (max-width: 900px) {
            .container {
                flex-direction: column;
                height: auto;
                max-width: 500px;
            }

            .welcome-panel {
                padding: 30px;
            }

            .welcome-panel h1 {
                font-size: 2rem;
            }

            .auth-container {
                padding: 30px;
            }
        }
    </style>
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0-beta3/css/all.min.css">
    <script src="https://cdnjs.cloudflare.com/ajax/libs/jquery/3.6.0/jquery.min.js"></script>
</head>
<body>
<div class="container">
    <!-- 欢迎面板 -->
    <div class="welcome-panel">
        <div class="welcome-content">
            <h1>医疗中心患者平台</h1>
            <p>登录或注册账号，享受便捷的预约挂号、报告查询和健康管理服务</p>

            <ul class="features">
                <li>
                    <i class="fas fa-calendar-check"></i>
                    <div>在线预约挂号，节省排队时间</div>
                </li>
                <li>
                    <i class="fas fa-file-medical"></i>
                    <div>电子病历与检查报告随时查看</div>
                </li>
                <li>
                    <i class="fas fa-comments"></i>
                    <div>在线咨询医生，获取专业建议</div>
                </li>
                <li>
                    <i class="fas fa-bell"></i>
                    <div>就诊提醒与健康管理服务</div>
                </li>
            </ul>
        </div>
    </div>

    <!-- 认证面板 -->
    <div class="auth-container">

        <div class="tab active" data-tab="register">注册</div>

        <!-- 注册表单 -->
        <form id="register-form" class="auth-form active" action="${pageContext.request.contextPath}/patient/SignUp" method="post" onsubmit="return checkFormData()">
            <div class="form-header">
                <h2>创建新账户</h2>
                <p>注册后即可享受便捷的医疗服务</p>
            </div>

            <div class="form-group">
                <label for="register-idcard">身份证号</label>
                <input type="text" id="register-idcard" name="idcard" placeholder="请输入18位身份证号" onblur="checkidcard(this.value)" required>
                <span id="tip" class="form-error"></span>
            </div>

            <div class="form-group">
                <label for="register-phone">手机号</label>
                <input type="text" id="register-phone" name="phone" placeholder="请输入11位手机号" onblur="checkphone(this.value)" required>
                <span id="phonetip" class="form-error"></span>
            </div>

            <div class="form-group">
                <label for="register-password">密码</label>
                <input type="password" id="register-password" name="password" placeholder="设置登录密码" onblur="checkpwdEmp(this.value)" required>
                <span id="pwdemptip" class="form-error"></span>
            </div>

            <div class="form-group">
                <label for="register-password-valid">确认密码</label>
                <input type="password" id="register-password-valid" name="password_valid" placeholder="再次输入密码" onblur="checkpwd(this.value)" required>
                <span id="pwdtip" class="form-error"></span>
            </div>

            <button type="submit" class="auth-btn">注册</button>

            <div class="switch-auth">
                已有账户? <a href="userlogin.jsp" class="switch-to-login">立即登录</a>
            </div>
        </form>


    </div>
</div>

<script>

    // 注册表单验证函数
    //判断身份证号是否已经存在
    function checkidcard(Idcard){
        var flag=false;
        if(Idcard === '' || Idcard === null){
            $("#tip").html("请输入身份证号").css("color", "#e53935");
            return false;
        }

        if(Idcard.length !== 18){
            $("#tip").html("请输入正确的身份证号格式").css("color", "#e53935");
            return false;
        }

        $.ajaxSettings.async=false;
        $.get("${pageContext.request.contextPath}/checkIdCard?idcard="+Idcard,function(res){
            if (res === "true"){
                console.log("身份证验证通过~");
                flag=true;
                $("#tip").html("");
            }else if (res === 'false'){
                flag=false;
                $("#tip").html("此身份证号已经被注册").css("color", "#e53935");
            }
        },"text");

        return flag;
    }

    //判断手机号是否已经存在
    function checkphone(phone){
        var flag=false;
        if(phone === '' || phone === null){
            $("#phonetip").html("请输入手机号").css("color", "#e53935");
            return false;
        }

        if(phone.length !== 11){
            $("#phonetip").html("请输入正确的手机号格式").css("color", "#e53935");
            return false;
        }

        $.ajaxSettings.async=false;
        $.get("${pageContext.request.contextPath}/checkPhone?phone="+phone,function(res){
            if (res === "true"){
                console.log("手机号验证通过~");
                flag=true;
                $("#phonetip").html("");
            }else if (res === 'false'){
                flag=false;
                $("#phonetip").html("此手机号已注册").css("color", "#e53935");
            }
        },"text");

        return flag;
    }

    //判断是否输入密码
    function checkpwdEmp(pwd){
        if(pwd == null || pwd === ''){
            $("#pwdemptip").html("请输入密码").css("color", "#e53935");
            return false;
        }else{
            $("#pwdemptip").html("");
            console.log("密码验证通过~");
            return true;
        }
    }

    //判断两次密码是否相同
    function checkpwd(pwd_valid){
        var pwd=$("#register-password").val();
        if(pwd_valid === pwd && pwd !== "" && pwd != null){
            console.log("验证密码通过！");
            $("#pwdtip").html("");
            return true;
        }else{
            console.log("不通过！");
            $("#pwdtip").html("两次输入的密码不匹配").css("color", "#e53935");
            return false;
        }
    }

    //提交前确认是否符合要求
    function checkFormData(){
        var pwdv=$("#register-password-valid").val();
        var pwd=$("#register-password").val();
        var idcard=$("#register-idcard").val();
        var phone=$("#register-phone").val();

        var flag1=checkpwd(pwdv);
        var flag2=checkpwdEmp(pwd);
        var flag3=checkidcard(idcard);
        var flag4=checkphone(phone);

        if (flag1 === true && flag2 === true && flag3 === true && flag4 === true){
            return true;
        }else{
            alert("注册信息有误，请重新输入");
            return false;
        }
    }
</script>
</body>
</html>