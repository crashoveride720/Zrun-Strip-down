package com.baidu.navisdk.framework.interfaces.pronavi.p127hd;

import android.text.TextUtils;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: com.baidu.navisdk.framework.interfaces.pronavi.hd.c */
/* JADX INFO: loaded from: classes2.dex */
public class C4723c {

    /* JADX INFO: renamed from: a */
    public int f22387a;

    /* JADX INFO: renamed from: b */
    private String f22388b;

    /* JADX INFO: renamed from: c */
    public int f22389c;

    /* JADX INFO: renamed from: d */
    public int f22390d;

    /* JADX INFO: renamed from: e */
    public int f22391e;

    /* JADX INFO: renamed from: f */
    public int f22392f;

    /* JADX INFO: renamed from: g */
    public int f22393g;

    public C4723c(int i10, String str) {
        str.getClass();
        this.f22387a = i10;
        this.f22388b = str;
        if (TextUtils.isEmpty(str)) {
            int i11 = this.f22387a;
            this.f22388b = i11 != 1 ? i11 != 2 ? i11 != 3 ? "Other" : "NormalLaneHD" : "ArNavi" : "HDNavi";
        }
    }

    /* JADX INFO: renamed from: a */
    public final int m21264a(boolean z10) {
        if (m21268c()) {
            return 14;
        }
        return mo21266b(z10);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m21267b() {
        return this.f22387a == 1;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m21269c(boolean z10) {
        if (m21268c()) {
            return true;
        }
        return mo21270d(z10);
    }

    /* JADX INFO: renamed from: d */
    public boolean mo21270d(boolean z10) {
        return true;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m21271e(boolean z10) {
        if (m21268c()) {
            return false;
        }
        return m21272f(z10);
    }

    /* JADX INFO: renamed from: f */
    public boolean m21272f(boolean z10) {
        return false;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m21273g(boolean z10) {
        if (m21268c()) {
            return false;
        }
        return mo21274h(z10);
    }

    /* JADX INFO: renamed from: h */
    public boolean mo21274h(boolean z10) {
        return false;
    }

    public String toString() {
        return "RGHDUiSwitchParams{name=" + this.f22388b + ", uiSwitchNaviType=" + this.f22387a + ", uiState=" + this.f22389c + ", portraitMultiMapViewHeight=" + this.f22390d + ", landMultiMapViewHeight=" + this.f22391e + '}';
    }

    /* JADX INFO: renamed from: b */
    public int mo21266b(boolean z10) {
        return 14;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m21268c() {
        int i10 = this.f22389c;
        return i10 == 0 || i10 == -1;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m21265a() {
        return this.f22389c == 2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C4723c() {
        this(0, null, 3, 0 == true ? 1 : 0);
    }

    public /* synthetic */ C4723c(int i10, String str, int i11, C15509j c15509j) {
        this((i11 & 1) != 0 ? 0 : i10, (i11 & 2) != 0 ? "" : str);
    }
}
