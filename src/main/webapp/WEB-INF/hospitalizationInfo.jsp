<%--
  Created by IntelliJ IDEA.
  User: XinXin~
  Date: 2024/7/15
  Time: 13:32
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%--解决样式丢失--%>
<%
    String contextPath = request.getContextPath();
    String basePath = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort() + contextPath + "/";
%>
<!DOCTYPE html>
<html class="no-js" lang="zxx">
<base href="<%=basePath%>">
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=utf-8"/>
    <meta http-equiv="X-UA-Compatible" content="IE=edge">
    <meta name="viewport" content="width=device-width, initial-scale=1.0, maximum-scale=1.0, user-scalable=no"/>
    <meta name="renderer" content="webkit">
    <title></title>
    <link rel="stylesheet" href="css/pintuer.css">
    <link rel="stylesheet" href="css/admin.css">
    <script src="js/jquery.js"></script>
    <script src="js/pintuer.js"></script>
    <meta charset="utf-8" />
    <meta http-equiv="x-ua-compatible" content="ie=edge" />
    <meta name="description" content="" />
    <meta name="viewport" content="width=device-width, initial-scale=1" />
    <link rel="shortcut icon" type="image/x-icon" href="assets/images/favicon.svg" />
    <!-- Place favicon.ico in the root directory -->

    <!-- Web Font -->
    <link
            href="https://fonts.googleapis.com/css2?family=Rubik:ital,wght@0,300;0,400;0,500;0,600;0,700;0,800;0,900;1,300;1,400;1,500;1,600;1,700;1,800;1,900&display=swap"
            rel="stylesheet">

    <link
            href="https://fonts.googleapis.com/css2?family=Merriweather:ital,wght@0,300;0,400;0,700;0,900;1,300;1,400;1,700;1,900&display=swap"
            rel="stylesheet">


    <!-- ========================= CSS here ========================= -->
    <link rel="stylesheet" href="assets/css/bootstrap.min.css" />
    <link rel="stylesheet" href="assets/css/LineIcons.2.0.css" />
    <link rel="stylesheet" href="assets/css/animate.css" />
    <link rel="stylesheet" href="assets/css/tiny-slider.css" />
    <link rel="stylesheet" href="assets/css/glightbox.min.css" />
    <link rel="stylesheet" href="assets/css/main.css" />
    <script>
        function dischargedById(hid,pid) {
            //提示
            if (confirm("确认您的身份已经康复，要办理出院吗？")) {
                var url = "${pageContext.request.contextPath}/patient/dischargedById?hid=" + hid + "&pid=" + pid;
                window.location.href=url;
            }
        }
    </script>
</head>
<body>
<!-- Start Doctor Calendar Area -->
<%--<section class="doctor-calendar-area section">--%>
<div class="panel admin-panel">
    <div class="panel-head" style="background-color: #e6f0e5;"><strong><span class="icon-book"></span> 住院信息</strong></div>
    <div class="padding border-bottom">
                    <div class="doctor-calendar-table table-responsive">
                        <input type="hidden" name="pid" id="pid" value="${patient.patientId}">
                        <table class="table">
                            <thead style="font-size: xx-large">
                            <tr>
                                <th>住院编号</th>
                                <th>病房号</th>
                                <th>住院费用</th>
                                <th>支付状态</th>
                                <th>是否有保险</th>
                                <th>住院状态</th>
                                <th>办理出院</th>
                            </tr>
                            </thead>
                            <volist name="list" id="vo">
                                <tbody>
                                <c:forEach items="${hospitalizationList}" var="hospitalization">
                                    <c:choose>
                                        <c:when test="${hospitalization.hospitalizationStatus=='admitted'}">
                                            <tr>
                                                <td><span class="date" style="font-size: larger">${hospitalization.hospitalizationId}</span></td>
                                                <td>${hospitalization.roomNumber}</td>
                                                <td><h3>${hospitalization.cost}</h3></td>
                                                <c:if test="${hospitalization.paymentStatus=='paid'}"><td style="color: #00aa00">已支付</td></c:if>
                                                <c:if test="${hospitalization.paymentStatus=='unpaid'}"><td style="color: red">待支付</td></c:if>
                                                <td><h3>${hospitalization.isInsured}</h3></td>
                                                <c:if test="${hospitalization.hospitalizationStatus=='admitted'}"><td style="color: #00aa00">已入院</td></c:if>
                                                <c:if test="${hospitalization.hospitalizationStatus=='discharged'}"><td style="color: #1a1e21">已出院</td></c:if>
                                                <c:if test="${hospitalization.hospitalizationStatus=='in_progress'}"><td style="color: #0c63e4">住院中</td></c:if>
                                                <td>
                                                    <a class="button bg-green-light" href="javascript:void(0)"
                                                       onclick="dischargedById(${hospitalization.hospitalizationId},${hospitalization.patientId})"><span class="icon-ambulance"></span> 快捷办理出院</a>
                                                </td>
                                            </tr>
                                        </c:when>
                                        <c:otherwise>
                                            <tr>
                                                <td><span class="date" style="font-size: larger">${hospitalization.hospitalizationId}</span></td>
                                                <td>${hospitalization.roomNumber}</td>
                                                <td><h3>${hospitalization.cost}</h3></td>
                                                <c:if test="${hospitalization.paymentStatus=='paid'}"><td style="color: #00aa00">已支付</td></c:if>
                                                <c:if test="${hospitalization.paymentStatus=='unpaid'}"><td style="color: red">待支付</td></c:if>
                                                <td><h3>${hospitalization.isInsured}</h3></td>
                                                <c:if test="${hospitalization.hospitalizationStatus=='admitted'}"><td style="color: #00aa00">已入院</td></c:if>
                                                <c:if test="${hospitalization.hospitalizationStatus=='discharged'}"><td style="color: #1a1e21">已出院</td></c:if>
                                                <c:if test="${hospitalization.hospitalizationStatus=='in_progress'}"><td style="color: #0c63e4">住院中</td></c:if>
                                                <td></td>
                                            </tr>
                                        </c:otherwise>
                                    </c:choose>

                                </c:forEach>
                                </tbody>
                        </table>
                    </div>
</div>
</div>
<%--</section>--%>
<!-- End Doctor Calendar Area -->

<!-- ========================= JS here ========================= -->
<script src="assets/js/bootstrap.min.js"></script>
<script src="assets/js/wow.min.js"></script>
<script src="assets/js/tiny-slider.js"></script>
<script src="assets/js/glightbox.min.js"></script>
<script src="assets/js/main.js"></script>
</body>

</html>