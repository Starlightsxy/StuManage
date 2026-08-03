package com.sxy.studentmanage.utils;

import com.aliyun.dypnsapi20170525.Client;
import com.aliyun.dypnsapi20170525.models.SendSmsVerifyCodeRequest;
import com.aliyun.dypnsapi20170525.models.SendSmsVerifyCodeResponse;
import com.aliyun.dypnsapi20170525.models.SendSmsVerifyCodeResponseBody;
import com.aliyun.tea.*;
import com.aliyun.tea.TeaException;
import com.aliyun.teaopenapi.models.Config;
import com.aliyun.teautil.models.RuntimeOptions;
import com.google.gson.Gson;
import com.sxy.studentmanage.constant.SystemConstEnum;

import java.util.Random;

/**
 * @author 洁心未眠
 * @Package com.sxy.utils
 * @date 2026/7/15 21:13
 */
public class SendCode {


    public static Client createClient() throws Exception {
        // 从环境变量读取
        String accessKeyId = System.getenv(SystemConstEnum.ENV_ACCESS_KEY_ID.getStringValue());
        String accessKeySecret = System.getenv(SystemConstEnum.ENV_ACCESS_KEY_SECRET.getStringValue());

        if (accessKeyId == null || accessKeySecret == null) {
            throw new RuntimeException("请设置环境变量 ALIBABA_CLOUD_ACCESS_KEY_ID 和 ALIBABA_CLOUD_ACCESS_KEY_SECRET");
        }

        com.aliyun.credentials.Client credential = new com.aliyun.credentials.Client();
        com.aliyun.teaopenapi.models.Config config = new Config()
                .setCredential(credential)
                .setAccessKeySecret(accessKeySecret)
                .setAccessKeyId(accessKeyId)
                .setEndpoint("dypnsapi.aliyuncs.com");
        return new Client(config);
    }

    public String send(String phone, long CODE_EXPIRE_TIME) {
        try {
            String CODE = 100000 + new Random().nextInt(900000) + "";
            Client client = SendCode.createClient();
            SendSmsVerifyCodeRequest sendSmsVerifyCodeRequest = new SendSmsVerifyCodeRequest()
                    .setSignName("速通互联验证码")
                    .setTemplateCode("100001")
                    .setPhoneNumber(phone)
                    .setTemplateParam("{\"code\":\"" + CODE + "\",\"min\":\"" + (CODE_EXPIRE_TIME / 60) + "\"}");
            RuntimeOptions runtime = new RuntimeOptions();

            SendSmsVerifyCodeResponse resp = client.sendSmsVerifyCodeWithOptions(sendSmsVerifyCodeRequest, runtime);

            SendSmsVerifyCodeResponseBody body = resp.getBody();

            Boolean success = body.getSuccess();
            String message = body.getMessage();

            if (!success) {
                throw new RuntimeException(message);
            }

            System.out.println(new Gson().toJson(body));

            return CODE;
        } catch (TeaException error) {
            // 此处仅做打印展示，请谨慎对待异常处理，在工程项目中切勿直接忽略异常。
            // 诊断地址
//            System.out.println(error.getData().get("Recommend"));
            error.printStackTrace();
            // 错误 message
//            throw new RuntimeException(error.getMessage());
            return null;
        } catch (Exception _error) {
//            TeaException error = new TeaException(_error.getMessage(), _error);
            // 此处仅做打印展示，请谨慎对待异常处理，在工程项目中切勿直接忽略异常。
//            error.getStackTrace();
            // 诊断地址
//            System.out.println(error.getData().get("Recommend"));
            _error.printStackTrace();
            // 错误 message
//            throw new RuntimeException(error.getMessage());
            return null;
        }
    }
}
