<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%--解决样式丢失--%>
<%
    String contextPath = request.getContextPath();
    String basePath = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort() + contextPath + "/";
%>
<!DOCTYPE html>
<html lang="zh-cn">
<base href="<%=basePath%>">
<head>
    <meta charset="utf-8"/>
    <meta http-equiv="x-ua-compatible" content="ie=edge"/>
    <title>出诊查询</title>
    <meta name="description" content=""/>
    <meta name="viewport" content="width=device-width, initial-scale=1"/>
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
            --secondary: #34a853;
            --accent: #fbbc05;
            --dark: #202124;
            --light: #f8f9fa;
            --gray: #5f6368;
            --light-gray: #dadce0;
            --card-shadow: 0 4px 12px rgba(0, 0, 0, 0.08);
            --transition: all 0.3s ease;
        }

        body {
            background-color: #f5f7fa;
            color: var(--dark);
            line-height: 1.6;
        }

        .container {
            width: 100%;
            max-width: 1200px;
            margin: 0 auto;
            padding: 0 15px;
        }

        /* 顶部栏样式 */
        .top-bar {
            background-color: var(--primary);
            color: white;
            padding: 8px 0;
            font-size: 0.9rem;
        }

        .top-bar-content {
            display: flex;
            justify-content: space-between;
            align-items: center;
        }

        .contact-info {
            display: flex;
            gap: 20px;
        }

        .contact-info i {
            margin-right: 5px;
        }

        .user-actions a {
            color: white;
            text-decoration: none;
            margin-left: 15px;
            transition: var(--transition);
        }

        .user-actions a:hover {
            text-decoration: underline;
        }

        /* 导航栏样式 */
        .navbar {
            background-color: white;
            box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
            position: sticky;
            top: 0;
            z-index: 100;
        }

        .navbar-container {
            display: flex;
            justify-content: space-between;
            align-items: center;
            padding: 15px 0;
        }

        .logo {
            display: flex;
            align-items: center;
            gap: 15px;
        }

        .logo img {
            height: 60px;
        }

        .logo-text {
            font-size: 1.5rem;
            font-weight: 700;
            color: var(--primary);
        }

        .nav-menu {
            display: flex;
            list-style: none;
            gap: 25px;
        }

        .nav-menu li a {
            color: var(--dark);
            text-decoration: none;
            font-weight: 500;
            padding: 8px 0;
            position: relative;
            transition: var(--transition);
        }

        .nav-menu li a:after {
            content: '';
            position: absolute;
            bottom: 0;
            left: 0;
            width: 0;
            height: 3px;
            background-color: var(--primary);
            transition: var(--transition);
        }

        .nav-menu li a:hover,
        .nav-menu li a.active {
            color: var(--primary);
        }

        .nav-menu li a:hover:after,
        .nav-menu li a.active:after {
            width: 100%;
        }

                .appointment-btn {
            background-color: var(--secondary);
            color: white;
            border: none;
            padding: 10px 20px;
            border-radius: 30px;
            font-weight: 600;
            cursor: pointer;
            transition: var(--transition);
            box-shadow: 0 4px 8px rgba(52, 168, 83, 0.3);
        }

        .appointment-btn:hover {
            background-color: #2d8c47;
            transform: translateY(-2px);
        }

        .houtai-btn {
            background-color: var(--secondary);
            color: white;
            border: none;
            padding: 10px 20px;
            border-radius: 30px;
            font-weight: 600;
            cursor: pointer;
            transition: var(--transition);
            box-shadow: 0 4px 8px rgba(52, 168, 83, 0.3);
        }

        .houtai-btn:hover {
            background-color: #2d8c47;
            transform: translateY(-2px);
        }

        /* 公告部分 */
        .section {
            padding: 80px 0;
        }

        .section-header {
            text-align: center;
            margin-bottom: 50px;
        }

        .section-title {
            font-size: 2.2rem;
            color: var(--primary);
            margin-bottom: 15px;
            position: relative;
            display: inline-block;
        }

        .section-title:after {
            content: '';
            position: absolute;
            bottom: -10px;
            left: 50%;
            transform: translateX(-50%);
            width: 60px;
            height: 4px;
            background-color: var(--accent);
            border-radius: 2px;
        }

        .section-subtitle {
            color: var(--gray);
            font-size: 1.1rem;
            max-width: 700px;
            margin: 0 auto;
        }

        /* 页脚样式 */
        .footer {
            background-color: var(--dark);
            color: white;
            padding: 60px 0 30px;
        }

        .footer-grid {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
            gap: 40px;
            margin-bottom: 40px;
        }

        .footer-column h3 {
            font-size: 1.3rem;
            margin-bottom: 20px;
            position: relative;
            padding-bottom: 10px;
        }

        .footer-column h3:after {
            content: '';
            position: absolute;
            bottom: 0;
            left: 0;
            width: 40px;
            height: 3px;
            background-color: var(--accent);
        }

        .footer-links {
            list-style: none;
        }

        .footer-links li {
            margin-bottom: 12px;
        }

        .footer-links a {
            color: #e8eaed;
            text-decoration: none;
            transition: var(--transition);
            display: flex;
            align-items: center;
            gap: 8px;
        }

        .footer-links a:hover {
            color: var(--accent);
            padding-left: 5px;
        }

        .contact-info-footer {
            list-style: none;
        }

        .contact-info-footer li {
            margin-bottom: 15px;
            display: flex;
            align-items: flex-start;
            gap: 12px;
        }

        .contact-info-footer i {
            color: var(--accent);
            font-size: 1.2rem;
            min-width: 24px;
        }

        .copyright {
            text-align: center;
            padding-top: 30px;
            border-top: 1px solid #3c4043;
            color: #9aa0a6;
            font-size: 0.9rem;
        }

        /* 响应式设计 */
        @media (max-width: 992px) {
            .hero-content {
                max-width: 100%;
                text-align: center;
            }

            .hero-image {
                display: none;
            }

            .hero-buttons {
                justify-content: center;
            }
        }

        @media (max-width: 768px) {
            .top-bar-content {
                flex-direction: column;
                gap: 10px;
            }

            .navbar-container {
                flex-direction: column;
                gap: 20px;
            }

            .nav-menu {
                flex-wrap: wrap;
                justify-content: center;
            }

            .section-title {
                font-size: 1.8rem;
            }
        }

        @media (max-width: 480px) {
            .hero h1 {
                font-size: 2.2rem;
            }

            .hero-buttons {
                flex-direction: column;
            }

            .btn {
                width: 100%;
                text-align: center;
            }
        }

        /* 下拉菜单样式 */
        .nav-menu > li {
            position: relative;
        }

        .nav-menu > li .dropdown {
            position: absolute;
            top: 100%;
            left: 0;
            background: white;
            box-shadow: var(--card-shadow);
            min-width: 200px;
            border-radius: 8px;
            padding: 10px 0;
            z-index: 100;
            display: none;
        }

        .nav-menu > li:hover .dropdown {
            display: block;
        }

        .nav-menu > li .dropdown li {
            padding: 0;
        }

        .nav-menu > li .dropdown li a {
            display: block;
            padding: 8px 20px;
            color: var(--dark);
            transition: var(--transition);
        }

        .nav-menu > li .dropdown li a:hover {
            background: rgba(26, 115, 232, 0.1);
            color: var(--primary);
            padding-left: 25px;
        }

        .user-status {
            display: flex;
            flex-direction: column;
        }

        .user-status span {
            font-size: 0.9rem;
        }

        .scroll-top {
            position: fixed;
            bottom: 30px;
            right: 30px;
            width: 40px;
            height: 40px;
            background: var(--primary);
            color: white;
            border-radius: 50%;
            display: flex;
            align-items: center;
            justify-content: center;
            text-decoration: none;
            box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
            z-index: 99;
            opacity: 0.8;
            transition: var(--transition);
        }

        .scroll-top:hover {
            opacity: 1;
            transform: translateY(-3px);
        }

        /* 排班查询专用样式 */
        .schedule-container {
            display: flex;
            gap: 30px;
            margin-top: 30px;
        }

        .schedule-sidebar {
            flex: 0 0 300px;
            background: white;
            border-radius: 10px;
            padding: 25px;
            box-shadow: var(--card-shadow);
            height: fit-content;
        }

        .schedule-content {
            flex: 1;
            background: white;
            border-radius: 10px;
            padding: 30px;
            box-shadow: var(--card-shadow);
        }

        .date-selector {
            margin-bottom: 25px;
        }

        .date-selector label {
            display: block;
            font-weight: 600;
            margin-bottom: 10px;
            color: var(--primary);
            font-size: 1.1rem;
        }

        .date-selector select {
            width: 100%;
            padding: 12px 15px;
            border: 1px solid var(--light-gray);
            border-radius: 8px;
            font-size: 1rem;
            transition: var(--transition);
        }

        .date-selector select:focus {
            border-color: var(--primary);
            outline: none;
            box-shadow: 0 0 0 3px rgba(26, 115, 232, 0.1);
        }

        .department-list {
            margin-top: 30px;
        }

        .department-list summary {
            font-size: 1.2rem;
            font-weight: 600;
            color: var(--primary-light);
            cursor: pointer;
            padding: 10px 0;
            list-style: none;
        }

        .department-list details {
            margin-bottom: 15px;
            border-bottom: 1px solid var(--light-gray);
            padding-bottom: 15px;
        }

        .department-list details:last-child {
            border-bottom: none;
        }

        .department-list ul {
            list-style: none;
            padding-left: 20px;
        }

        .department-list li {
            margin: 12px 0;
        }

        .department-list a {
            color: var(--dark);
            text-decoration: none;
            display: block;
            padding: 8px 15px;
            border-radius: 6px;
            transition: var(--transition);
        }

        .department-list a:hover {
            background-color: rgba(26, 115, 232, 0.1);
            color: var(--primary);
        }

        .department-list a i {
            margin-left: 5px;
            font-size: 0.9rem;
        }

        .schedule-header {
            display: flex;
            align-items: center;
            margin-bottom: 30px;
            padding-bottom: 20px;
            border-bottom: 1px solid var(--light-gray);
        }

        .schedule-header h2 {
            font-size: 1.8rem;
            color: var(--primary);
            margin-right: 20px;
        }

        .schedule-header .remaining {
            font-size: 1.3rem;
            font-weight: 600;
            color: #e74c3c;
        }

        .schedule-table {
            width: 100%;
            border-collapse: collapse;
        }

        .schedule-table th {
            background-color: var(--primary-light);
            color: white;
            padding: 15px;
            text-align: left;
        }

        .schedule-table td {
            padding: 15px;
            border-bottom: 1px solid var(--light-gray);
        }

        .schedule-table tr:last-child td {
            border-bottom: none;
        }

        .time-period {
            font-weight: 600;
            color: var(--primary);
            width: 100px;
        }

        .doctor-schedule {
            display: flex;
            flex-wrap: wrap;
            gap: 15px;
        }

        .doctor-item {
            background-color: #f8fafd;
            padding: 12px 20px;
            border-radius: 8px;
            border: 1px solid var(--light-gray);
            font-size: 1rem;
        }

        .doctor-item .name {
            font-weight: 600;
            color: var(--primary);
        }

        .doctor-item .count {
            color: #e74c3c;
            margin-left: 10px;
        }
    </style>
    <script>
        function getInfo(did) {
            var date = document.getElementsByName("date")[0].value;
            window.location.href = " ${pageContext.request.contextPath}/front/getschedule?did=" + did + "&date=" + date;
        }
    </script>
</head>
<body>
<!-- 顶部信息栏 -->
<div class="top-bar">
    <div class="container">
        <div class="top-bar-content">
            <div class="contact-info">
                <span><i class="fas fa-clock"></i> 开放时间: 周一至周六 9:00 - 19:00</span>
                <span><i class="fas fa-phone"></i> 急诊电话: (0)123 456 7890</span>
            </div>
            <div class="user-actions">
                <c:if test="${patient.pname==null}">
                    <a href="userlogin.jsp"><i class="fas fa-user"></i> 登录/注册</a>
                </c:if>
                <c:if test="${patient.pname!=null}">
                    <a href="patientindex.jsp"> ${patient.pname},您好！</a>
                </c:if>
                <a href="${pageContext.request.contextPath}/patient/toappoBydep" onclick="return checklogin()">
                    <i class="fas fa-calendar-check"></i>
                    预约挂号
                </a>
            </div>
        </div>
    </div>
</div>

<!-- 导航栏 -->
<div class="navbar">
    <div class="container">
        <div class="navbar-container">
            <div class="logo">
                <a href="index.jsp"><img src="images/logo.png" alt="Logo" title="Medical"></a>
            </div>
            <ul class="nav-menu">
                <li><a href="index.jsp">首页</a></li>
                <li><a href="${pageContext.request.contextPath}/front/getannouncementlist">通知公告</a></li>
                <li><a href="${pageContext.request.contextPath}/front/getschedule?did=6" class="active">出诊查询</a></li>
                <li><a href="${pageContext.request.contextPath}/front/getdepartlist">科室介绍</a></li>
                <li><a href="${pageContext.request.contextPath}/front/getdoctorlistbydid">专家介绍</a></li>

            </ul>
            <button class="houtai-btn" href="${pageContext.request.contextPath}/login.jsp">
                <i class="fas fa-calendar-plus"></i> 后台系统入口
            </button>
        </div>
    </div>
</div>

<!-- 排班查询内容区域 -->
<section class="section">
    <div class="container">
        <div class="section-header">
            <h2 class="section-title">出诊查询</h2>
            <p class="section-subtitle">查询医生出诊时间及剩余号源信息</p>
        </div>

        <div class="schedule-container">
            <!-- 左侧边栏（科室选择） -->
            <div class="schedule-sidebar">
                <div class="date-selector">
                    <label for="date-select">日期选择</label>
                    <select id="date-select" name="date" class="input" onchange="changesearch()">
                        <c:forEach items="${nextFiveDays}" var="day">
                            <option value="${day}">${day}</option>
                        </c:forEach>
                    </select>
                </div>

                <div class="department-list">
                    <h3>科室选择</h3>
                    <c:forEach items="${dlistLevelf}" var="df">
                        <details open>
                            <summary>${df.departmentName}</summary>
                            <ul>
                                <c:forEach items="${dlistLevelt}" var="dt">
                                    <c:if test="${dt.departmentPid == df.departmentId}">
                                        <li>
                                            <a href="javascript:getInfo(${dt.departmentId})">
                                                    ${dt.departmentName}
                                                <i class="fas fa-chevron-right"></i>
                                            </a>
                                        </li>
                                    </c:if>
                                </c:forEach>
                            </ul>
                        </details>
                    </c:forEach>
                </div>
            </div>

            <!-- 右侧内容（排班信息） -->
            <div class="schedule-content">
                <div class="schedule-header">
                    <h2>当前科室：${departmentName}</h2>
                    <div class="remaining">剩余号数量：${dcount}</div>
                </div>

                <table class="schedule-table">
                    <thead>
                    <tr>
                        <th>时间</th>
                        <th>${date}</th>
                    </tr>
                    </thead>
                    <tbody>
                    <tr>
                        <td class="time-period">上午</td>
                        <td>
                            <c:choose>
                                <c:when test="${amDoctorSchedule != null}">
                                    <div class="doctor-schedule">
                                        <c:forEach items="${amDoctorSchedule}" var="sch">
                                            <div class="doctor-item">
                                                <span class="name">${sch.doctor.name}</span>
                                                <span class="count">剩余号数量：${sch.visitCount}</span>
                                            </div>
                                        </c:forEach>
                                    </div>
                                </c:when>
                                <c:otherwise>
                                    <div>暂无排班信息</div>
                                </c:otherwise>
                            </c:choose>
                        </td>
                    </tr>
                    <tr>
                        <td class="time-period">下午</td>
                        <td>
                            <c:choose>
                                <c:when test="${pmDoctorSchedule != null}">
                                    <div class="doctor-schedule">
                                        <c:forEach items="${pmDoctorSchedule}" var="sch">
                                            <div class="doctor-item">
                                                <span class="name">${sch.doctor.name}</span>
                                                <span class="count">剩余号数量：${sch.visitCount}</span>
                                            </div>
                                        </c:forEach>
                                    </div>
                                </c:when>
                                <c:otherwise>
                                    <div>暂无排班信息</div>
                                </c:otherwise>
                            </c:choose>
                        </td>
                    </tr>
                    </tbody>
                </table>
            </div>
        </div>
    </div>
</section>

<!-- 页脚 -->
<footer class="footer">
    <div class="container">
        <div class="footer-grid">
            <div class="footer-column">
                <h3>关于我们</h3>
                <ul class="footer-links">
                    <li><a href="#">医院简介</a></li>
                    <li><a href="#">领导团队</a></li>
                    <li><a href="#">医院文化</a></li>
                    <li><a href="#">荣誉资质</a></li>
                    <li><a href="#">联系方式</a></li>
                </ul>
            </div>
            <div class="footer-column">
                <h3>医疗服务</h3>
                <ul class="footer-links">
                    <li><a href="#">科室导航</a></li>
                    <li><a href="#">专家介绍</a></li>
                    <li><a href="#">就诊指南</a></li>
                    <li><a href="#">预约挂号</a></li>
                    <li><a href="#">健康体检</a></li>
                </ul>
            </div>
            <div class="footer-column">
                <h3>患者服务</h3>
                <ul class="footer-links">
                    <li><a href="#">医保政策</a></li>
                    <li><a href="#">住院须知</a></li>
                    <li><a href="#">物价公示</a></li>
                    <li><a href="#">交通指南</a></li>
                    <li><a href="#">满意度调查</a></li>
                </ul>
            </div>
            <div class="footer-column">
                <h3>联系我们</h3>
                <ul class="contact-info-footer">
                    <li><i class="fas fa-map-marker-alt"></i> 地址：XX市XX区XX路123号</li>
                    <li><i class="fas fa-phone"></i> 总机：(000) 123-4567</li>
                    <li><i class="fas fa-envelope"></i> 邮箱：info@medical-center.com</li>
                    <li><i class="fas fa-clock"></i> 工作时间：8:00-18:00（周一至周六）</li>
                </ul>
            </div>
        </div>
        <div class="copyright">
            <p>© 2023 医疗中心 版权所有 | 互联网医院信息服务资格证：XXXX-XXXXX</p>
        </div>
    </div>
</footer>

<!-- 返回顶部按钮 -->
<a href="#" class="scroll-top">
    <i class="fas fa-chevron-up"></i>
</a>

<!-- Font Awesome 图标库 -->
<script src="https://kit.fontawesome.com/a076d05399.js" crossorigin="anonymous"></script>

<script>
    // 用户登录状态模拟
    document.addEventListener('DOMContentLoaded', function() {
        const isLoggedIn = true; // 实际应用中从后端获取

        const loginLink = document.getElementById('login-link');
        const greetingText = document.getElementById('greeting-text');

        if (isLoggedIn) {
            loginLink.style.display = 'none';
            greetingText.style.display = 'block';
        } else {
            loginLink.style.display = 'block';
            greetingText.style.display = 'none';
        }

        // 返回顶部按钮功能
        const scrollTopBtn = document.querySelector('.scroll-top');
        window.addEventListener('scroll', () => {
            if (window.pageYOffset > 300) {
                scrollTopBtn.style.display = 'flex';
            } else {
                scrollTopBtn.style.display = 'none';
            }
        });

        scrollTopBtn.addEventListener('click', (e) => {
            e.preventDefault();
            window.scrollTo({
                top: 0,
                behavior: 'smooth'
            });
        });

        // 设置当前活跃菜单项
        document.querySelectorAll('.nav-menu a').forEach(link => {
            if (link.href === window.location.href ||
                (link.classList.contains('active') && window.location.pathname.includes('schedule'))) {
                link.classList.add('active');
            }
        });
        function checkloginStatus(){
            return sessionStorage.getItem('patient') == null? false : true;
        }
        function checklogin(){
            if(!checkloginStatus()){
                alert("请先登录！");
                window.location.href = "${pageContext.request.contextPath}/userlogin.jsp";
                return false;
            }
            return true;
        }
    });
</script>
</body>
</html>