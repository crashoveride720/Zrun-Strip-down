package com.baidu.location.p070b;

import android.content.Context;
import android.os.Environment;
import android.util.Log;
import com.baidu.location.p075e.C3742d;
import com.baidu.tts.client.SpeechSynthesizer;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.location.b.ab */
/* JADX INFO: loaded from: classes2.dex */
public class C3648ab {

    /* JADX INFO: renamed from: com.baidu.location.b.ab$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public static final C3648ab f16751a = new C3648ab();
    }

    private C3648ab() {
    }

    /* JADX INFO: renamed from: a */
    private void m15767a(String str, String str2, String str3) {
        Log.d("UrlConfigManger", "setConfig");
        Log.d("baidu_location_dev", "type:" + str + ", owner: " + str2 + " ,url: " + str3);
        if (str2.contains("default_owner") || "default_url".equals(str3) || !str3.contains(SpeechSynthesizer.REQUEST_PROTOCOL_HTTPS)) {
            Log.d("baidu_location_dev", "url 不合法");
            return;
        }
        str.getClass();
        switch (str) {
            case "indoor_roadnet":
                C3742d.f17736h = str3;
                break;
            case "vdr_log_update":
                C3742d.f17739k = str3;
                break;
            case "hdyawupdate":
                C3742d.f17744p = str3;
                break;
            case "basement_inout":
                C3742d.f17745q = str3;
                break;
            case "indoor_poi_data":
                C3742d.f17738j = str3;
                break;
            case "loc":
                C3742d.f17733e = str3;
                break;
            case "cfgs":
                C3742d.f17734f = str3;
                break;
            case "indoor_rects":
                C3742d.f17737i = str3;
                break;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m15769a(Context context) {
        Log.d("UrlConfigManger", "updateUrl");
        if (context == null) {
            return;
        }
        try {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(context.getExternalFilesDir(Environment.DIRECTORY_MOVIES));
            String str = File.separator;
            sb2.append(str);
            sb2.append("baiduLocDev");
            sb2.append(str);
            sb2.append("loc_local_config");
            String string = sb2.toString();
            StringBuilder sb3 = new StringBuilder();
            try {
                if (!new File(string).exists()) {
                    Log.d("baidu_location_dev", "loc_local_config not exit...");
                    return;
                }
                FileInputStream fileInputStream = new FileInputStream(string);
                byte[] bArr = new byte[1024];
                while (true) {
                    int i10 = fileInputStream.read(bArr);
                    if (i10 <= 0) {
                        fileInputStream.close();
                        m15768a(sb3.toString());
                        return;
                    }
                    sb3.append(new String(bArr, 0, i10));
                }
            } catch (FileNotFoundException e10) {
                e = e10;
                e.printStackTrace();
            } catch (IOException e11) {
                e = e11;
                e.printStackTrace();
            }
        } catch (Exception e12) {
            e12.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public static C3648ab m15766a() {
        return a.f16751a;
    }

    /* JADX INFO: renamed from: a */
    private boolean m15768a(String str) {
        JSONArray jSONArrayOptJSONArray;
        Log.d("UrlConfigManger", "parseConfig");
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.has("url_config") || (jSONArrayOptJSONArray = jSONObject.optJSONArray("url_config")) == null) {
                return true;
            }
            for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i10);
                m15767a(jSONObjectOptJSONObject.optString("type"), jSONObjectOptJSONObject.optString("owner"), jSONObjectOptJSONObject.optString("url"));
            }
            return true;
        } catch (JSONException e10) {
            e10.printStackTrace();
            return false;
        }
    }
}
