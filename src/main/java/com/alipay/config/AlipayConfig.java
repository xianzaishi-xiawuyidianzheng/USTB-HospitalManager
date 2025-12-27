package com.alipay.config;

import java.io.FileWriter;
import java.io.IOException;

/* *
 *类名：AlipayConfig
 *功能：基础配置类
 *详细：设置帐户有关信息及返回路径
 *修改日期：2017-04-05
 *说明：
 *以下代码只是为了方便商户测试而提供的样例代码，商户可以根据自己网站的需要，按照技术文档编写,并非一定要使用该代码。
 *该代码仅供学习和研究支付宝接口使用，只是提供一个参考。
 */

public class AlipayConfig {
	
//↓↓↓↓↓↓↓↓↓↓请在这里配置您的基本信息↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓

	// 应用ID,您的APPID，收款账号既是您的APPID对应支付宝账号
	public static String app_id = "9021000139627675";
	
	// 商户私钥，您的PKCS8格式RSA2私钥
    public static String merchant_private_key = "MIIEvgIBADANBgkqhkiG9w0BAQEFAASCBKgwggSkAgEAAoIBAQCj6FnwW3YdvrcwO9tcI+WA1QQ5p26gIok2dkxquR4DXmWcoaq9wuflb13OtAZ3NFKfbuuj/lbC0+ZeRwIrrO7AVtDjKuzZ6k82PLWbH0oRLin2r9qzzmn3hzNsSAelG2IbxqDcgZL5x29q8Rkpno917ZWRtl39B8Bu7K5CPsLCV++98R92FB5vQNMh0Pg5zsP+g1iEiUycA8cnTdQeP8hTkFBxsY1qDpGH4XYlqV8zcNUOx58KBNm8v+UmGDb2iPwi8nSlVmQfOsP0GrJtZTEnIepDbVXHb70CBn/dByIswS4NtXJIDHfIQKOljk+OOGPDd6NrcjUHGUUmIrvG0BZ3AgMBAAECggEAYa0ig9ENZ5ZytoTFKXie2RKYbP8xNq6+FD2VNnhQwXMsnJXfGSygYyLlxTuVKs58elRwio8UBxCeFQq96Wcp9GcIHohDE23FfK3bD7Eqw2g+S6rqawKUNZVVeK7IF4VlBuZskFuLSdymshUxiJLcLUvDOU1zX0mSTMgw5HtgNs2ZA0BZp3DwbhtAz69ebd9ACV7SeWgEKto0YfkoaAmPVkjf37vLlAO/nlw1yBdC9rf0E8ZAOd/I6yJD1yMPPE47cYCs26DY6C1gI6+8lpJrnEy3GW/N8/HwG9Ln4tYGa6m9ETa4tGFxRzn34XHhUhcMixdLk+2EyqZzsuj1d4KAgQKBgQDk6CbYZZq4ZWjd1O7CUV/vVMcGNBXF36EXviwbu4g3kXF7J7I7DPAWlNLij5ebT6YurwoEOYdpsZV/g1D83580w3Fo66O+Aw5OmRxZ2XbxwdXrzBVSlOKJ1gQozMN+Y8yaDrsJWhm9n84nMYoWMZDYSgja0Xg0kQd1ZnWE3u0ftwKBgQC3TrtBJYz97WXHl/zvGcy3b/mi/xvbnZhKDuuTG1rCYtnKMAyAYvvIAEd6ckQ3s4Cj7JvkomjFhP41/GdJnZYU2m0zrosc7gg79EKS3+8mqNRVG3i2TdcUUC3C6Y1DJGazMN5bCgCB+n1OuUoxMdynma8Hqg/CW//SnF/YUps/QQKBgQDTmLnXzUxRagSfEqdGXvyEeuSjGmCKEieSkAur8xV+8GZrRo2dwl7pMNcj8UJeoijm/I0QzLEdBbhBL/0cVAaSOpxKNZCeI6sFAsnPUJN/9QMvPe7z8IbcjUY5BNctrUlDm5xPj8c9n0xstIGF9HmFRiKbS4iHZwzy/CxkD8I4TwKBgEVMdm5Ci/LTdM7oHq8lycbvhiig2R9FjPUyfsy2YrFqPXu6fn9q7FTIBj28RR3ptpBCOw1MeN9zT8eJDGNAOCTaDr6jFeRx+Jrx1NlB3192JA+ouxHwi4caaLJvKQBhGpJTvzwbo+V/lS/VzL6cYxbZetoi6KJJtYUhqPpXAGoBAoGBAMyzp1SyAgtc7MBhH8pL2Vrg3F25IwzRMJEQsj6Yiqb5Kzq8mujT7CqnuhojN68a8C3vXtJst95q9zDNGGHA738SM3rVO+b7AOxL2+A5/EEUvlb+s4A2S33CovwFrdZtZbxQ7wUA2pNBWvQNa3HLItPSslrKGXLKuhQbzaSWC12y";
	
	// 支付宝公钥,查看地址：https://openhome.alipay.com/platform/keyManage.htm 对应APPID下的支付宝公钥。
    public static String alipay_public_key = "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAhSOrSACkidjvwiBkZFsq7U0bH+3AQVhOEOsmR4Uy/cXCk21QhlNsbR1z/ggNVcFUooqNm+LyryX5qlxEXpCTPEu79Cmx/8+JoA8F2B4W422/lhd6oFWbVQEXxouZtJWF6Vkth/XooVRTfCkVq9keHZITqGyfAUsTFz+ZgSNL6XYgBbyicMMMfT82ZD03SiS49EcfzdAQ94sGDQQIXRBXs49et09B72im4EFGu479X4u9kat4hJFZSMohXGfGGkOpSWknkqzKdvRI13Zmjksj7sVdw6oWDBBtkurOXKquRY9NWTQtX64397SxNWoPQEmppYUWvmjhnUb6CbIgyiWQUwIDAQAB";

    // 服务器异步通知页面路径  需http://格式的完整路径，不能加?id=123这类自定义参数，必须外网可以正常访问
	public static String notify_url = "http://工程公网访问地址/alipay.trade.page.pay-JAVA-UTF-8/notify_url.jsp";

	// 页面跳转同步通知页面路径 需http://格式的完整路径，不能加?id=123这类自定义参数，必须外网可以正常访问
	public static String return_url = "http://localhost:9527/HospitalManager/return_url.jsp";

	// 签名方式
	public static String sign_type = "RSA2";
	
	// 字符编码格式
	public static String charset = "utf-8";
	
	// 支付宝网关
    public static String gatewayUrl = "https://openapi-sandbox.dl.alipaydev.com/gateway.do";
	
	// 支付宝网关
	public static String log_path = "C:\\";


//↑↑↑↑↑↑↑↑↑↑请在这里配置您的基本信息↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑

    /** 
     * 写日志，方便测试（看网站需求，也可以改成把记录存入数据库）
     * @param sWord 要写入日志里的文本内容
     */
    public static void logResult(String sWord) {
        FileWriter writer = null;
        try {
            writer = new FileWriter(log_path + "alipay_log_" + System.currentTimeMillis()+".txt");
            writer.write(sWord);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (writer != null) {
                try {
                    writer.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}

