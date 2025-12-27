<%--
  Created by IntelliJ IDEA.
  User: 王周
  Date: 2024/7/14
  Time: 17:51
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
        var currentDepartmentId;
        function getId(id){
            currentDepartmentId=id;
            window.location.href="${pageContext.request.contextPath}/schedule/GetScheduleList?id=" +currentDepartmentId;
        }


        function getChildList(pid) {

            $.getJSON("${pageContext.request.contextPath}/depart/getChildDepartList?pid=" + pid, function (data) {
                var trstr = "<li id='trchild_" + pid + "'><table class=\"table table-hover text-center\">";
                $.each(data, function (i, item) {//i表示位置索引，item表示当前对象
                    trstr += "<tr><td onclick='getId(" + item.departmentId + ")' style='cursor: pointer'> *  " + item.departmentName;
                })
                trstr += "</table></li>";

                var childid = $("#trchild_" + pid).attr("id");//undefined 表示没有展示二级菜单
                var geid = "trchild_" + pid;
                if (childid == geid) {//移除二级菜单
                    $("#trchild_" + pid).remove();
                } else {
                    $("#tr_" + pid).after(trstr);
                }
            });

        }

        function deleteById(id) {
            //提示
            if (confirm("是否确认要删除？")) {
                window.location.href="${pageContext.request.contextPath}/schedule/deleteScheduleById?id="+id;
            }
        }
    </script>
</head>
<body>
<div class="leftnav" style="position: fixed; top: 0; left: 0; background-color:#FFFFFF">
    <div class="leftnav-title" style="background-color:#A3D9F8"><strong><span class="icon-list"></span>菜单列表</strong></div>
    <h2><span class="icon-user"></span>医院管理</h2>
    <ul style="display:block">
        <c:forEach items="${sessionScope.dlist}" var="dep">
            <c:choose>
                <c:when test="${dep.hasChild}">
                    <li id="tr_${dep.departmentId}" onclick="getChildList(${dep.departmentId})"style="cursor: pointer">
                        <a target="right"><span class="icon-caret-right"></span>${dep.departmentName}</a>
                    </li>
                </c:when>
                <c:otherwise>
                    <li id="tr_${dep.departmentId}" >
                        <a target="right"><span class="icon-caret-right"></span>${dep.departmentName}</a>
                    </li>
                </c:otherwise>
            </c:choose>
        </c:forEach>
    </ul>
</div>
<form method="post" action="" id="listform" style="margin-left: 200px;">
    <div class="panel admin-panel">
        <div class="panel-head"><strong class="icon-reorder"> <font size="3">排班列表</font></strong>
            <a href="" style="float:right; display:none;">添加字段</a>
        </div>
        <div class="padding border-bottom">
            <ul class="search" style="padding-left:10px;">
                <li><a class="button border-main icon-plus-square-o" href="addSchedule.jsp?id=0"> 添加排班</a></li>
            </ul>
        </div>
        <table class="table table-hover text-center">
            <tr>
                <th width="100" style="text-align:left; padding-left:20px;"><font size="3">编号</font></th>
                <th><font size="3">医生姓名</font></th>
                <th><font size="3">科室日期</font></th>
                <th><font size="3">科室时间</font></th>
                <th><font size="3">科室人数</font></th>
                <th width="310"><font size="3">操作</font></th>
            </tr>
            <volist name="list" id="vo">
                <c:forEach items="${pageInfo.list}" var="schedule">
                <tr id="tr_${schedule.scheduleId}">
                    <td><font face="SimHei,arial,SimSun,KaiTi" size="3" >${schedule.scheduleId}</font></td>
                    <td><font face="SimHei,arial,SimSun,KaiTi" size="3" >${schedule.doctors.name}</font></td>
                    <td><font face="SimHei,arial,SimSun,KaiTi" size="3" >${schedule.date}</font></td>
                    <td><font face="SimHei,arial,SimSun,KaiTi" size="3" >${schedule.shiftTime}</font></td>
                    <td><font face="SimHei,arial,SimSun,KaiTi" size="3" >${schedule.visitCount}</font></td>
                    <td>
                        <div class="button-group">
                            <a class="button border-red" href="javascript:void(0)"
                               onclick="deleteById(${schedule.scheduleId})"><span class="icon-trash-o"></span> 删除</a>
                        </div>
                    </td>
                </tr>
                </c:forEach>
                <tr>
                    <td colspan="8">
                        <div class="pagelist">
                            <span class="current">总记录数：${pageInfo.total}</span>
                            <a href="${pageContext.request.contextPath}/schedule/GetScheduleList?page=${pageInfo.prePage}">上一页</a>
                            <c:forEach items="${pageInfo.navigatepageNums}" var="num">
                                <c:choose>
                                    <c:when test="${num == pageInfo.pageNum}">
                                        <span class="current">${num}</span>
                                    </c:when>
                                    <c:otherwise>
                                        <a href="${pageContext.request.contextPath}/schedule/GetScheduleList?page=${num}">${num}</a>
                                    </c:otherwise>
                                </c:choose>
                            </c:forEach>
                            <a href="${pageContext.request.contextPath}/schedule/GetScheduleList?page=${pageInfo.nextPage}">下一页</a>
                            <a href="${pageContext.request.contextPath}/schedule/GetScheduleList?page=${pageInfo.pages}">尾页</a>
                        </div>
                    </td>
                </tr>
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