package com.baidu.navisdk.p159ui.routeguide.model;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.model.w */
/* JADX INFO: loaded from: classes3.dex */
public class C6952w {

    /* JADX INFO: renamed from: a */
    private String f33843a;

    /* JADX INFO: renamed from: b */
    private boolean f33844b;

    public C6952w(String str, boolean z10) {
        this.f33843a = str;
        this.f33844b = z10;
    }

    /* JADX INFO: renamed from: a */
    public String m36839a() {
        return this.f33843a;
    }

    /* JADX INFO: renamed from: b */
    public boolean m36841b() {
        return this.f33844b;
    }

    public String toString() {
        return "RGRepeatBroadcastModel{speechIdStr='" + this.f33843a + "', isPlayEnd=" + this.f33844b + '}';
    }

    /* JADX INFO: renamed from: a */
    public void m36840a(boolean z10) {
        this.f33844b = z10;
    }
}
