package com.baidu.navisdk.pronavi.data;

import com.baidu.navisdk.module.pronavi.InterfaceC5235c;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5439a {

    /* JADX INFO: renamed from: a */
    private int f26500a;

    /* JADX INFO: renamed from: b */
    private String f26501b;

    /* JADX INFO: renamed from: c */
    private InterfaceC5235c f26502c;

    public C5439a(int i10, String str, InterfaceC5235c interfaceC5235c) {
        str.getClass();
        this.f26500a = i10;
        this.f26501b = str;
        this.f26502c = interfaceC5235c;
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC5235c m26235a() {
        return this.f26502c;
    }

    /* JADX INFO: renamed from: b */
    public final String m26236b() {
        return this.f26501b;
    }

    /* JADX INFO: renamed from: c */
    public final int m26237c() {
        return this.f26500a;
    }

    public String toString() {
        return "RGBottomStatusData(showType=" + this.f26500a + ", showText='" + this.f26501b + "', loadingCallback=" + this.f26502c + ')';
    }
}
