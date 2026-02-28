package com.evan.aiu.ai;

import com.evan.aiu.utils.BaiduApi.Base64Util;
import com.evan.aiu.utils.BaiduApi.FileUtil;
import com.evan.aiu.utils.BaiduApi.HttpUtil;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Value;
import java.io.*;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLEncoder;
import org.json.JSONObject;


@Service
public class ApplyAi {
    // 在类开头添加缓存变量
    private static String cachedToken = null;
    private static long tokenExpireTime = 0;
    private static String apiKey="HNtrwlshYJ7lI9Tr54YJYGCi";
    private static String secretKey="cQH4pwf8vad3xsEDDS8cGm1PyFt9dOuH";
    public static String animal(String path) {
        // 请求url
        String url = "https://aip.baidubce.com/rest/2.0/image-classify/v1/animal";
        try {

            byte[] imgData = null;
            URL urls = null;
            InputStream input = null;
            try{
                //String newUrl = "\""+path+"\"";
                String newUrl = path.substring(1,path.length()-1);
                System.out.println(newUrl);
                urls = new URL(newUrl);
                HttpURLConnection httpUrl = (HttpURLConnection) urls.openConnection();
                httpUrl.connect();
                httpUrl.getInputStream();
                input = httpUrl.getInputStream();
            }catch (Exception e) {
                e.printStackTrace();
                return null;
            }
            ByteArrayOutputStream output = new ByteArrayOutputStream();
            byte[] buf = new byte[1024];
            int numBytesRead = 0;
            while ((numBytesRead = input.read(buf)) != -1) {
                output.write(buf, 0, numBytesRead);
            }
            imgData = output.toByteArray();
            output.close();
            input.close();


            // 本地文件路径
            //downloadPicture("https://dss0.bdstatic.com/70cFvHSh_Q1YnxGkpoWK1HF6hhy/it/u=3002158521,1917679147&fm=26&gp=0.jpg");
            //String filePath = "G:/test.jpg";   //需要改两处，第一处就将引号内部的[本地文件路径]替换为你想要识别的动物图片的地址，小编这里填的是“D:\甲骨文代码\学习总结图片\Animal\three.jpeg”（要具体到图片）
            //byte[] imgData = FileUtil.readFileByBytes(filePath);
            String imgStr = Base64Util.encode(imgData);
            String imgParam = URLEncoder.encode(imgStr, "UTF-8");

            String param = "image=" + imgParam;

            //String accessToken = "24.40787b47d0d15493ccfc46cfb2f73058.2592000.1622191115.282335-24006196";
            // 获取Token（带缓存机制）
            String accessToken = getAccessToken();
            /*String result = HttpUtil.post(url, accessToken, param);
            System.out.println(result);
            return result;*/
            String result = HttpUtil.post(url, accessToken, param);
            System.out.println(result);

            // 检查Token是否过期
            if (result != null && result.contains("\"error_code\":111")) {
                // 强制刷新Token并重试
                cachedToken = null;
                accessToken = getAccessToken();
                result = HttpUtil.post(url, accessToken, param);
            }

            return result;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    private static String getAccessToken() {
        // 检查缓存是否有效（提前5分钟刷新）
        if (cachedToken != null && System.currentTimeMillis() < tokenExpireTime - 300000) {
            return cachedToken;
        }

        String authUrl = "https://aip.baidubce.com/oauth/2.0/token?" +
                "grant_type=client_credentials&" +
                "client_id=" + apiKey + "&" +
                "client_secret=" + secretKey;

        try {
            URL url = new URL(authUrl);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");

            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(connection.getInputStream()));
            StringBuilder response = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                response.append(line);
            }
            reader.close();

            // 解析JSON获取access_token
            JSONObject json = new JSONObject(response.toString());

            // 检查响应是否包含access_token
            if (json.has("access_token")) {
                cachedToken = json.getString("access_token");
                // 计算过期时间（默认30天，单位秒）
                long expiresIn = json.getLong("expires_in") * 1000;
                tokenExpireTime = System.currentTimeMillis() + expiresIn;
                return cachedToken;
            } else {
                // 处理错误响应
                System.err.println("获取Access Token失败: " + response.toString());
                return null;
            }
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }

    }


    private static void downloadPicture(String urlList) {
        URL url = null;
        int imageNumber = 0;

        try {
            url = new URL(urlList);
            DataInputStream dataInputStream = new DataInputStream(url.openStream());

            String imageName =  "resources/static/static/img/test.jpg";

            FileOutputStream fileOutputStream = new FileOutputStream(new File(imageName));
            ByteArrayOutputStream output = new ByteArrayOutputStream();

            byte[] buffer = new byte[1024];
            int length;

            while ((length = dataInputStream.read(buffer)) > 0) {
                output.write(buffer, 0, length);
            }
            byte[] context=output.toByteArray();
            fileOutputStream.write(output.toByteArray());
            dataInputStream.close();
            fileOutputStream.close();
        } catch (MalformedURLException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
