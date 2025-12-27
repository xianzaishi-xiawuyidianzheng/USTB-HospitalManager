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
        //提交表单的事件
        function submitFormData() {
            //获取表单对象
            $("#listform").submit();
        }

        function getPage(page) {
            //设置当前页到查询表单中
            $("#page").val(page);
            $("#listform").submit();
        }

        function getHospitalization(date,pid){
            //创建对象
            var xhttp;
            if(window.XMLHttpRequest){
                xhttp = new XMLHttpRequest();
            }else{
                xhttp = new ActiveXObject("Microsoft.XMLHTTP");
            }
            //建立连接
            xhttp.open("GET","${pageContext.request.contextPath}/doctor/verifyhospitalization?pid="+pid);
            //发送请求
            xhttp.send();
            //获取响应
            xhttp.onreadystatechange = function(){
                if(this.readyState == 4 && this.status == 200){
                    if(this.responseText == "no"){//原密码正确
                        alert("无住院信息！")
                    }else{//原密码错误
                        window.location.href="${pageContext.request.contextPath}/doctor/gethospitalization?date="+date+"&pid="+pid;
                    }
                }
            }
        }
    </script>
</head>
<body>
<div class="panel admin-panel">

    <div class="panel-head" style="background-color: #E3F4FD"><strong class="icon-reorder"><font size="3">就诊记录</font> </strong> <a href=""
                                                                                                                                       style="float:right; display:none;">添加字段</a>
    </div>
    <form method="post" action="${pageContext.request.contextPath}/doctor/getappointmenthistory" id="listform">
        <div class="padding border-bottom" style="background-color: #F8FCFE">
            <ul class="search" style="padding-left:10px;">
                <li>搜索：</li>
                <if condition="$iscid eq 1">
                    <li>
                        <%--设置用户请求的当前页--%>
                        <input type="hidden" name="page" id="page" value="1">
                        <select name="date" class="input" style="width:200px; line-height:17px;"
                                onchange="changesearch()">
                            <c:forEach items="${lastTenDays}" var="day">
                                <option value="${day}" >${day}</option>
                            </c:forEach>
                        </select>
                    </li>
                    <li>
                        <select name="time" class="input" style="width:200px; line-height:17px;">
                            <option value="上午">上午</option>
                            <option value="下午">下午</option>
                        </select>
                    </li>
                </if>
                <li>
                    <input type="text" placeholder="输入患者姓名" value="" name="pname" class="input" style="width:150px; line-height:17px;display:inline-block"/>
                    <input type="hidden" name="did" value="${doctor.doctorId}">
                    <a href="javascript:void(0)" class="button border-main icon-search" onclick="submitFormData()">
                        搜索</a>
                </li>
            </ul>
        </div>
    </form>
    <table class="table table-hover text-center" style="background-color: #F8FCFE">
        <tr>
            <th width="100" style="text-align:left; padding-left:20px;">患者姓名</th>
            <th width="100" style="text-align:left; padding-left:20px;">患者手机号</th>
            <th width="100" style="text-align:left; padding-left:20px;">患者身份证号</th>
            <th width="10%">就诊时间</th>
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
                        <div class="button-group"><a class="button border-main" href="${pageContext.request.contextPath}/doctor/getprescription?date=${ap.appointmentDate}&pid=${ap.patient.patientId}&did=${doctor.doctorId}"><span
                                class="icon-edit"></span> 查看病历</a> <a class="button border-main" href="javascript:void(0)" onclick="getHospitalization('${ap.appointmentDate}',${ap.patient.patientId})"><span
                                class="icon-edit"></span> 住院信息</a>  </div>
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
        // 获取所有checkbox
        var checkboxes = document.getElementsByName('id');
        var checkAllChecked = this.checked;
        // 遍历所有checkbox
        for (var i = 0; i < checkboxes.length; i++) {
            // 根据#checkall的状态设置其他checkbox
            checkboxes[i].checked = checkAllChecked;
        }
    })


    //批量删除
    function DelSelect() {
        // 获取所有checkbox
        var checkboxes = document.getElementsByName('id');
        // 遍历所有checkbox
        for (var i = 0; i < checkboxes.length; i++) {
            if (checkboxes[i].checked) {
                deleteById(checkboxes[i].value); //挨个删除
            }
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
