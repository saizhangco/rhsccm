package com.daqiao.ec.util;

import com.alibaba.fastjson.JSONObject;
import org.apache.commons.codec.binary.Hex;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.*;

public class SignUtil {

    private static final Logger logger = LoggerFactory.getLogger(SignUtil.class);

    private static final String MEECHANT_KEY = "FF046A8F-2FF9-4040-B5FD-4E7000AA7C3B";

    public static String sign(String json) {

        // 参考：https://blog.csdn.net/wtopps/article/details/95229152
        String _json = order(json);
        // 去掉空格
        logger.info(_json);

        return String2SHA256(_json + MEECHANT_KEY);
    }

    public static String order(String origin) {
        JSONObject object = JSONObject.parseObject(origin);

        Map<String, String> map = new HashMap<>();

        for (Map.Entry<String, Object> entry : object.entrySet()) {
            map.put(entry.getKey(), entry.getValue().toString());
        }


        // https://www.cnblogs.com/chenssy/p/3264214.html
        List<Map.Entry<String, String>> list = new ArrayList<>(map.entrySet());
        //升序排序
        Collections.sort(list, new Comparator<Map.Entry<String, String>>() {
            //升序排序
            @Override
            public int compare(Map.Entry<String, String> o1, Map.Entry<String, String> o2) {
                return o1.getKey().compareTo(o2.getKey());
            }

        });


        // https://blog.csdn.net/jdsjlzx/article/details/113437577
        JSONObject jsonObj = new JSONObject(new LinkedHashMap());

        for (Map.Entry<String, String> mapping : list) {
            jsonObj.put(mapping.getKey(), mapping.getValue());
        }

        return jsonObj.toJSONString();
    }

    public static String String2SHA256(String str) {
        MessageDigest messageDigest;
        String encdeStr = "";
        try {
            messageDigest = MessageDigest.getInstance("SHA-256");
            byte[] hash = messageDigest.digest(str.getBytes(StandardCharsets.UTF_8));
            encdeStr = Hex.encodeHexString(hash);
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
        }
        return encdeStr;
    }
}
