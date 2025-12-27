<%--
  Created by IntelliJ IDEA.
  User: Chandery
  Date: 2024/7/17
  Time: 15:04
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%
    String contextPath = request.getContextPath();
    String basePath = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort() + contextPath + "/";
%>
<!DOCTYPE html>
<html lang="zh-cn">
<base href="<%=basePath%>">
<head>
    <meta charset="utf-8" />
    <meta http-equiv="x-ua-compatible" content="ie=edge" />
    <title>Appointment - MediGrids Medical & Hospital HTML Template.</title>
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
</head>

<body>

<!-- Start Appointment Area -->
<section class="appointment page section">
    <div class="container">
        <div class="row">
            <div class="col-lg-8 offset-lg-2 col-md-12 col-12">
                <!-- Appointment Form -->
                <div class="appointment-form">
                    <div class="row">
                        <div class="col-12">
                            <div class="appointment-title">
                                <h2>预约</h2>
                            </div>
                        </div>
                    </div>
                    <form action="${pageContext.request.contextPath}/patient/appointment" method="post" id="Form" onsubmit="return checkFormData()">
                        <div class="row">
                            <div class="col-lg-6 col-md-6 col-12 p-0">
                                <div class="appointment-input">
                                    <label for="name"><i class="lni lni-user"></i></label>
                                    <input type="text" name="name" id="name" placeholder="姓名">
                                </div>
                            </div>
                            <div class="col-lg-6 col-md-6 col-12 p-0">
                                <div class="appointment-input">
                                    <label for="phone"><i class="lni lni-phone-set"></i></label>
                                    <input type="text" name="phone" id="phone" placeholder="电话号">
                                </div>
                            </div>
                            <div class="col-lg-6 col-md-6 col-12 p-0">
                                <div class="appointment-input">
                                    <label for="department"><i class="lni lni-notepad"></i></label>
                                    <select name="department" id="department">
                                        <option value="none" selected disabled>科室</option>
                                        <c:forEach items="${departList}" var="depart">
                                            <option value="${depart.departmentId}">${depart.departmentName}</option>
                                        </c:forEach>
                                    </select>
                                </div>
                            </div>
                            <div class="col-lg-6 col-md-6 col-12 p-0">
                                <div class="appointment-input">
                                    <label for="department"><i class="lni lni-notepad"></i></label>
                                    <select name="departchild" id="departchild">
                                        <option value="none" selected disabled>子科室</option>
                                    </select>
                                </div>
                            </div>
                            <div class="col-lg-6 col-md-6 col-12 p-0">
                                <div class="appointment-input">
                                    <label for="doctor"><i class="lni lni-sthethoscope"></i></label>
                                    <select name="doctor" id="doctor">
                                        <option value="none" selected disabled>医生</option>
                                    </select>
                                </div>
                            </div>
                            <div class="col-lg-6 col-md-6 col-12 p-0">
                                <div class="appointment-input">
                                    <label for="date"><i class="lni lni-user"></i></label>
                                    <input type="date" name="date" id="date">
                                </div>
                            </div>
                            <div class="col-lg-6 col-md-6 col-12 p-0">
                                <div class="appointment-input">
                                    <label for="date"><i class="lni lni-user"></i></label>
                                    <select name="time" id="time">
                                        <option value="上午">上午</option>
                                        <option value="下午">下午</option>
                                    </select>
                                </div>
                            </div>
                            <div class="col-12 p-0">
                                <span id="rest"></span>
                                <div class="appointment-input">
                                    <textarea placeholder="备注....."></textarea>
                                </div>
                            </div>
                            <div class="col-lg-6 col-md-6 col-12 p-0">
                                <div class="appointment-btn button">
                                    <button class="btn" type="submit">预约</button>
                                </div>
                            </div>
                        </div>
                    </form>
                </div>
                <!-- End Appointment Form -->
            </div>
        </div>
    </div>
</section>
<!-- End Appointment Area -->

<!-- ========================= scroll-top ========================= -->
<a href="#" class="scroll-top">
    <i class="lni lni-chevron-up"></i>
</a>

<!-- ========================= JS here ========================= -->
<script src="assets/js/bootstrap.min.js"></script>
<script src="assets/js/wow.min.js"></script>
<script src="assets/js/tiny-slider.js"></script>
<script src="assets/js/glightbox.min.js"></script>
<script src="assets/js/count-up.min.js"></script>
<script src="assets/js/main.js"></script>
<script src="js/jquery.js"></script>

<script>
    $("#department").on("change", function() {
        var pid = $(this).val();
        console.log("changed");

        $.getJSON("${pageContext.request.contextPath}/depart/getChildDepartList?pid="+pid, function(data) {
            console.log(data);

            var formstr = '<option value="none" selected disabled>子科室</option>';

            $.each(data, function(i, item) {
                console.log("当前科室id为="+item.departmentId);
                formstr += '<option value="' + item.departmentId + '">' + item.departmentName + '</option>';
            });

            $("#departchild").html(formstr);
        });
    });

    $("#departchild").on("change", function() {
        var did = $(this).val();
        console.log("child changed");

        $.getJSON("${pageContext.request.contextPath}/depart/getDoctorByDepart?did="+did, function(data) {
            console.log(data);

            var formstr = '<option value="-1" >不指定医生</option>';

            $.each(data, function(i, item) {
                console.log("当前医生id为="+item.doctorId);
                formstr += '<option value="' + item.doctorId + '">' + item.name + '</option>';
            });

            $("#doctor").html(formstr);
        });
    });

    function displayRest(){
        var did=$("[name=departchild]").val();
        var docid=$("[name=doctor]").val();
        var date=$("[name=date]").val();
        var time=$("[name=time]").val();

        console.log("######表单改变#####")
        console.log("did="+did);
        console.log("docid="+docid);
        console.log("date="+date);
        console.log("time="+time);
        console.log("##################")

        var flag=false;


        if(did !== null && date !== ""){
            $.ajaxSettings.async=false;
            $.get("${pageContext.request.contextPath}/depart/getAvailCount?did="+did+"&docid="+docid+"&date="+date+"&time="+time,function(data){
                console.log("当前剩余号码="+data);
                var color;
                if(data === '0'){
                    flag = false;
                    color="red";
                }else{
                    flag =  true;
                    color="blue";
                }
                $("#rest").html("当前科室剩余号码："+data).css("color",color)    ;
            },"text");
        }

        return flag;
    }

    //表单改变触发，显示剩余号码
    $(document).ready(function() {
        // 选择表单元素
        var form = $('#Form');

        // 绑定 change 事件到表单的所有 input, select 和 textarea 元素
        form.on('change', 'input, select, textarea', function() {
            displayRest();
        });
    });

    function checkFormData(){
        var restEmpFlag =displayRest();

        var name=$("[name=name]").val();
        var nameFlag = (name!==""&&name!==null);

        var phone=$("[name=phone]").val();
        var phoneFlag = (phone!==""&&phone!==null);

        console.log("name="+name);
        console.log("phone="+phone);
        console.log("rest="+restEmpFlag);
        console.log("nameFlag="+nameFlag);
        console.log("phoneFlag="+phoneFlag);

        if(restEmpFlag && nameFlag && phoneFlag){
            return true;
        }else{
            alert("提交信息不符合要求");
            return false;
        }
    }
</script>

</body>

</html>
