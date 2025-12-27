<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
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
    <title>doctor</title>
    <meta name="description" content=""/>
    <meta name="viewport" content="width=device-width, initial-scale=1"/>
    <link rel="shortcut icon" type="image/x-icon" href="assets/images/favicon.svg"/>
    <!-- Place favicon.ico in the root directory -->

    <!-- Web Font -->
    <link
            href="https://fonts.googleapis.com/css2?family=Rubik:ital,wght@0,300;0,400;0,500;0,600;0,700;0,800;0,900;1,300;1,400;1,500;1,600;1,700;1,800;1,900&display=swap"
            rel="stylesheet">

    <link
            href="https://fonts.googleapis.com/css2?family=Merriweather:ital,wght@0,300;0,400;0,700;0,900;1,300;1,400;1,700;1,900&display=swap"
            rel="stylesheet">


    <!-- ========================= CSS here ========================= -->
    <link rel="stylesheet" href="assets/css/bootstrap.min.css"/>
    <link rel="stylesheet" href="assets/css/LineIcons.2.0.css"/>
    <link rel="stylesheet" href="assets/css/animate.css"/>
    <link rel="stylesheet" href="assets/css/tiny-slider.css"/>
    <link rel="stylesheet" href="assets/css/glightbox.min.css"/>
    <link rel="stylesheet" href="assets/css/main.css"/>
    <link rel="stylesheet" href="css/pintuer.css">
    <link rel="stylesheet" href="css/admin.css">
    <script src="js/jquery.js"></script>
    <script src="js/pintuer.js"></script>

</head>

<body>

<div class="panel admin-panel">

    <div class="panel-head" style="background-color: #E3F4FD"><strong class="icon-reorder"><font
            size="3">出诊查询</font> </strong> <a href=""
                                                  style="float:right; display:none;">添加字段</a></div>
    <div class="padding border-bottom" style="background-color: #F8FCFE">
        <ul class="search" style="padding-left:10px;">
            <li><font size="3" color="#51B8F1"><b>当前科室：${departmentName}</b></font> </li>
            <li><font size="3" ><b>本周排班信息：</b></font> </li>
        </ul>
        <div class="doctor-calendar-table table-responsive">

            <table class="table" style="background-color: #F3FAFE" >
                <thead >
                <tr >
                    <th>时间</th>
                    <c:forEach items="${weekDays}" var="weekday">
                        <th>${weekday}</th>
                    </c:forEach>
                </tr>
                </thead>
                <tbody>
                <tr>
                    <td><span class="time"><b>上午</b></span></td>
                    <c:forEach items="${weekDays}" var="weekday">
                        <td>
                            <c:forEach items="${amDoctorSchedule}" var="sch">
                                <c:if test="${sch.date == weekday}">
                                    <span><font size="3">${sch.doctor.name}</font></span>
                                </c:if>
                            </c:forEach>
                        </td>
                    </c:forEach>
                </tr>

                <tr>
                    <td><span class="time"><b>下午</b></span></td>
                    <c:forEach items="${weekDays}" var="weekday">
                        <td>
                            <c:forEach items="${pmDoctorSchedule}" var="sch">
                                <c:if test="${sch.date == weekday}">
                                    <span><font size="3">${sch.doctor.name}</font></span>
                                </c:if>
                            </c:forEach>
                        </td>
                    </c:forEach>
                </tr>
                </tbody>
            </table>
        </div>
    </div>
</div>

<!-- ========================= JS here ========================= -->
<script src="assets/js/bootstrap.min.js"></script>
<script src="assets/js/wow.min.js"></script>
<script src="assets/js/tiny-slider.js"></script>
<script src="assets/js/glightbox.min.js"></script>
<script src="assets/js/main.js"></script>
</body>

</html>