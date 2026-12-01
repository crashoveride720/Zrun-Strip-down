package com.efs.sdk.base.core.config.remote;

import android.text.TextUtils;
import com.baidu.navisdk.p159ui.widget.BNWebViewClient;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.util.secure.C8322a;
import com.efs.sdk.base.core.util.secure.EncodeUtil;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: classes3.dex */
public class RemoteConfig {
    public static final double FULL_RATE = 100.0d;

    /* JADX INFO: renamed from: a */
    String f40151a;
    public int mConfigVersion = -1;

    /* JADX INFO: renamed from: b */
    String f40152b = BNWebViewClient.URL_HTTPS_PREFIX;

    /* JADX INFO: renamed from: c */
    String f40153c = "errnewlog.umeng.com";

    /* JADX INFO: renamed from: d */
    long f40154d = 480;

    /* JADX INFO: renamed from: e */
    private Boolean f40155e = null;
    public Map<String, Double> mUploadSampleRateMap = new HashMap();
    public Map<String, String> mSDKConfigMap = new HashMap();
    public Map<String, Object> mStrategyMap = new HashMap();

    private RemoteConfig() {
    }

    /* JADX INFO: renamed from: a */
    public final void m43973a(Map<String, String> map) {
        double d10;
        if (map.containsKey("gate_way")) {
            String str = map.get("gate_way");
            if (!TextUtils.isEmpty(str)) {
                this.f40153c = str;
            }
        }
        if (map.containsKey("gate_way_https")) {
            String str2 = map.get("gate_way_https");
            if (!TextUtils.isEmpty(str2)) {
                this.f40152b = Boolean.parseBoolean(str2) ? BNWebViewClient.URL_HTTPS_PREFIX : BNWebViewClient.URL_HTTP_PREFIX;
            }
        }
        try {
            if (map.containsKey("updateInteval")) {
                String str3 = map.get("updateInteval");
                if (!TextUtils.isEmpty(str3)) {
                    this.f40154d = Long.parseLong(str3);
                }
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        HashMap map2 = new HashMap();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            if (key.startsWith("data_sampling_rate_") || key.startsWith("file_sampling_rate_")) {
                String strReplace = key.replace("data_sampling_rate_", "").replace("file_sampling_rate_", "");
                try {
                    d10 = Double.parseDouble(entry.getValue());
                } catch (Throwable unused) {
                    d10 = 100.0d;
                }
                map2.put(strReplace, Double.valueOf(d10));
            }
        }
        this.mUploadSampleRateMap = map2;
        this.mSDKConfigMap = map;
    }

    /* JADX INFO: renamed from: a */
    public static RemoteConfig m43971a() {
        RemoteConfig remoteConfig = new RemoteConfig();
        if (ControllerCenter.getGlobalEnvStruct().isIntl()) {
            remoteConfig.f40153c = "errnewlogos.umeng.com";
            return remoteConfig;
        }
        remoteConfig.f40153c = "errnewlog.umeng.com";
        return remoteConfig;
    }

    /* JADX INFO: renamed from: a */
    public final void m43972a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            this.f40151a = str;
            String str2 = new String(C8322a.m44073a(EncodeUtil.base64Decode(str.getBytes()), ControllerCenter.getGlobalEnvStruct().getSecret().getBytes()));
            String[] strArrSplit = str2.split("\\|");
            if (strArrSplit.length <= 1) {
                return;
            }
            String str3 = strArrSplit[1];
            try {
                JSONArray jSONArray = new JSONArray(str2.substring(strArrSplit[0].length() + strArrSplit[1].length() + 2));
                this.mStrategyMap.put("rate", Integer.valueOf(Integer.parseInt(str3)));
                this.mStrategyMap.put("stra", jSONArray);
            } catch (JSONException e10) {
                throw new RuntimeException(e10);
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }
}
