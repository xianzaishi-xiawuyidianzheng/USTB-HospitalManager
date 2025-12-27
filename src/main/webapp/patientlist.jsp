<%--
  Created by IntelliJ IDEA.
  User: 26424
  Date: 2024/7/8
  Time: 16:13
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
    <meta http-equiv="Content-Type" content="text/html; charset=utf-8"/>
    <meta http-equiv="X-UA-Compatible" content="IE=edge">
    <meta name="viewport" content="width=device-width, initial-scale=1.0, maximum-scale=1.0, user-scalable=no"/>
    <meta name="renderer" content="webkit">
    <title></title>
    <link rel="stylesheet" href="css/pintuer.css">
    <link rel="stylesheet" href="css/admin.css">
    <script src="js/jquery.js"></script>
    <script src="js/pintuer.js"></script>
    <script>
        function getPatientListByDate(date){
            window.location.href="${pageContext.request.contextPath}/doctor/getpatientlist?date="+date+"&did="+"${doctor.doctorId}";
        }
        function getPage(page){
            var date = "${curDate}"
            window.location.href="${pageContext.request.contextPath}/doctor/getpatientlist?date="+date+"&did="+"${doctor.doctorId}"+"&page="+page;
        }
        function updateAppointment(aid){
            if(confirm("是否确认已完成？")){
                window.location.href="${pageContext.request.contextPath}/doctor/updateappointment?aid="+aid+"&did="+${doctor.doctorId};
            }
        }
    </script>
</head>
<body>
<form method="post" action="" id="listform">
    <div class="panel admin-panel" >
        <div class="panel-head" style="background-color: #E3F4FD"><strong class="icon-reorder"> <font size="3">待诊列表</font> </strong> <a href=""
                                                                                   style="float:right; display:none;"></a>
        </div>
        <div class="padding border-bottom" style="background-color: #F8FCFE">
            <ul class="search" style="padding-left:10px;">
                <li>日期选择</li>
                <c:forEach items="${nextFiveDays}" var="date">
                    <li><input type="button" name="date" class="button border-main icon-plus-square-o" value="${date}" onclick="getPatientListByDate('${date}')" ></li>
                </c:forEach>
                <li><a class="button border-main icon-plus-square-o" href="${pageContext.request.contextPath}/addNumber.jsp"> 临时加号 </a></li>
            </ul>
        </div>
        <table class="table table-hover text-center" style="background-color: #F8FCFE">
            <tr>
                <th width="100" style="text-align:left; padding-left:20px;">患者姓名</th>
                <th width="100" style="text-align:left; padding-left:20px;">患者手机号</th>
                <th width="100" style="text-align:left; padding-left:20px;">患者身份证号</th>
                <th width="10%">预约时间</th>
                <th width="310">操作</th>
            </tr>
            <volist name="list" id="vo">
                <c:forEach items="${pageInfo.list}" var="ap">
                    <tr>
                        <td width="100" style="text-align:left; padding-left:20px;">${ap.patient.pname}</td>
                        <td width="100" style="text-align:left; padding-left:20px;">${ap.patient.phone}</td>
                        <td width="100" style="text-align:left; padding-left:20px;">${ap.patient.idCardNumber}</td>
                        <td width="10%">${ap.appointmentTime}</td>
                        <td>
                            <div class="button-group">
                                <a class="button border-main" href="${pageContext.request.contextPath}/addPrescription.jsp?name=${ap.patient.pname}&cardnumber=${ap.patient.idCardNumber}&pid=${ap.patient.patientId}">
                                    <span class="icon-edit"></span> 开处方</a>
                                <a class="button border-main" href="${pageContext.request.contextPath}/addHospitalization.jsp?name=${ap.patient.pname}&cardnumber=${ap.patient.idCardNumber}&pid=${ap.patient.patientId}"><span
                                    class="icon-edit"></span> 申请住院</a>
                                <a class="button border-main" href="javascript:void(0)" onclick="updateAppointment(${ap.appointmentId})"><span
                                    class="icon-edit"></span> 已完成</a> </div>
                        </td>
                    </tr>
                </c:forEach>
                <tr>
                    <td colspan="5">
                        <div class="pagelist">
                            <span class="current">总记录数：${pageInfo.total}</span>
                            <a href="javascript:void(0)" onclick="getPage(${pageInfo.prePage})">上一页</a>
                            <c:forEach items="${pageInfo.navigatepageNums}" var="num">
                                <c:choose>
                                    <c:when test="${num == pageInfo.pageNum}">
                                        <span class="current">${num}</span>
                                    </c:when>
                                    <c:otherwise>
                                        <a href="javascript:void(0)" onclick="getPage(${num})">${num}</a>
                                    </c:otherwise>
                                </c:choose>
                            </c:forEach>
                            <a href="javascript:void(0)" onclick="getPage(${pageInfo.nextPage})">下一页</a>
                            <a href="javascript:void(0)" onclick="getPage(${pageInfo.pages})">尾页</a>
                        </div>
                    </td>
                </tr>
            </volist>
        </table>
    </div>
</form>
<script type="text/javascript">

    //搜索
    function changesearch() {

    }

    //单个删除
    function del(id, mid, iscid) {
        if (confirm("您确定要删除吗?")) {

        }
    }

    //全选
    $("#checkall").click(function () {
        $("input[name='id[]']").each(function () {
            if (this.checked) {
                this.checked = false;
            } else {
                this.checked = true;
            }
        });
    })

    //批量删除
    function DelSelect() {
        var Checkbox = false;
        $("input[name='id[]']").each(function () {
            if (this.checked == true) {
                Checkbox = true;
            }
        });
        if (Checkbox) {
            var t = confirm("您确认要删除选中的内容吗？");
            if (t == false) return false;
            $("#listform").submit();
        } else {
            alert("请选择您要删除的内容!");
            return false;
        }
    }

    //批量排序
    function sorts() {
        var Checkbox = false;
        $("input[name='id[]']").each(function () {
            if (this.checked == true) {
                Checkbox = true;
            }
        });
        if (Checkbox) {

            $("#listform").submit();
        } else {
            alert("请选择要操作的内容!");
            return false;
        }
    }


    //批量首页显示
    function changeishome(o) {
        var Checkbox = false;
        $("input[name='id[]']").each(function () {
            if (this.checked == true) {
                Checkbox = true;
            }
        });
        if (Checkbox) {

            $("#listform").submit();
        } else {
            alert("请选择要操作的内容!");

            return false;
        }
    }

    //批量推荐
    function changeisvouch(o) {
        var Checkbox = false;
        $("input[name='id[]']").each(function () {
            if (this.checked == true) {
                Checkbox = true;
            }
        });
        if (Checkbox) {


            $("#listform").submit();
        } else {
            alert("请选择要操作的内容!");

            return false;
        }
    }

    //批量置顶
    function changeistop(o) {
        var Checkbox = false;
        $("input[name='id[]']").each(function () {
            if (this.checked == true) {
                Checkbox = true;
            }
        });
        if (Checkbox) {

            $("#listform").submit();
        } else {
            alert("请选择要操作的内容!");

            return false;
        }
    }


    //批量移动
    function changecate(o) {
        var Checkbox = false;
        $("input[name='id[]']").each(function () {
            if (this.checked == true) {
                Checkbox = true;
            }
        });
        if (Checkbox) {

            $("#listform").submit();
        } else {
            alert("请选择要操作的内容!");

            return false;
        }
    }

    //批量复制
    function changecopy(o) {
        var Checkbox = false;
        $("input[name='id[]']").each(function () {
            if (this.checked == true) {
                Checkbox = true;
            }
        });
        if (Checkbox) {
            var i = 0;
            $("input[name='id[]']").each(function () {
                if (this.checked == true) {
                    i++;
                }
            });
            if (i > 1) {
                alert("只能选择一条信息!");
                $(o).find("option:first").prop("selected", "selected");
            } else {

                $("#listform").submit();
            }
        } else {
            alert("请选择要复制的内容!");
            $(o).find("option:first").prop("selected", "selected");
            return false;
        }
    }

</script>
</body>
</html>