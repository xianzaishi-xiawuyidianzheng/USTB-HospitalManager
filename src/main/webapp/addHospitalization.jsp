<%--
  Created by IntelliJ IDEA.
  User: 26424
  Date: 2024/7/9
  Time: 11:14
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="zh-cn">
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
        $(document).ready(function () {
            function setCurrentDate() {
                var date = new Date();
                var year = date.getFullYear();
                var month = date.getMonth() + 1;
                var day = date.getDate();

                month = month < 10 ? '0' + month : month;
                day = day < 10 ? '0' + day : day;

                var formattedDate = year + '-' + month + '-' + day;
                $('[name="date"]').val(formattedDate);
            }

            function setCurrentTime() {
                var date = new Date();
                var hours = date.getHours();
                var minutes = date.getMinutes();

                hours = hours < 10 ? '0' + hours : hours;
                minutes = minutes < 10 ? '0' + minutes : minutes;

                var formattedTime = hours + ':' + minutes;
                $('[name="time"]').val(formattedTime);
            }

            setCurrentTime();
            setCurrentDate();
        });

        function successTip() {
            alert("操作成功！")
        }
    </script>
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
                    <input type="text" class="input w50" value="" name="date" readonly/>
                    <div class="tips"></div>
                </div>
            </div>
            <div class="form-group">
                <div class="label">
                    <label>办理时间:</label>
                </div>
                <div class="field">
                    <input type="text" class="input w50" value="" name="time" readonly/>
                    <input type="hidden" value="${param.pid}" name="pid">
                    <input type="hidden" value="${doctor.doctorId}" name="did">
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
                    <input type="text" class="input w50" value="${param.name}" name="pname"
                           data-validate="required:请输入患者姓名"/>
                    <div class="tips"></div>
                </div>
            </div>
            <div class="form-group">
                <div class="label">
                    <label>患者身份证号:</label>
                </div>
                <div class="field">
                    <input type="text" class="input w50" value="${param.cardnumber}" name="cardnumber"
                           data-validate="required:请输入患者身份证号"/>
                    <div class="tips"></div>
                </div>
            </div>
            <div class="form-group">
                <div class="label">
                    <label>房号:</label>
                </div>
                <div class="field">
                    <input type="text" class="input w50" name="roomnumber">
                    <div class="tips"></div>
                </div>
            </div>
            <div class="form-group">
                <div class="label">
                    <label>费用：</label>
                </div>
                <div class="field">
                    <input type="number" class="input w50" name="cost" >
                    <div class="tips"></div>
                </div>
            </div>
            <div class="form-group">
                <div class="label">
                    <label>是否有医保:</label>
                </div>
                <div class="field">
                    <select name="isinsured" class="input" style="width:200px; line-height:17px;" onchange="changesearch()">
                        <option value="0" selected>是</option>
                        <option value="1">否</option>
                    </select>
                    <div class="tips"></div>
                </div>
            </div>
            <div class="form-group">
                <div class="label">
                    <label>支付状态</label>
                </div>
                <div class="field">
                    <select name="paymentstatus" class="input" style="width:200px; line-height:17px;" onchange="changesearch()">
                        <option value="unpaid" selected>未支付</option>
                        <option value="partially_paid">部分支付</option>
                        <option value="paid">已支付</option>
                    </select>
                    <div class="tips"></div>
                </div>
            </div>
            <div class="form-group">
                <div class="label">
                    <label>住院状态</label>
                </div>
                <div class="field">
                    <select name="hosstatus" class="input" style="width:200px; line-height:17px;" onchange="changesearch()">
                        <option value="admitted" selected>已入院</option>
                        <option value="in_progress" >住院中</option>
                        <option value="discharged">已出院</option>
                    </select>
                    <div class="tips"></div>
                </div>
            </div>
            <div class="form-group">
                <div class="label">
                    <label></label>
                </div>
                <div class="field">
                    <button class="button bg-main icon-check-square-o" type="submit" onclick="successTip()"> 提交
                    </button>
                </div>
            </div>
        </form>
    </div>
</div>

</body>
</html>
