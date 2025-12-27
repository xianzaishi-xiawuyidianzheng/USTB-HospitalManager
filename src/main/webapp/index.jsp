<!DOCTYPE html>
<html lang="zh-CN">
<head>
	<meta charset="UTF-8">
	<meta name="viewport" content="width=device-width, initial-scale=1.0">
	<title>北京科技大学校医院</title>
	<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
	<link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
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

		/* 轮播图样式 */
		.hero {
			background: linear-gradient(135deg, #1a73e8 0%, #6c8ef5 100%);
			color: white;
			padding: 80px 0;
			position: relative;
			overflow: hidden;
		}

		.hero-content {
			position: relative;
			z-index: 2;
			max-width: 600px;
		}

		.hero h1 {
			font-size: 2.8rem;
			margin-bottom: 20px;
			line-height: 1.2;
		}

		.hero p {
			font-size: 1.2rem;
			margin-bottom: 30px;
			opacity: 0.9;
		}

		.hero-buttons {
			display: flex;
			gap: 15px;
		}

		.btn {
			padding: 12px 25px;
			border-radius: 30px;
			font-weight: 600;
			text-decoration: none;
			display: inline-block;
			transition: var(--transition);
		}

		.btn-primary {
			background-color: var(--accent);
			color: var(--dark);
		}

		.btn-outline {
			background-color: transparent;
			border: 2px solid white;
			color: white;
		}

		.btn:hover {
			transform: translateY(-3px);
			box-shadow: 0 5px 15px rgba(0, 0, 0, 0.1);
		}

		.hero-image {
			position: absolute;
			right: 0;
			top: 50%;
			transform: translateY(-50%);
			width: 45%;
			max-width: 500px;
			border-radius: 10px;
			box-shadow: var(--card-shadow);
			overflow: hidden;
		}

		.hero-image img {
			width: 100%;
			height: auto;
			display: block;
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

		.announcement-grid {
			display: grid;
			grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
			gap: 30px;
		}

		.announcement-card {
			background: white;
			border-radius: 10px;
			overflow: hidden;
			box-shadow: var(--card-shadow);
			transition: var(--transition);
		}

		.announcement-card:hover {
			transform: translateY(-10px);
			box-shadow: 0 10px 25px rgba(0, 0, 0, 0.1);
		}

		.announcement-header {
			padding: 20px;
			background-color: var(--primary-light);
			color: white;
		}

		.announcement-title {
			font-size: 1.3rem;
			margin-bottom: 5px;
		}

		.announcement-meta {
			font-size: 0.9rem;
			opacity: 0.8;
		}

		.announcement-body {
			padding: 20px;
		}

		.announcement-body p {
			margin-bottom: 15px;
			color: var(--gray);
		}

		/* 科室部分 */
		.departments-grid {
			display: grid;
			grid-template-columns: repeat(auto-fit, minmax(280px, 1fr));
			gap: 25px;
		}

		.department-card {
			background: white;
			border-radius: 10px;
			overflow: hidden;
			box-shadow: var(--card-shadow);
			transition: var(--transition);
			text-align: center;
			padding: 30px 20px;
		}

		.department-card:hover {
			transform: translateY(-5px);
			box-shadow: 0 8px 20px rgba(0, 0, 0, 0.1);
		}

		.department-icon {
			width: 80px;
			height: 80px;
			background: rgba(26, 115, 232, 0.1);
			border-radius: 50%;
			display: flex;
			align-items: center;
			justify-content: center;
			margin: 0 auto 20px;
			color: var(--primary);
			font-size: 2rem;
		}

		.department-name {
			font-size: 1.3rem;
			margin-bottom: 10px;
			color: var(--dark);
		}

		.department-desc {
			color: var(--gray);
			font-size: 0.95rem;
			line-height: 1.6;
		}

		/* 医生部分 */
		.doctors-grid {
			display: grid;
			grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
			gap: 30px;
		}

		.doctor-card {
			background: white;
			border-radius: 10px;
			overflow: hidden;
			box-shadow: var(--card-shadow);
			transition: var(--transition);
		}

		.doctor-card:hover {
			transform: translateY(-5px);
			box-shadow: 0 10px 25px rgba(0, 0, 0, 0.1);
		}

		.doctor-image {
			width: 100%;
			height: 220px;
			background-color: #f0f4f8;
			display: flex;
			align-items: center;
			justify-content: center;
			color: var(--light-gray);
			font-size: 3rem;
		}

		.doctor-image img {
			width: 100%;
			height: 100%;
			object-fit: cover;
		}

		.doctor-info {
			padding: 20px;
			text-align: center;
		}

		.doctor-name {
			font-size: 1.2rem;
			margin-bottom: 5px;
		}

		.doctor-title {
			color: var(--primary);
			font-size: 0.95rem;
			margin-bottom: 10px;
		}

		.doctor-bio {
			color: var(--gray);
			font-size: 0.9rem;
			line-height: 1.6;
			height: 80px;
			overflow: hidden;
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
	</style>
</head>
<body>
<!-- 顶部栏 -->
<div class="top-bar">
	<div class="container top-bar-content">
		<div class="contact-info">
			<div><i class="fas fa-clock"></i> 周一至周六: 8:00-18:00</div>
			<div><i class="fas fa-phone-alt"></i> 急诊电话: (010) 6233-2799</div>
		</div>

		<div class="user-actions">
			<c:if test="${patient.pname==null}">
			    <a href="${pageContext.request.contextPath}/userlogin.jsp"><i class="fas fa-user"></i> 登录/注册</a>
			</c:if>
			<c:if test="${patient.pname!=null}">
				<a href="${pageContext.request.contextPath}/patientindex.jsp"> ${patient.pname},您好！</a>
			</c:if>
			<a href="${pageContext.request.contextPath}/patient/toappoBydep" onclick="return checklogin()">
				<i class="fas fa-calendar-check"></i>
				预约挂号
			</a>
		</div>
	</div>
</div>

<!-- 导航栏 -->
<nav class="navbar">
	<div class="container navbar-container">
		<div class="logo">
			<div class="logo-icon">
				<i class="fas fa-hospital-alt" style="font-size: 2.5rem; color: var(--primary);"></i>
			</div>
			<div class="logo-text">北京科技大学校医院</div>
		</div>

		<ul class="nav-menu">
			<li><a href="index.jsp" class="active">首页</a></li>
			<li><a href="${pageContext.request.contextPath}/front/getannouncementlist">通知公告</a></li>
			<li><a href="${pageContext.request.contextPath}/front/getschedule?did=6">出诊查询</a></li>
			<li><a href="${pageContext.request.contextPath}/front/getdepartlist">科室介绍</a></li>
			<li><a href="${pageContext.request.contextPath}/front/getdoctorlistbydid">专家介绍</a></li>
		</ul>


		<a class="houtai-btn" href="${pageContext.request.contextPath}/login.jsp">
			<i class="fas fa-calendar-plus"></i> 后台系统入口
		</a>
	</div>
</nav>

<!-- 轮播图/横幅区域 -->
<section class="hero">
	<div class="container">
		<div class="hero-content">
			<h1>关爱师生健康<br>提供专业医疗服务</h1>
			<p>北京科技大学校医院致力于为全校师生提供优质、便捷的医疗服务，保障师生健康，服务学校发展</p>
			<div class="hero-buttons">
				<a href="${pageContext.request.contextPath}/patient/toappoBydep" class="btn btn-primary" onclick="return checklogin()">
					<i class="fas fa-calendar-check"></i>
					立即预约
				</a>
				<a href="${pageContext.request.contextPath}/front/getschedule?did=6" class="btn btn-outline"><i class="fas fa-user-md"></i> 医生排班</a>
			</div>
		</div>
		<div class="hero-image">
			<img src="https://images.unsplash.com/photo-1519494026892-80bbd2d6fd0d?q=80&w=1000" alt="医院环境">
		</div>
	</div>
</section>

<!-- 公告部分 -->
<section class="section">
	<div class="container">
		<div class="section-header">
			<h2 class="section-title">最新公告</h2>
			<p class="section-subtitle">及时了解校医院最新通知和健康资讯</p>
		</div>

		<div class="announcement-grid">
			<c:forEach items="${announcements}" var="an" begin="0" end="2">
				<div class="announcement-card">
					<div class="announcement-header">
						<h3 class="announcement-title">${an.title}</h3>
						<div class="announcement-meta">${an.creationTime} | ${an.creator}</div>
					</div>
					<div class="announcement-body">
						<p>${an.content}</p>
						<a href="${pageContext.request.contextPath}/front/getannouncementlist" class="btn btn-outline" style="border-color: var(--primary); color: var(--primary);">查看详情</a>
					</div>
				</div>
			</c:forEach>
		</div>
	</div>
</section>

<!-- 科室介绍 -->
<section class="section" style="background-color: #f0f7ff;">
	<div class="container">
		<div class="section-header">
			<h2 class="section-title">特色科室</h2>
			<p class="section-subtitle">专业医疗团队，提供全方位医疗服务</p>
		</div>

		<div class="departments-grid">
			<c:forEach items="${departs}" var="depart">
				<div class="department-card">
					<div class="department-icon">
						<i class="fas fa-hospital-alt"></i>
					</div>
					<h3 class="department-name">${depart.departmentName}</h3>
					<p class="department-desc">${depart.departmentDescription}</p>
				</div>
			</c:forEach>
		</div>
	</div>
</section>

<!-- 医生介绍 -->
<section class="section">
	<div class="container">
		<div class="section-header">
			<h2 class="section-title">专家团队</h2>
			<p class="section-subtitle">经验丰富的医疗专家，提供专业诊疗服务</p>
		</div>

		<div class="doctors-grid">
			<c:forEach items="${doctors}" var="doctor">
				<div class="doctor-card">
					<div class="doctor-image">
						<img src="${pageContext.request.contextPath}/${doctor.avatar}" alt="${doctor.name}">
					</div>
					<div class="doctor-info">
						<h3 class="doctor-name">${doctor.name}</h3>
						<div class="doctor-title">${doctor.professionalTitle.titleName}</div>
						<p class="doctor-bio">${doctor.introduction}</p>
					</div>
				</div>
			</c:forEach>
		</div>
	</div>
</section>

<!-- 页脚 -->
<footer class="footer">
	<div class="container">
		<div class="footer-grid">
			<div class="footer-column">
				<h3>关于我们</h3>
				<p style="color: #e8eaed; margin-bottom: 20px;">北京科技大学校医院是学校直属的医疗机构，为全校师生提供优质的医疗服务和健康保障。</p>
				<ul class="footer-links">
					<li><a href="index.jsp"><i class="fas fa-chevron-right"></i> 首页</a></li>
					<li><a href="${pageContext.request.contextPath}/front/getannouncementlist"><i class="fas fa-chevron-right"></i> 通知公告</a></li>
					<li><a href="${pageContext.request.contextPath}/patient/toappoBydep" onclick="return checklogin()"><i class="fas fa-chevron-right"></i> 预约挂号</a></li>
					<li><a href="${pageContext.request.contextPath}/front/getdepartlist"><i class="fas fa-chevron-right"></i> 科室介绍</a></li>
					<li><a href="${pageContext.request.contextPath}/front/getdoctorlistbydid"><i class="fas fa-chevron-right"></i> 专家团队</a></li>
				</ul>
			</div>

			<div class="footer-column">
				<h3>快速链接</h3>
				<ul class="footer-links">
					<li><a href="#"><i class="fas fa-chevron-right"></i> 首页</a></li>
					<li><a href="#"><i class="fas fa-chevron-right"></i> 通知公告</a></li>
					<li><a href="#"><i class="fas fa-chevron-right"></i> 预约挂号</a></li>
					<li><a href="#"><i class="fas fa-chevron-right"></i> 科室介绍</a></li>
					<li><a href="#"><i class="fas fa-chevron-right"></i> 专家团队</a></li>
				</ul>
			</div>

			<div class="footer-column">
				<h3>联系方式</h3>
				<ul class="contact-info-footer">
					<li>
						<i class="fas fa-map-marker-alt"></i>
						<span>北京市海淀区学院路30号北京科技大学校内</span>
					</li>
					<li>
						<i class="fas fa-phone-alt"></i>
						<span>总机: (010) 6233-2799<br>急诊: (010) 6233-2120</span>
					</li>
					<li>
						<i class="fas fa-envelope"></i>
						<span>hospital@ustb.edu.cn</span>
					</li>
					<li>
						<i class="fas fa-clock"></i>
						<span>工作时间: 周一至周六 8:00-18:00<br>急诊: 24小时开放</span>
					</li>
				</ul>
			</div>
		</div>

		<div class="copyright">
			<p>&copy; 2023 北京科技大学校医院 版权所有 | 京ICP备12345678号</p>
		</div>
	</div>
</footer>

<script>
	// 简单的交互效果
	document.addEventListener('DOMContentLoaded', function() {
		// 导航菜单悬停效果
		const navLinks = document.querySelectorAll('.nav-menu a');
		navLinks.forEach(link => {
			link.addEventListener('mouseenter', function() {
				this.style.color = '#1a73e8';
			});

			link.addEventListener('mouseleave', function() {
				if (!this.classList.contains('active')) {
					this.style.color = '#202124';
				}
			});
		});

		// 卡片悬停效果增强
		const cards = document.querySelectorAll('.announcement-card, .department-card, .doctor-card');
		cards.forEach(card => {
			card.addEventListener('mouseenter', function() {
				this.style.transform = 'translateY(-10px)';
			});

			card.addEventListener('mouseleave', function() {
				this.style.transform = 'translateY(0)';
			});
		});

		// 预约按钮效果
		const appointmentBtn = document.querySelector('.appointment-btn');
		if (appointmentBtn) {
			appointmentBtn.addEventListener('click', function() {
				alert('即将跳转到预约挂号页面...');
				// 实际应用中这里会跳转到预约页面
			});
		}
	});
</script>
<script>
	$(document).ready(function() {
		var loginStatus = $('#userbox').data('login-status');
		console.log(loginStatus);
		if (loginStatus !== null && loginStatus !== '' ) {
			// 用户已登录，显示问候语
			$('#greeting-text').show();
			$('#login-link').hide();
		} else {
			// 用户未登录，显示登录/注册链接
			$('#login-link').show();
			$('#greeting-text').hide();
		}
	});
	function checkloginStatus() {
		return ${not empty sessionScope.patient.pname};
	}
	function checklogin(){
		if(!checkloginStatus()){
			alert("请先登录！");
			window.location.href = "${pageContext.request.contextPath}/userlogin.jsp";
			return false;
		}
		return true;
	}
</script>
<%
	String successMessage = (String) request.getAttribute("successMessage");
	if (successMessage != null) {
%>
<script>
	alert("<%= successMessage %>");
</script>
<%
	}
%>

</body>
</html>