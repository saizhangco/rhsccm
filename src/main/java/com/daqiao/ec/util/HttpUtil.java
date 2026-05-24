package com.daqiao.ec.util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.net.ssl.HttpsURLConnection;
import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;

public class HttpUtil {

    private static final Logger logger = LoggerFactory.getLogger(HttpUtil.class);

    // 如何在Java中发送HTTP GET/POST请求:https://www.jianshu.com/p/0842b888d94a

    private static final String USER_AGENT = "Mozilla/5.0";

    // HTTP GET请求
    public static String sendGet() throws Exception {

        String url = "http://122.117.3.146:8888/getip";

        URL obj = new URL(url);
        HttpURLConnection con = (HttpURLConnection) obj.openConnection();

        //默认值我GET
        con.setRequestMethod("GET");

        //添加请求头
        con.setRequestProperty("User-Agent", USER_AGENT);

        int responseCode = con.getResponseCode();
        logger.info("\nSending 'GET' request to URL : " + url);
        logger.info("Response Code : " + responseCode);

        BufferedReader in = new BufferedReader(new InputStreamReader(con.getInputStream()));
        String inputLine;
        StringBuilder response = new StringBuilder();

        while ((inputLine = in.readLine()) != null) {
            response.append(inputLine);
        }
        in.close();

        //打印结果
        logger.info(String.valueOf(response));

        return String.valueOf(response);
    }

    public static String sendGetForSz() throws Exception {
        return sendGet();
    }

    public static String sendPostForSz(String params) throws Exception {
        String url = "https://smsapi.mitake.com.tw/api/mtk/SmSend?CharsetURL=UTF-8";
        return _sendPost(url, params, "application/x-www-form-urlencoded");
    }

    public static String sendPost(String data) throws Exception {
        String url = "http://www.hmotion-life.com/UMember/WebAPI";
        return _sendPost(url, data, "application/json; charset=utf-8");
    }

    // HTTP POST请求
    public static String _sendPost(String reqUrl, String data, String contentType) throws Exception {


        // https://stackoverflow.com/questions/23517139/java-lang-classcastexception-com-sun-net-ssl-internal-www-protocol-https-httpsu
        // 这个地方有改动
        URL url = new URL(null, reqUrl, new sun.net.www.protocol.https.Handler());
        // URL url = new URL(reqUrl);
        HttpsURLConnection con = (HttpsURLConnection) url.openConnection();

        //添加请求头
        con.setRequestMethod("POST");
        con.setRequestProperty("Content-Type", contentType);


        //发送Post请求
        con.setDoOutput(true);
        con.connect();
        DataOutputStream wr = new DataOutputStream(con.getOutputStream());
        wr.write(data.getBytes(StandardCharsets.UTF_8));
        wr.flush();
        wr.close();

        int responseCode = con.getResponseCode();
        logger.debug("\nSending 'POST' request to URL : " + url);
        logger.debug("Response Code : " + responseCode);

        BufferedReader in = new BufferedReader(new InputStreamReader(con.getInputStream()));
        String inputLine;
        StringBuilder response = new StringBuilder();

        while ((inputLine = in.readLine()) != null) {
            response.append(inputLine);
        }
        in.close();

        return response.toString();
    }
}
