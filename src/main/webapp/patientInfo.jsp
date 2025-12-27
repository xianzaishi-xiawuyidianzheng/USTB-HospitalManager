<%--
  Created by IntelliJ IDEA.
  User: XinXin~
  Date: 2024/7/13
  Time: 22:07
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%--解决样式丢失--%>
<%
    String contextPath = request.getContextPath();
    String basePath = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort() + contextPath + "/";
%>
<!DOCTYPE html>
<html lang="zh-cn">
<base href="<%=basePath%>">
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=utf-8" />
    <meta http-equiv="X-UA-Compatible" content="IE=edge">
    <meta name="viewport" content="width=device-width, initial-scale=1.0, maximum-scale=1.0, user-scalable=no" />
    <meta name="renderer" content="webkit">
    <title>个人信息</title>
    <link rel="stylesheet" href="css/pintuer.css">
    <link rel="stylesheet" href="css/admin.css">
    <script src="js/jquery.js"></script>
    <script src="js/pintuer.js"></script>
    <script>
        function tip(){
            confirm("个人信息更改成功！")
        }
    </script>
</head>
<body>
<div class="panel admin-panel">
    <div class="panel-head" style="background-color: #e6f0e5"><strong><span class="icon-book"></span> 个人信息</strong></div>
    <div class="padding border-bottom">
        <form method="post" class="form-x" action="${pageContext.request.contextPath}/patient/getPatientInfo" enctype="multipart/form-data" style="background-color: #e4f0f0;">
            <div class="from-box form-group">
                <ul class="bread" sty1e="background-co1or: #e6f0e5"></ul>
                <div class="label">
                    <label>姓名</label>
                </div>
                <div class="field">
                    <input type="text" class="input" name="pname" value="${patient.pname}"/>
                    <input type="hidden" name="patientId" id="patientId" value="${patient.patientId}">
                    <div class="tips"></div>
                </div>
            </div>
            <div class="form-group" style="background-color: #e4f0f0;">
                <div class="label" >
                    <label>电话</label>
                </div>
                <div class="field">
                    <input type="text" class="input" name="phone" value="${patient.phone}"/>
                    <div class="tips"></div>
                </div>
            </div>
            <div class="form-group">
                <div class="label">
                    <label>身份证号</label>
                </div>
                <div class="field">
                    <input type="text" class="input" name="idCardNumber" value="${patient.idCardNumber}"/>
                </div>
            </div>
            <div class="form-group">
                <div class="label" >
                    <label>头像</label>
                </div>
                <div class="field">
                    <div class="logo margin-big-left fadein-top">
                        <h1><img src="${patient.avator}" class="radius-circle rotate-hover" height="80" alt="" /></h1>
                    </div>
                    <input type="file" id="url1" name="myfile" class="input" style="width:8.1%; float: bottom;" value="" data-toggle="hover" data-place="right" data-image=""/>
                    <input type="hidden" name="avatarDefault" value="${patient.avator}">
                </div>
            </div>
            <div class="form-group">
                <div class="label" >
                    <label>邮箱</label>
                </div>
                <div class="field">
                    <input type="text" class="input" name="email" value="${patient.email}"/>
                    <div class="tips"></div>
                </div>
            </div>
            <div class="form-group">
                <div class="label" >
                    <label>账户余额</label>
                </div>
                <div class="field">
                    <input type="text" class="input" name="balance" value="${patient.balance}" readonly/>
                    <div class="tips"></div>
                </div>
            </div>
            <div class="form-group">
                <div class="label">
                    <label></label>
                </div>
                <div class="field">
                    <button class="button bg-main icon-check-square-o" type="submit" onclick="tip()"> 确认修改</button>
                </div>
            </div>
            <ul class="bread" sty1e="background-co1or: #e6f0e5"></ul>
        </form>
    </div>
</div>
</body></html>
