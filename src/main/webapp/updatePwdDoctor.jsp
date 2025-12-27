<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%--解决样式丢失--%>
<%
    String contextPath = request.getContextPath();
    String basePath = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort() + contextPath + "/";
%>
<base href="<%=basePath%>">
<html lang="zh-cn">
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=utf-8" />
    <meta http-equiv="X-UA-Compatible" content="IE=edge">
    <meta name="viewport" content="width=device-width, initial-scale=1.0, maximum-scale=1.0, user-scalable=no" />
    <meta name="renderer" content="webkit">
    <title></title>
    <link rel="stylesheet" href="css/pintuer.css">
    <link rel="stylesheet" href="css/admin.css">
    <script src="js/jquery.js"></script>
    <script src="js/pintuer.js"></script>
    <script>
        function verifympass(jobnum,mpass){
            //创建对象
            var xhttp;
            if(window.XMLHttpRequest){
                xhttp = new XMLHttpRequest();
            }else{
                xhttp = new ActiveXObject("Microsoft.XMLHTTP");
            }
            //建立连接
            xhttp.open("GET","${pageContext.request.contextPath}/doctor/verifypwd?jobnum="+jobnum+"&mpass="+mpass);
            //发送请求
            xhttp.send();
            //获取响应
            xhttp.onreadystatechange = function(){
                if(this.readyState == 4 && this.status == 200){
                    if(this.responseText == "true"){//原密码正确

                    }else{//原密码错误
                        alert("原密码错误！请重新输入")
                        document.getElementById("mpass").value="";
                    }
                }
            }
            xhttp=null;
        }
        function successTip(){
            alert("修改成功！")
        }
    </script>
</head>
<body>
<div class="panel admin-panel">
    <div class="panel-head" style="background-color: #E3F4FD"><strong><span class="icon-key"></span> 修改账户密码</strong></div>
    <div class="body-content" style="background-color: #F8FCFE">
        <form method="post" class="form-x" action="${pageContext.request.contextPath}/doctor/updatepwd">
            <div class="form-group">
                <div class="label">
                    <label >用户名：</label>
                </div>
                <div class="field">
                    <label style="line-height:33px;">
                        ${doctor.name}
                    </label>
                </div>
                <input type="hidden" name="jobnum" value="${doctor.jobNumber}">
            </div>
            <div class="form-group">
                <div class="label">
                    <label >原始密码：</label>
                </div>
                <div class="field">
                    <input type="password" class="input w50" id="mpass" name="mpass" size="50" placeholder="请输入原始密码" data-validate="required:请输入原始密码" onblur="verifympass(${doctor.jobNumber},this.value)"/>
                </div>
            </div>
            <div class="form-group">
                <div class="label">
                    <label >新密码：</label>
                </div>
                <div class="field">
                    <input type="password" class="input w50" name="newpass" size="50" placeholder="请输入新密码" data-validate="required:请输入新密码,length#>=5:新密码不能小于5位" />
                </div>
            </div>
            <div class="form-group">
                <div class="label">
                    <label >确认新密码：</label>
                </div>
                <div class="field">
                    <input type="password" class="input w50" name="renewpass" size="50" placeholder="请再次输入新密码" data-validate="required:请再次输入新密码,repeat#newpass:两次输入的密码不一致" />
                </div>
            </div>

            <div class="form-group">
                <div class="label">
                    <label></label>
                </div>
                <div class="field">
                    <button class="button bg-main icon-check-square-o" type="submit" onclick="successTip()"> 提交</button>
                </div>
            </div>
        </form>
    </div>
</div>
</body></html>