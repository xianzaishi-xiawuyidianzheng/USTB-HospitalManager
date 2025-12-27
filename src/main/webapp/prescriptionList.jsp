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

        function deleteById(id) {
            if (confirm("确定要删除吗")) {
                window.location.href = "${pageContext.request.contextPath}/consultation/deleteById?id=" + id;
            }
        }
    </script>
</head>
<body>
<div class="panel admin-panel">

    <div class="panel-head"><strong class="icon-reorder"><font size="4">就诊查询</font> </strong> <a href=""
                                                                                                 style="float:right; display:none;">添加字段</a>
    </div>
    <form method="post" action="${pageContext.request.contextPath}/prescription/getPrescriptionList" id="listform">
        <div class="padding border-bottom">
            <ul class="search" style="padding-left:10px;">
                <li>搜索：</li>
                <if condition="$iscid eq 1">
                    <li>
                        <select name="ptid" class="input" style="width:200px; line-height:17px;"
                                onchange="changesearch()">
                            <option value="-1">选择科室</option>
                            <c:forEach items="${dlistLevelt}" var="d">
                                <option value="${d.departmentId}" ${prescriptionQuery.ptid == d.departmentId?"selected":""}>${d.departmentName}</option>
                            </c:forEach>
                        </select>
                    </li>
                </if>
                <li>
                    <%--设置用户请求的当前页--%>
                    <input type="hidden" name="page" id="page" value="1">
                    <input type="text" placeholder="输入医生编号" value="${prescriptionQuery.did}" name="did"
                           class="input"
                           style="width:150px; line-height:17px;display:inline-block"/>
                    <input type="text" placeholder="输入患者编号" value="${prescriptionQuery.pid}" name="pid"
                           class="input"
                           style="width:150px; line-height:17px;display:inline-block"/>
                    <input type="text" placeholder="输入就诊日期" value="${prescriptionQuery.date}" name="date"
                               class="input"
                               style="width:150px; line-height:17px;display:inline-block"/>

                    <a href="javascript:void(0)" class="button border-main icon-search" onclick="submitFormData()">
                        搜索</a>
                </li>
            </ul>
        </div>
    </form>
    <table class="table table-hover text-center">
        <tr>
            <td style="text-align:left; padding:19px 0;padding-left:20px;"><input type="checkbox" id="checkall"/>
                全选 </td>
            <td colspan="13" style="text-align:left;padding-left:20px;"><a href="javascript:void(0)" class="button border-red icon-trash-o" style="padding:5px 15px;" onclick="DelSelect()"> 删除</a>
            </td>
        </tr>
        <tr>
            <th width="70" style="text-align:left; padding-left:20px;"></th>
            <th width="10%">就诊科室</th>
            <th width="7%">病人编号</th>
            <th width="10%">病人姓名</th>
            <th width="7%">医生编号</th>
            <th width="10%">医生姓名</th>
            <th width="10%">就诊日期</th>
            <th width="10%">就诊时间</th>
            <th width="10%">病情</th>
            <th width="10%">药方</th>
            <th width="10%">建议</th>
            <th width="10%">花费</th>
            <th width="12%">操作</th>
        </tr>
        <volist name="list" id="vo">
            <c:forEach items="${pageInfo.list}" var="doc">
                <tr>
                    <td style="text-align:left; padding-left:20px;"><input type="checkbox" name="id" value="${doc.prescriptionId}"/>选择</td>
                    <td>${doc.doctors.department.departmentName}</td>
                    <td>${doc.patientId}</td>
                    <td>${doc.patients.pname}</td>
                    <td>${doc.doctorId}</td>
                    <td>${doc.doctors.name}</td>
                    <td>${doc.treatmentDate}</td>

                    <td>${doc.treatmentDescription}</td>
                    <td>${doc.treatmentPlan}</td>
                    <td>${doc.treatmentAdvice}</td>
                    <td>${doc.cost}</td>
                    <td>
                        <div class="button-group"><a class="button border-red"
                                                                      href="javascript:void(0)"
                                                                      onclick="deleteById(${doc.prescriptionId})"><span
                                class="icon-trash-o"></span> 删除</a></div>
                    </td>
                </tr>
            </c:forEach>
            <tr>
                <td colspan="13">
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