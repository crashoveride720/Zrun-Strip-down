package com.baidu.mshield.p095rp;

import android.content.Context;
import com.baidu.mshield.p088b.p091c.C4134a;
import com.baidu.mshield.utility.C4162a;
import com.baidu.mshield.utility.C4163b;

/* JADX INFO: loaded from: classes2.dex */
public class Report {
    private static Report mReporter;
    private Context mContext;

    private Report(Context context) {
        this.mContext = context.getApplicationContext();
    }

    public static synchronized Report getInstance(Context context) {
        try {
            if (mReporter == null) {
                mReporter = new Report(context);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return mReporter;
    }

    /* JADX INFO: renamed from: fr */
    public void m18038fr() {
        try {
            C4163b.m18196a(this.mContext).m18197a();
        } catch (Throwable th2) {
            C4162a.m18186a(th2);
        }
    }

    /* JADX INFO: renamed from: i */
    public void m18039i(String str, String str2, String str3, String str4, String str5) {
        try {
            C4162a.m18182a(this.mContext, str, str2, str3, str4, str5);
        } catch (Throwable th2) {
            C4162a.m18186a(th2);
        }
    }

    /* JADX INFO: renamed from: n */
    public void m18040n() {
        try {
            C4163b.m18196a(this.mContext).m18203c();
        } catch (Throwable th2) {
            C4162a.m18186a(th2);
        }
    }

    /* JADX INFO: renamed from: r */
    public void m18041r(boolean z10) {
        try {
            C4163b.m18196a(this.mContext).m18201a(z10);
        } catch (Throwable th2) {
            C4162a.m18186a(th2);
        }
    }

    /* JADX INFO: renamed from: s */
    public void m18042s(String str) {
        try {
            C4134a.m17967b("send log : " + str);
            C4162a.m18188b(this.mContext, str);
        } catch (Throwable th2) {
            C4162a.m18186a(th2);
        }
    }

    /* JADX INFO: renamed from: sr */
    public void m18043sr(String str) {
        try {
            C4134a.m17967b("send log : " + str);
            C4163b.m18196a(this.mContext).m18200a(str);
        } catch (Throwable th2) {
            C4162a.m18186a(th2);
        }
    }

    /* JADX INFO: renamed from: w */
    public void m18044w(String str) {
        try {
            C4162a.m18181a(this.mContext, str);
        } catch (Throwable th2) {
            C4162a.m18186a(th2);
        }
    }
}
