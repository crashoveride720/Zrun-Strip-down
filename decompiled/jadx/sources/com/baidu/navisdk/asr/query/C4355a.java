package com.baidu.navisdk.asr.query;

import android.content.Context;
import com.baidu.navisdk.asr.C4342i;
import com.baidu.navisdk.asr.query.p124sp.C4359b;
import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import com.baidu.navisdk.util.common.EnumC7268i;

/* JADX INFO: renamed from: com.baidu.navisdk.asr.query.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4355a {

    /* JADX INFO: renamed from: c */
    private static C4355a f21343c;

    /* JADX INFO: renamed from: a */
    private final C4359b f21344a;

    /* JADX INFO: renamed from: b */
    private final C4356b f21345b = new C4356b();

    private C4355a(Context context) {
        this.f21344a = new C4359b(context);
    }

    /* JADX INFO: renamed from: a */
    public static C4355a m19359a(Context context) {
        if (f21343c == null) {
            f21343c = new C4355a(context);
        }
        return f21343c;
    }

    /* JADX INFO: renamed from: b */
    private boolean m19360b(String str, C4357c c4357c) {
        EnumC7268i enumC7268i = EnumC7268i.ASR;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNAsrQuery", "matchFreq ,naviCount = " + this.f21344a.m19384d(str) + " dayCount = " + this.f21344a.m19383c(str) + " weekCount = " + this.f21344a.m19385e(str) + " type = " + str + " model = " + c4357c);
        }
        return c4357c != null && this.f21344a.m19384d(str) < c4357c.m19372b() && this.f21344a.m19383c(str) < c4357c.m19371a() && this.f21344a.m19385e(str) < c4357c.m19373c();
    }

    /* JADX INFO: renamed from: c */
    public String m19365c(String str) {
        C4357c c4357cM19369a = this.f21345b.m19369a(str);
        if (c4357cM19369a == null) {
            return "null";
        }
        return c4357cM19369a.m19372b() + JNISearchConst.LAYER_ID_DIVIDER + c4357cM19369a.m19371a() + JNISearchConst.LAYER_ID_DIVIDER + c4357cM19369a.m19373c();
    }

    /* JADX INFO: renamed from: d */
    public boolean m19366d(String str) {
        if (!m19360b(str, this.f21345b.m19369a(str))) {
            return false;
        }
        EnumC7268i enumC7268i = EnumC7268i.ASR;
        if (!enumC7268i.m38120d()) {
            return true;
        }
        enumC7268i.m38122e("BNAsrQuery", "freq match type = " + str);
        return true;
    }

    /* JADX INFO: renamed from: e */
    public boolean m19367e(String str) {
        EnumC7268i enumC7268i = EnumC7268i.ASR;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNAsrQuery", "query ,start type =" + str);
        }
        if (str == null) {
            if (enumC7268i.m38117c()) {
                enumC7268i.m38116c("BNAsrQuery", "query , model = null");
            }
            return false;
        }
        if (!C4342i.m19272a()) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("BNAsrQuery", "query , asr can't work");
            }
            return false;
        }
        if (m19360b(str, this.f21345b.m19369a(str))) {
            return true;
        }
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNAsrQuery", "query , freq not match");
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public void m19368f(String str) {
        this.f21344a.m19382b(str);
    }

    /* JADX INFO: renamed from: a */
    public void m19362a(String str) {
        this.f21344a.m19381a(str);
    }

    /* JADX INFO: renamed from: a */
    public void m19363a(String str, C4357c c4357c) {
        this.f21345b.m19370a(str, c4357c);
    }

    /* JADX INFO: renamed from: a */
    public void m19361a() {
        this.f21344a.m19380a();
    }

    /* JADX INFO: renamed from: b */
    public String m19364b(String str) {
        return this.f21344a.m19384d(str) + JNISearchConst.LAYER_ID_DIVIDER + this.f21344a.m19383c(str) + JNISearchConst.LAYER_ID_DIVIDER + this.f21344a.m19385e(str);
    }
}
