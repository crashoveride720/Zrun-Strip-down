package com.baidu.platform.comapi.walknavi.p186g.p187i.p191h;

import android.content.Context;
import android.content.SharedPreferences;
import com.baidu.tts.emstatistics.TtsStatsUploadBag;

/* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.g.i.h.c */
/* JADX INFO: loaded from: classes3.dex */
public class C7727c {

    /* JADX INFO: renamed from: a */
    private final Context f37499a;

    public C7727c(Context context) {
        this.f37499a = context;
    }

    /* JADX INFO: renamed from: a */
    public void m41378a(String str) {
        m41376b().edit().putString("ar_sdk_version", str).commit();
    }

    /* JADX INFO: renamed from: b */
    public void m41379b(String str) {
        m41376b().edit().putString(TtsStatsUploadBag.KEY_ENGINE_VERSION, str).commit();
    }

    /* JADX INFO: renamed from: c */
    public String m41380c() {
        return m41376b().getString(TtsStatsUploadBag.KEY_ENGINE_VERSION, "");
    }

    /* JADX INFO: renamed from: b */
    private SharedPreferences m41376b() {
        return this.f37499a.getSharedPreferences("ar_so_info", 0);
    }

    /* JADX INFO: renamed from: a */
    public String m41377a() {
        return m41376b().getString("ar_sdk_version", "");
    }
}
