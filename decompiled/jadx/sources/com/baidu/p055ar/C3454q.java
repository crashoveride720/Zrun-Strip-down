package com.baidu.p055ar;

import android.os.Build;
import android.text.TextUtils;
import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import com.baidu.p055ar.util.SystemInfoUtil;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.ar.q */
/* JADX INFO: loaded from: classes.dex */
public class C3454q {

    /* JADX INFO: renamed from: eP */
    private static Map<String, Integer> f15995eP = new HashMap();

    /* JADX INFO: renamed from: ar */
    public static int m15058ar() {
        if (f15995eP.size() <= 0) {
            m15060v("{\n  \"high\": [\n    \"kirin990\",\n    \"qualcomm technologies, inc sdm855\",\n    \"qualcomm technologies, inc sm8150\",\n    \"kirin980\",\n    \"qualcomm technologies, inc sdm845\",\n    \"kirin810\",\n    \"kirin970\",\n    \"qualcomm technologies, inc sdm730\",\n    \"qualcomm technologies, inc msm8998\",\n    \"hi3660\",\n    \"qualcomm technologies, inc sdm712\",\n    \"kirin960\",\n    \"qualcomm technologies, inc sdm710\",\n    \"qualcomm technologies, inc sdm675\",\n    \"mt6799\",\n    \"mt6785\",\n    \"mt6779\",\n    \"qualcomm technologies, inc sdm670\",\n    \"qualcomm technologies, inc msm8996\",\n    \"mt6775\",\n    \"mt6771v/c\",\n    \"qualcomm technologies, inc sdm665\",\n    \"hisilicon kirin 955\",\n    \"qualcomm technologies, inc sdm660\"\n  ],\n  \"medium\": [\n    \"sailfish\",\n    \"qualcomm technologies, inc sdm636\",\n    \"hi3650\",\n    \"qualcomm technologies, inc msm8994\",\n    \"mt6797\",\n    \"mt6758\",\n    \"mt6763\",\n    \"mt6762\",\n    \"mt6757\",\n    \"mt6795\",\n    \"mt6755\",\n    \"qualcomm technologies, inc msm8976sg\",\n    \"qualcomm technologies, inc msm8976\",\n    \"qualcomm technologies, inc msm8965\",\n    \"qualcomm technologies, inc msm8956\",\n    \"qualcomm technologies, inc msm8992\",\n    \"hi3635\",\n    \"qualcomm technologies, inc 626\",\n    \"qualcomm technologies, inc msm8953\"\n  ],\n  \"low\": [\n    \"qualcomm technologies, inc msm8940\",\n    \"qualcomm technologies, inc msm8974\",\n    \"hi3630\"\n  ],\n  \"blackList\": []\n}");
        }
        String str = m15059at().get("Hardware");
        if (!TextUtils.isEmpty(str)) {
            String strTrim = str.toLowerCase().replace("hisilicon", "").trim();
            if (f15995eP.containsKey(strTrim)) {
                return f15995eP.get(strTrim).intValue();
            }
        }
        return C3279ku.m14532hj() ? 2 : 0;
    }

    /* JADX INFO: renamed from: at */
    private static Map<String, String> m15059at() {
        try {
            HashMap map = new HashMap();
            BufferedReader bufferedReader = new BufferedReader(new FileReader("/proc/cpuinfo"));
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                String[] strArrSplit = line.split(SystemInfoUtil.COLON);
                if (strArrSplit.length > 1) {
                    String strReplace = strArrSplit[0].trim().replace(" ", JNISearchConst.LAYER_ID_DIVIDER);
                    if (strReplace.equals("model_name")) {
                        strReplace = "cpu_model";
                    }
                    String strTrim = strArrSplit[1].trim();
                    if (strReplace.equals("cpu_model")) {
                        strTrim = strTrim.replaceAll("\\s+", " ");
                    }
                    map.put(strReplace, strTrim);
                }
            }
            bufferedReader.close();
            if (!map.keySet().contains("Hardware")) {
                map.put("Hardware", Build.HARDWARE);
            }
            C3264kf.m14458b("DEVICE_INFO", (String) map.get("Hardware"));
            return map;
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: v */
    private static void m15060v(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            JSONObject jSONObject = new JSONObject(str);
            JSONArray jSONArray = jSONObject.getJSONArray("high");
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                f15995eP.put(jSONArray.get(i10).toString(), 2);
            }
            JSONArray jSONArray2 = jSONObject.getJSONArray("medium");
            for (int i11 = 0; i11 < jSONArray2.length(); i11++) {
                f15995eP.put(jSONArray2.get(i11).toString(), 1);
            }
            JSONArray jSONArray3 = jSONObject.getJSONArray("low");
            for (int i12 = 0; i12 < jSONArray3.length(); i12++) {
                f15995eP.put(jSONArray3.get(i12).toString(), 0);
            }
            JSONArray jSONArray4 = jSONObject.getJSONArray("blackList");
            for (int i13 = 0; i13 < jSONArray4.length(); i13++) {
                f15995eP.put(jSONArray4.get(i13).toString(), -1);
            }
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
    }
}
