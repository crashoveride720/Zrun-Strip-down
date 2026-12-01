package com.baidu.navisdk.comapi.trajectory;

/* JADX INFO: renamed from: com.baidu.navisdk.comapi.trajectory.d */
/* JADX INFO: loaded from: classes2.dex */
public class C4600d {

    /* JADX INFO: renamed from: c */
    private static C4600d f21984c;

    /* JADX INFO: renamed from: a */
    private C4603g f21985a;

    /* JADX INFO: renamed from: b */
    private C4604h f21986b;

    private C4600d() {
        m20642d();
    }

    /* JADX INFO: renamed from: c */
    public static C4600d m20641c() {
        if (f21984c == null) {
            synchronized (C4600d.class) {
                f21984c = new C4600d();
            }
        }
        return f21984c;
    }

    /* JADX INFO: renamed from: d */
    private void m20642d() {
        this.f21985a = new C4603g();
        this.f21986b = new C4604h();
    }

    /* JADX INFO: renamed from: a */
    public final C4603g m20643a() {
        return this.f21985a;
    }

    /* JADX INFO: renamed from: b */
    public final C4604h m20644b() {
        return this.f21986b;
    }
}
