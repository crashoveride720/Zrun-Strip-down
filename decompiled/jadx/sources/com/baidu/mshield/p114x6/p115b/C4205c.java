package com.baidu.mshield.p114x6.p115b;

import android.content.Context;
import android.content.SharedPreferences;
import com.baidu.mshield.p087ac.C4124F;
import com.baidu.mshield.p114x6.p119f.C4223f;

/* JADX INFO: renamed from: com.baidu.mshield.x6.b.c */
/* JADX INFO: loaded from: classes2.dex */
public class C4205c {

    /* JADX INFO: renamed from: a */
    public SharedPreferences f20873a;

    /* JADX INFO: renamed from: b */
    public SharedPreferences.Editor f20874b;

    public C4205c(Context context) {
        try {
            SharedPreferences platformSharedSharedPreferences = C4124F.getInstance().getPlatformSharedSharedPreferences(context);
            this.f20873a = platformSharedSharedPreferences;
            this.f20874b = platformSharedSharedPreferences.edit();
        } catch (Throwable th2) {
            C4223f.m18642b(th2);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m18532a(String str) {
        this.f20874b.putString("xytk", str);
        this.f20874b.commit();
    }

    /* JADX INFO: renamed from: b */
    public void m18534b(String str) {
        this.f20874b.putString("xytk2", str);
        this.f20874b.commit();
    }

    /* JADX INFO: renamed from: c */
    public void m18536c(String str) {
        this.f20874b.putString("xytkrt2", str);
        this.f20874b.commit();
    }

    /* JADX INFO: renamed from: d */
    public void m18538d(String str) {
        this.f20874b.putString("xytkrt", str);
        this.f20874b.commit();
    }

    /* JADX INFO: renamed from: e */
    public String m18539e() {
        return this.f20873a.getString("xytk_m", "");
    }

    /* JADX INFO: renamed from: f */
    public String m18540f() {
        return this.f20873a.getString("xytkrt", "");
    }

    /* JADX INFO: renamed from: a */
    public String m18531a() {
        return this.f20873a.getString("wmcudd", "");
    }

    /* JADX INFO: renamed from: b */
    public String m18533b() {
        return this.f20873a.getString("xytk", "");
    }

    /* JADX INFO: renamed from: c */
    public String m18535c() {
        return this.f20873a.getString("xytk2", "");
    }

    /* JADX INFO: renamed from: d */
    public String m18537d() {
        return this.f20873a.getString("xytkrt2", "");
    }
}
