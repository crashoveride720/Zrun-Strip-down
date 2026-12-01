package com.baidu.navisdk.model.service;

import kotlin.jvm.internal.C15509j;
import org.bouncycastle.jcajce.util.AnnotatedPrivateKey;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.model.service.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C4928a {

    /* JADX INFO: renamed from: e */
    public static final a f23653e = new a(null);

    /* JADX INFO: renamed from: a */
    private int f23654a;

    /* JADX INFO: renamed from: b */
    private int f23655b;

    /* JADX INFO: renamed from: c */
    private int f23656c;

    /* JADX INFO: renamed from: d */
    private int f23657d;

    public /* synthetic */ C4928a(int i10, int i11, int i12, int i13, int i14, C15509j c15509j) {
        this((i14 & 1) != 0 ? 1 : i10, (i14 & 2) != 0 ? 0 : i11, (i14 & 4) != 0 ? 0 : i12, (i14 & 8) != 0 ? 0 : i13);
    }

    /* JADX INFO: renamed from: a */
    public final String m22531a() {
        StringBuilder sb2 = new StringBuilder();
        int i10 = this.f23655b;
        if (i10 == 0 || i10 == 32) {
            return sb2.toString();
        }
        if (m22532a(1)) {
            sb2.append("中石化");
        }
        if (m22532a(2)) {
            sb2.append("中石油");
        }
        if (m22532a(4)) {
            sb2.append("中海油");
        }
        if (m22532a(8)) {
            sb2.append("道达尔");
        }
        if (m22532a(16)) {
            sb2.append("壳牌");
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: b */
    public final String m22533b() {
        StringBuilder sb2 = new StringBuilder();
        int i10 = this.f23656c;
        if (i10 == 0 || i10 == 8192) {
            return sb2.toString();
        }
        if (m22534b(1)) {
            sb2.append("89#");
        }
        if (m22534b(2)) {
            sb2.append("92#");
        }
        if (m22534b(4)) {
            sb2.append("95#");
        }
        if (m22534b(8)) {
            sb2.append("98#");
        }
        if (m22534b(16)) {
            sb2.append("e90");
        }
        if (m22534b(32)) {
            sb2.append("e93");
        }
        if (m22534b(64)) {
            sb2.append("e95");
        }
        if (m22534b(128)) {
            sb2.append("e97");
        }
        if (m22534b(256)) {
            sb2.append("M15甲醇");
        }
        if (m22534b(512)) {
            sb2.append("M20甲醇");
        }
        if (m22534b(1024)) {
            sb2.append("M30甲醇");
        }
        if (m22534b(2048)) {
            sb2.append("M85甲醇");
        }
        if (m22534b(4096)) {
            sb2.append("柴油");
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: c */
    public final void m22535c(int i10) {
        this.f23655b = i10;
    }

    /* JADX INFO: renamed from: d */
    public final void m22536d(int i10) {
        this.f23657d = i10;
    }

    /* JADX INFO: renamed from: e */
    public final void m22537e(int i10) {
        this.f23656c = i10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4928a)) {
            return false;
        }
        C4928a c4928a = (C4928a) obj;
        return this.f23654a == c4928a.f23654a && this.f23655b == c4928a.f23655b && this.f23656c == c4928a.f23656c && this.f23657d == c4928a.f23657d;
    }

    /* JADX INFO: renamed from: f */
    public final void m22538f(int i10) {
        this.f23654a = i10;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.f23654a) * 31) + Integer.hashCode(this.f23655b)) * 31) + Integer.hashCode(this.f23656c)) * 31) + Integer.hashCode(this.f23657d);
    }

    public String toString() {
        return "ServiceGasInfo(stationStatus=" + this.f23654a + ", brand=" + this.f23655b + ", label=" + this.f23656c + ", gasType=" + this.f23657d + ')';
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.model.service.a$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C4928a m22539a(JSONObject jSONObject) {
            jSONObject.getClass();
            C4928a c4928a = new C4928a(0, 0, 0, 0, 15, null);
            c4928a.m22538f(jSONObject.optInt("stationStatus", 1));
            c4928a.m22535c(jSONObject.optInt("brand", 0));
            c4928a.m22537e(jSONObject.optInt(AnnotatedPrivateKey.LABEL, 0));
            c4928a.m22536d(jSONObject.optInt("gasType", 0));
            return c4928a;
        }

        private a() {
        }
    }

    public C4928a(int i10, int i11, int i12, int i13) {
        this.f23654a = i10;
        this.f23655b = i11;
        this.f23656c = i12;
        this.f23657d = i13;
    }

    public C4928a() {
        this(0, 0, 0, 0, 15, null);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m22532a(int i10) {
        return (this.f23655b & i10) == i10;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m22534b(int i10) {
        return (this.f23656c & i10) == i10;
    }
}
