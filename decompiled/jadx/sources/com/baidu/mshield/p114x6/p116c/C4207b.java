package com.baidu.mshield.p114x6.p116c;

import android.view.InputDevice;
import com.baidu.mshield.p114x6.p119f.C4223f;
import com.baidu.tts.client.SpeechSynthesizer;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.mshield.x6.c.b */
/* JADX INFO: loaded from: classes2.dex */
public class C4207b {
    /* JADX INFO: renamed from: a */
    public static String m18562a() {
        try {
            int[] deviceIds = InputDevice.getDeviceIds();
            JSONArray jSONArray = new JSONArray();
            for (int i10 : deviceIds) {
                InputDevice device = InputDevice.getDevice(i10);
                if (device != null) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("0", device.getName());
                    jSONObject.put("1", device.isVirtual() ? 1 : 0);
                    jSONObject.put(SpeechSynthesizer.REQUEST_HTTP_DNS_ON, device.getVendorId());
                    jSONObject.put("3", device.getSources());
                    String string = device.toString();
                    jSONObject.put("4", string.indexOf("Location: built-in") > 0 ? 1 : string.indexOf("Location: external") > 0 ? 2 : 0);
                    jSONArray.put(jSONObject);
                }
            }
            return jSONArray.toString().replace("   ", "");
        } catch (Exception e10) {
            C4223f.m18642b(e10);
            return "";
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m18563b() {
        return true;
    }
}
