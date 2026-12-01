package com.baidu.navisdk.pronavi.data;

import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.i */
/* JADX INFO: loaded from: classes2.dex */
public class C5453i {

    /* JADX INFO: renamed from: d */
    private int f26578d;

    /* JADX INFO: renamed from: f */
    private int f26580f;

    /* JADX INFO: renamed from: a */
    private String f26575a = "";

    /* JADX INFO: renamed from: b */
    private String f26576b = "";

    /* JADX INFO: renamed from: c */
    private int f26577c = -1;

    /* JADX INFO: renamed from: e */
    private String f26579e = "";

    static {
        new a(null);
    }

    /* JADX INFO: renamed from: a */
    public final void m26351a(String str) {
        str.getClass();
        this.f26579e = str;
    }

    /* JADX INFO: renamed from: b */
    public final void m26354b(String str) {
        str.getClass();
        this.f26575a = str;
    }

    /* JADX INFO: renamed from: c */
    public final void m26356c(String str) {
        str.getClass();
        this.f26576b = str;
    }

    /* JADX INFO: renamed from: d */
    public final String m26357d() {
        return this.f26575a;
    }

    /* JADX INFO: renamed from: e */
    public final String m26358e() {
        return this.f26576b;
    }

    public String toString() {
        return "RGRoutePanelBaseData(uiText='" + this.f26575a + "', uiVoiceText='" + this.f26576b + "', uiEntype=" + this.f26577c + ", uiIconId=" + this.f26578d + ", uiIconUrl='" + this.f26579e + "', uiBaseMapType=" + this.f26580f + ')';
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.i$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: a */
    public final int m26349a() {
        return this.f26580f;
    }

    /* JADX INFO: renamed from: b */
    public final int m26352b() {
        return this.f26577c;
    }

    /* JADX INFO: renamed from: c */
    public final String m26355c() {
        return this.f26579e;
    }

    /* JADX INFO: renamed from: a */
    public final void m26350a(int i10) {
        this.f26580f = i10;
    }

    /* JADX INFO: renamed from: b */
    public final void m26353b(int i10) {
        this.f26577c = i10;
    }
}
