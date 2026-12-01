package com.artillery.ctc;

import com.artillery.ctc.base.AnalysisModel;
import com.google.gson.Gson;
import com.google.gson.JsonObject;

/* JADX INFO: renamed from: com.artillery.ctc.m */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2712m {
    /* JADX INFO: renamed from: a */
    public static final String m11515a(String str) {
        str.getClass();
        JsonObject jsonObject = (JsonObject) new Gson().fromJson(str, JsonObject.class);
        jsonObject.remove("tid");
        String string = jsonObject.toString();
        string.getClass();
        return string;
    }

    /* JADX INFO: renamed from: b */
    public static final String m11516b(String str, String str2) {
        str.getClass();
        str2.getClass();
        JsonObject jsonObject = (JsonObject) new Gson().fromJson(str, JsonObject.class);
        jsonObject.addProperty("tid", str2);
        String string = jsonObject.toString();
        string.getClass();
        return string;
    }

    /* JADX INFO: renamed from: c */
    public static final String m11517c(String str, String... strArr) {
        str.getClass();
        strArr.getClass();
        JsonObject jsonObject = (JsonObject) new Gson().fromJson(str, JsonObject.class);
        for (String str2 : strArr) {
            jsonObject.remove(str2);
        }
        String string = jsonObject.toString();
        string.getClass();
        return string;
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m11518d(String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str2 = "";
        }
        m11521g(str, str2);
    }

    /* JADX INFO: renamed from: e */
    public static final AnalysisModel m11519e(String str, String str2) {
        str.getClass();
        str2.getClass();
        C2708i.b bVar = C2708i.f12386d;
        return new AnalysisModel(bVar.m11281a().m11276f().getDeviceId(), bVar.m11281a().m11276f().getMac(), str, null, null, str2, null, null, null, 472, null);
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ void m11520f(String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str2 = "";
        }
        m11522h(str, str2);
    }

    /* JADX INFO: renamed from: g */
    public static final void m11521g(String str, String str2) {
        str.getClass();
        str2.getClass();
        if (C2708i.f12386d.m11281a().m11279i()) {
            StringBuilder sb2 = new StringBuilder("SDK_Version = overseas_2.0.015_my_6 ");
            if (str2.length() == 0) {
                str2 = "ChatApi";
            }
            sb2.append(str2);
            sb2.append(" logcat: ");
            sb2.append(str);
            AbstractC2713n.m11541l(sb2.toString());
        }
    }

    /* JADX INFO: renamed from: h */
    public static final void m11522h(String str, String str2) {
        str.getClass();
        str2.getClass();
    }
}
