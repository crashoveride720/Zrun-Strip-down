package com.baidu.platform.comapi.wnplatform;

import com.baidu.platform.comapi.walknavi.C7699b;

/* JADX INFO: loaded from: classes3.dex */
public class WorkModeConfig {

    /* JADX INFO: renamed from: a */
    private int f37991a;

    /* JADX INFO: renamed from: b */
    private int f37992b;

    /* JADX INFO: renamed from: c */
    private int f37993c;

    /* JADX INFO: renamed from: d */
    private boolean f37994d;

    /* JADX INFO: renamed from: e */
    private int f37995e;

    public static class EngineNavMode {
    }

    public static class EngineNaviScene {
    }

    public static class ExtraWorkMode {
    }

    public static class GpsRecordStatus {
    }

    public static class Holder {

        /* JADX INFO: renamed from: a */
        static final WorkModeConfig f37996a = new WorkModeConfig();
    }

    public static class LaunchFroms {
    }

    public static class SDKNaviType {
    }

    private WorkModeConfig() {
        this.f37995e = 0;
    }

    /* JADX INFO: renamed from: b */
    public static WorkModeConfig m41893b() {
        return Holder.f37996a;
    }

    /* JADX INFO: renamed from: a */
    public void m41895a(int i10) {
        this.f37992b = i10;
        if (m41893b().m41905i()) {
            return;
        }
        this.f37992b &= -5;
    }

    /* JADX INFO: renamed from: c */
    public void m41899c(int i10) {
        this.f37991a = i10;
    }

    /* JADX INFO: renamed from: d */
    public boolean m41900d() {
        return (this.f37992b & 2) == 2;
    }

    /* JADX INFO: renamed from: e */
    public boolean m41901e() {
        int i10 = this.f37991a;
        return i10 == 1 || i10 == 2;
    }

    /* JADX INFO: renamed from: f */
    public boolean m41902f() {
        return (this.f37992b & 4) == 4;
    }

    /* JADX INFO: renamed from: g */
    public boolean m41903g() {
        return (this.f37992b & 16) == 16;
    }

    /* JADX INFO: renamed from: h */
    public boolean m41904h() {
        return (this.f37992b & 1) == 1;
    }

    /* JADX INFO: renamed from: i */
    public boolean m41905i() {
        return this.f37994d;
    }

    /* JADX INFO: renamed from: j */
    public boolean m41906j() {
        return this.f37991a == 0;
    }

    /* JADX INFO: renamed from: b */
    public void m41897b(int i10) {
        this.f37993c = i10;
    }

    /* JADX INFO: renamed from: c */
    public int m41898c() {
        return this.f37993c;
    }

    /* JADX INFO: renamed from: a */
    public int m41894a() {
        return this.f37992b;
    }

    /* JADX INFO: renamed from: a */
    public void m41896a(boolean z10) {
        this.f37994d = z10;
        C7699b.m41013m().m41116r().m41947f(z10);
    }
}
