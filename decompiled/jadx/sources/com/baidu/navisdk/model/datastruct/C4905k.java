package com.baidu.navisdk.model.datastruct;

import android.os.Bundle;
import android.text.TextUtils;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: com.baidu.navisdk.model.datastruct.k */
/* JADX INFO: loaded from: classes2.dex */
public final class C4905k {

    /* JADX INFO: renamed from: f */
    public static final a f23352f = new a(null);

    /* JADX INFO: renamed from: a */
    private String f23353a;

    /* JADX INFO: renamed from: b */
    private String f23354b;

    /* JADX INFO: renamed from: c */
    private int f23355c;

    /* JADX INFO: renamed from: d */
    private int f23356d;

    /* JADX INFO: renamed from: e */
    private int f23357e = 1;

    /* JADX INFO: renamed from: a */
    public final String m22368a() {
        return this.f23354b;
    }

    /* JADX INFO: renamed from: b */
    public final void m22373b(String str) {
        this.f23353a = str;
    }

    /* JADX INFO: renamed from: c */
    public final int m22374c() {
        return this.f23356d;
    }

    /* JADX INFO: renamed from: d */
    public final int m22376d() {
        return this.f23357e;
    }

    /* JADX INFO: renamed from: e */
    public final String m22377e() {
        return this.f23353a;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.model.datastruct.k$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C4905k m22378a(Bundle bundle) {
            if (bundle == null) {
                return null;
            }
            C4905k c4905k = new C4905k();
            c4905k.m22370a(bundle.getString("addr"));
            c4905k.m22369a(bundle.getInt("LLx"));
            c4905k.m22372b(bundle.getInt("LLy"));
            c4905k.m22373b(bundle.getString("uid"));
            c4905k.m22375c(TextUtils.equals(bundle.getString("type"), "home") ? 1 : 2);
            if (c4905k.m22371b() <= 0 || c4905k.m22374c() <= 0) {
                return null;
            }
            return c4905k;
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m22370a(String str) {
        this.f23354b = str;
    }

    /* JADX INFO: renamed from: b */
    public final int m22371b() {
        return this.f23355c;
    }

    /* JADX INFO: renamed from: c */
    public final void m22375c(int i10) {
        this.f23357e = i10;
    }

    /* JADX INFO: renamed from: a */
    public final void m22369a(int i10) {
        this.f23355c = i10;
    }

    /* JADX INFO: renamed from: b */
    public final void m22372b(int i10) {
        this.f23356d = i10;
    }
}
