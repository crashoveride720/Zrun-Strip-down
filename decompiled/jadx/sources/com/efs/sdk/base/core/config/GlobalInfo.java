package com.efs.sdk.base.core.config;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.baidu.tts.emstatistics.TtsStatsUploadBag;
import com.efs.sdk.base.core.p239a.C8264a;
import com.efs.sdk.base.core.util.C8317c;
import com.efs.sdk.base.protocol.file.section.AbsSection;
import com.efs.sdk.base.protocol.file.section.KVSection;
import com.umeng.ccg.C11902a;
import com.umeng.umcrash.UMCrash;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes3.dex */
public class GlobalInfo {

    /* JADX INFO: renamed from: a */
    private Map<String, Object> f40147a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    public final void m43967a(String str, Object obj) {
        if (obj != null) {
            this.f40147a.put(str, obj);
        }
    }

    /* JADX INFO: renamed from: b */
    public final Object m43968b(String str, Object obj) {
        Object obj2 = this.f40147a.get(str);
        return (obj2 != null || this.f40147a.containsKey(str)) ? obj2 : obj;
    }

    public Map<String, Object> getGlobalInfoMap() {
        HashMap map = new HashMap(this.f40147a);
        C8264a.m43909a();
        map.put("ctime", Long.valueOf(C8264a.m43912b() / 1000));
        C8264a.m43909a();
        map.put("w_tm", Long.valueOf(C8264a.m43912b() / 1000));
        return map;
    }

    public List<AbsSection> getGlobalSectionList(String str) {
        ArrayList arrayList = new ArrayList();
        KVSection kVSection = new KVSection("global_head");
        KVSection kVSectionPut = kVSection.put("type", str).put(TtsStatsUploadBag.KEY_APP_ID, this.f40147a.get(TtsStatsUploadBag.KEY_APP_ID)).put("wid", this.f40147a.get("wid")).put(MapBundleKey.MapObjKey.OBJ_SS_ARROW_PANOID, this.f40147a.get(MapBundleKey.MapObjKey.OBJ_SS_ARROW_PANOID)).put("pkg", this.f40147a.get("pkg")).put("ver", this.f40147a.get("ver")).put("vcode", this.f40147a.get("vcode")).put("ps", this.f40147a.get("ps")).put("stime", this.f40147a.get("stime"));
        C8264a.m43909a();
        KVSection kVSectionPut2 = kVSectionPut.put("ctime", Long.valueOf(C8264a.m43912b() / 1000));
        C8264a.m43909a();
        kVSectionPut2.put("w_tm", Long.valueOf(C8264a.m43912b() / 1000)).put("sdk_ver", this.f40147a.get("sdk_ver"));
        String strValueOf = String.valueOf(m43968b("uid", ""));
        if (!TextUtils.isEmpty(strValueOf)) {
            kVSection.put("uid", strValueOf);
        }
        arrayList.add(kVSection);
        KVSection kVSection2 = new KVSection("device_info");
        kVSection2.put("lang", this.f40147a.get("lang")).put("brand", this.f40147a.get("brand")).put("model", this.f40147a.get("model")).put("build_model", this.f40147a.get("build_model")).put("rom", this.f40147a.get("rom")).put(C11902a.f67836u, this.f40147a.get(C11902a.f67836u)).put("dsp_h", this.f40147a.get("dsp_h")).put("dsp_w", this.f40147a.get("dsp_w")).put("tzone", this.f40147a.get("tzone")).put("net", this.f40147a.get("net")).put("fr", this.f40147a.get("fr"));
        try {
            if (this.f40147a.containsKey(UMCrash.KEY_HEADER_ACCESS)) {
                kVSection2.put(UMCrash.KEY_HEADER_ACCESS, this.f40147a.get(UMCrash.KEY_HEADER_ACCESS));
            }
            if (this.f40147a.containsKey(UMCrash.KEY_HEADER_ACCESS_SUBTYPE)) {
                kVSection2.put(UMCrash.KEY_HEADER_ACCESS_SUBTYPE, this.f40147a.get(UMCrash.KEY_HEADER_ACCESS_SUBTYPE));
            }
            if (this.f40147a.containsKey(UMCrash.KEY_HEADER_NETWORK_TYPE)) {
                kVSection2.put(UMCrash.KEY_HEADER_NETWORK_TYPE, this.f40147a.get(UMCrash.KEY_HEADER_NETWORK_TYPE));
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        arrayList.add(kVSection2);
        return arrayList;
    }

    public String getUUID(Context context) {
        String strValueOf = String.valueOf(m43968b("wid", ""));
        if (!TextUtils.isEmpty(strValueOf)) {
            return strValueOf;
        }
        String strM44065a = C8317c.m44065a(context);
        m43967a("wid", strM44065a);
        return strM44065a;
    }
}
