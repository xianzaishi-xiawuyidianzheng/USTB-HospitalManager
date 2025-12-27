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
            alert("修改成功！");
        }
    </script>
</head>
<body>
<div class="panel admin-panel">
    <div class="panel-head" style="background-color: #E3F4FD"><strong><span class="icon-pencil-square-o"></span> 个人信息</strong></div>
    <div class="body-content" style="background-color: #F8FCFE">
        <!-- 注意：enctype="multipart/form-data" 是必须的 -->
        <form method="post" class="form-x" action="${pageContext.request.contextPath}/doctor/update" enctype="multipart/form-data">
            <div class="form-group">
                <div class="label">
                    <label>工号</label>
                </div>
                <div class="field">
                    <input type="text" class="input" name="jobNumber" value="${doctor.jobNumber}" readonly/>
                </div>
            </div>
            <div class="form-group">
                <div class="label">
                    <label>姓名</label>
                </div>
                <div class="field">
                    <input type="text" class="input" name="name" value="${doctor.name}" />
                </div>
            </div>
            <div class="form-group">
                <div class="label">
                    <label>头像</label>
                </div>
                <div class="field">
                    <div class="doctor-image">
                        <img src="${pageContext.request.contextPath}/${doctor.avatar}" alt="${doctor.name}" width="80px">
                    </div>
                    <br>
                    <!-- 文件上传控件 -->
                    <input type="file" id="url1" name="file" class="input tips" style="width:25%; float:left;" data-toggle="hover" data-place="right" data-image="" />
                    <!-- 默认头像路径作为备份 -->
                    <input type="hidden" name="avatarDefault" value="${doctor.avatar}">

                </div>
            </div>
            <div class="form-group">
                <div class="label">
                    <label>手机号</label>
                </div>
                <div class="field">
                    <input type="text" class="input" name="phone" value="${doctor.phone}" />
                </div>
            </div>
            <div class="form-group" style="display:none">
                <div class="label">
                    <label>Email</label>
                </div>
                <div class="field">
                    <input type="text" class="input" name="email" value="${doctor.email}" />
                </div>
            </div>
            <div class="form-group">
                <div class="label">
                    <label>挂号费</label>
                </div>
                <div class="field">
                    <input type="number" class="input" name="fee" value="${doctor.registrationFee}" />
                </div>
            </div>
            <div class="form-group">
                <div class="label">
                    <label>职称</label>
                </div>
                <div class="field">
                    <select name="pid" class="input" style="width:200px; line-height:17px;">
                        <option value="-1">选择职称</option>
                        <c:forEach items="${ptlist}" var="pt">
                            <option value="${pt.id}" ${doctor.professionalTitleId == pt.id ? "selected" : ""}>
                                    ${pt.titleName}
                            </option>
                        </c:forEach>
                    </select>
                </div>
            </div>
            <div class="form-group">
                <div class="label">
                    <label>入职日期</label>
                </div>
                <div class="field">
                    <input type="date" class="input" name="entryDate" value="${doctor.entryDate}" />
                </div>
            </div>
            <div class="form-group">
                <div class="label">
                    <label>个人简介</label>
                </div>
                <div class="field">
                    <textarea class="input" name="intro" style="height:80px">${doctor.introduction}</textarea>
                </div>
            </div>
            <div class="form-group">
                <div class="label">
                    <label></label>
                </div>
                <div class="field">
                    <button class="button bg-main icon-check-square-o" type="submit" onclick="tip()"> 保存</button>
                </div>
            </div>
        </form>
    </div>
</div>
</body>
</html>