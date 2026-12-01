package com.baidu.navisdk.module.routeresultbase.view.support.module.msg.bean;

import android.text.TextUtils;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: com.baidu.navisdk.module.routeresultbase.view.support.module.msg.bean.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C5317c extends C5316b {

    /* JADX INFO: renamed from: e */
    private final String f25993e;

    /* JADX INFO: renamed from: f */
    private final String f25994f;

    /* JADX INFO: renamed from: g */
    private final boolean f25995g;

    /* JADX INFO: renamed from: h */
    private int f25996h;

    public /* synthetic */ C5317c(int i10, String str, String str2, String str3, boolean z10, int i11, C15509j c15509j) {
        this(i10, str, str2, (i11 & 8) != 0 ? "" : str3, (i11 & 16) != 0 ? false : z10);
    }

    /* JADX INFO: renamed from: e */
    public final int m25393e() {
        return this.f25996h;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m25394f() {
        return this.f25995g;
    }

    /* JADX INFO: renamed from: g */
    public final String m25395g() {
        return this.f25994f;
    }

    /* JADX INFO: renamed from: h */
    public final String m25396h() {
        return this.f25993e;
    }

    public C5317c(int i10, String str, String str2, String str3, boolean z10) {
        super(i10, str);
        this.f25993e = str2;
        this.f25994f = str3;
        this.f25995g = z10;
        this.f25996h = 2;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.START;
    }
}
