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
    <meta http-equiv="Content-Type" content="text/html; charset=utf-8"/>
    <meta http-equiv="X-UA-Compatible" content="IE=edge">
    <meta name="viewport" content="width=device-width, initial-scale=1.0, maximum-scale=1.0, user-scalable=no"/>
    <meta name="renderer" content="webkit">
    <title></title>
    <link rel="stylesheet" href="css/pintuer.css">
    <link rel="stylesheet" href="css/admin.css">
    <script src="js/jquery.js"></script>
    <script src="js/pintuer.js"></script>
</head>
<body>
<div class="panel admin-panel">
    <div class="panel-head" id="add" style="background-color: #E3F4FD"><strong><span class="icon-pencil-square-o"></span>住院申请</strong></div>
    <div class="body-content" style="background-color: #F8FCFE">
        <form method="post" class="form-x" action="${pageContext.request.contextPath}/doctor/addhospitalization">
            <div class="form-group">
                <div class="label">
                    <label>办理日期：</label>
                </div>
                <div class="field">
                    <input type="text" class="input w50" value="${date}" name="date" readonly/>
                    <div class="tips"></div>
                </div>
            </div>
            <div class="form-group">
                <div class="label">
                    <label>主治医生:</label>
                </div>
                <div class="field">
                    <input type="text" class="input w50" value="${doctor.name}" name="dname" readonly/>
                    <div class="tips"></div>
                </div>
            </div>
            <div class="form-group">
                <div class="label">
                    <label>患者姓名:</label>
                </div>
                <div class="field">
                    <input type="text" class="input w50" value="${patient.pname}" name="pname"
                           data-validate="required:请输入患者姓名" readonly/>
                    <div class="tips"></div>
                </div>
            </div>
            <div class="form-group">
                <div class="label">
                    <label>患者身份证号:</label>
                </div>
                <div class="field">
                    <input type="text" class="input w50" value="${patient.idCardNumber}" name="cardnumber"
                           data-validate="required:请输入患者身份证号" readonly/>
                    <div class="tips"></div>
                </div>
            </div>
            <div class="form-group">
                <div class="label">
                    <label>房号:</label>
                </div>
                <div class="field">
                    <input type="text" class="input w50" name="roomnumber" value="${hospitalization.roomNumber}" readonly>
                    <div class="tips"></div>
                </div>
            </div>
            <div class="form-group">
                <div class="label">
                    <label>费用：</label>
                </div>
                <div class="field">
                    <input type="text" class="input w50" name="cost" value="${hospitalization.cost}" readonly>
                    <div class="tips"></div>
                </div>
            </div>
            <div class="form-group">
                <div class="label">
                    <label>是否有医保:</label>
                </div>
                <div class="field">
                    <input type="text" class="input w50" name="isinsured" value="${hospitalization.isInsured}" readonly>
                    <div class="tips"></div>
                </div>
            </div>
            <div class="form-group">
                <div class="label">
                    <label>支付状态</label>
                </div>
                <div class="field">
                <input type="text" class="input w50" name="cost" value="${hospitalization.paymentStatus}" readonly>
                </div>
            </div>
            <div class="form-group">
                <div class="label">
                    <label>住院状态</label>
                </div>
                <div class="field">
                    <input type="text" class="input w50" name="cost" value="${hospitalization.hospitalizationStatus}" readonly>
                    <div class="tips"></div>
                </div>
            </div>
            <div class="form-group">
                <div class="label">
                    <label></label>
                </div>
                <div class="field">
                    <a class="button bg-main icon-check-square-o" type="submit" href="${pageContext.request.contextPath}/doctor/getappointmenthistory?did=${doctor.doctorId}"> 返回
                    </a>
                </div>
            </div>
        </form>
    </div>
</div>

</body>
</html>
