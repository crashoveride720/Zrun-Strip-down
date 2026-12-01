package com.baidu.navisdk.p159ui.video;

import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.video.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C7094a {

    /* JADX INFO: renamed from: a */
    private String f34590a;

    /* JADX INFO: renamed from: b */
    private String f34591b;

    /* JADX INFO: renamed from: c */
    private int f34592c;

    /* JADX INFO: renamed from: d */
    private boolean f34593d;

    /* JADX INFO: renamed from: e */
    private boolean f34594e;

    /* JADX INFO: renamed from: f */
    private boolean f34595f;

    public C7094a(String str) {
        str.getClass();
        this.f34590a = str;
        this.f34591b = "";
        this.f34593d = true;
    }

    /* JADX INFO: renamed from: a */
    public final void m37863a(String str) {
        str.getClass();
        this.f34591b = str;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m37867b() {
        return this.f34593d;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m37869c() {
        return this.f34595f;
    }

    /* JADX INFO: renamed from: d */
    public final int m37870d() {
        return this.f34592c;
    }

    /* JADX INFO: renamed from: e */
    public final String m37871e() {
        return this.f34591b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C7094a) && C15526s.m79938b(this.f34590a, ((C7094a) obj).f34590a);
    }

    /* JADX INFO: renamed from: f */
    public final String m37872f() {
        return this.f34590a;
    }

    public int hashCode() {
        return this.f34590a.hashCode();
    }

    public String toString() {
        return "BNVideoModel(url=" + this.f34590a + ')';
    }

    /* JADX INFO: renamed from: b */
    public final void m37866b(boolean z10) {
        this.f34593d = z10;
    }

    /* JADX INFO: renamed from: c */
    public final void m37868c(boolean z10) {
        this.f34595f = z10;
    }

    /* JADX INFO: renamed from: a */
    public final void m37862a(int i10) {
        this.f34592c = i10;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m37865a() {
        return this.f34594e;
    }

    /* JADX INFO: renamed from: a */
    public final void m37864a(boolean z10) {
        this.f34594e = z10;
    }
}
