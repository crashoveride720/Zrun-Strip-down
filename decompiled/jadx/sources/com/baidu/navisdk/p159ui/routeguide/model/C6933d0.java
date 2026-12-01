package com.baidu.navisdk.p159ui.routeguide.model;

import android.os.Bundle;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.model.d0 */
/* JADX INFO: loaded from: classes3.dex */
public class C6933d0 {

    /* JADX INFO: renamed from: a */
    private String f33578a;

    /* JADX INFO: renamed from: b */
    private String f33579b;

    /* JADX INFO: renamed from: c */
    private String f33580c;

    /* JADX INFO: renamed from: d */
    private boolean f33581d;

    /* JADX INFO: renamed from: e */
    private int f33582e;

    /* JADX INFO: renamed from: f */
    private int f33583f;

    /* JADX INFO: renamed from: g */
    private String f33584g;

    /* JADX INFO: renamed from: h */
    private String f33585h;

    /* JADX INFO: renamed from: i */
    private boolean f33586i;

    /* JADX INFO: renamed from: j */
    private int f33587j;

    /* JADX INFO: renamed from: k */
    private boolean f33588k;

    /* JADX INFO: renamed from: l */
    private int f33589l;

    /* JADX INFO: renamed from: m */
    private boolean f33590m;

    /* JADX INFO: renamed from: n */
    private int f33591n;

    /* JADX INFO: renamed from: a */
    public static final C6933d0 m36477a(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        C6933d0 c6933d0 = new C6933d0();
        if (bundle.containsKey("jstrBtnTitleKey")) {
            c6933d0.m36484b(bundle.getString("jstrBtnTitleKey", ""));
        }
        if (bundle.containsKey("jstrBtnLabelKey")) {
            c6933d0.m36479a(bundle.getString("jstrBtnLabelKey", ""));
        }
        if (bundle.containsKey("jstrEndInputkey")) {
            c6933d0.m36491d(bundle.getString("jstrEndInputkey", ""));
        }
        if (bundle.containsKey("jstrHasShowPointkey")) {
            c6933d0.m36492d(bundle.getBoolean("jstrHasShowPointkey", false));
        }
        if (bundle.containsKey("jstrPointXKey")) {
            c6933d0.m36490d(bundle.getInt("jstrPointXKey", 0));
        }
        if (bundle.containsKey("jstrPointYKey")) {
            c6933d0.m36494e(bundle.getInt("jstrPointYKey", 0));
        }
        if (bundle.containsKey("jstrUidkey")) {
            c6933d0.m36495e(bundle.getString("jstrUidkey"));
        }
        if (bundle.containsKey("jstrCityNamekey")) {
            c6933d0.m36488c(bundle.getString("jstrCityNamekey"));
        }
        if (bundle.containsKey("jstrHasCityIdkey")) {
            c6933d0.m36489c(bundle.getBoolean("jstrHasCityIdkey", false));
        }
        if (bundle.containsKey("jstrCityIdkey")) {
            c6933d0.m36487c(bundle.getInt("jstrCityIdkey", 0));
        }
        if (bundle.containsKey("jstrHasBorderColor")) {
            c6933d0.m36485b(bundle.getBoolean("jstrHasBorderColor", false));
        }
        if (bundle.containsKey("jstrBorderColor")) {
            c6933d0.m36483b(bundle.getInt("jstrBorderColor", -16776961));
        }
        if (bundle.containsKey("jstrHasBackgroundColor")) {
            c6933d0.m36480a(bundle.getBoolean("jstrHasBackgroundColor", false));
        }
        if (bundle.containsKey("jstrBackgroundColor")) {
            c6933d0.m36478a(bundle.getInt("jstrBackgroundColor", -1));
        }
        return c6933d0;
    }

    /* JADX INFO: renamed from: b */
    public C6933d0 m36484b(String str) {
        this.f33578a = str;
        return this;
    }

    /* JADX INFO: renamed from: c */
    public int m36486c() {
        return this.f33583f;
    }

    /* JADX INFO: renamed from: d */
    public C6933d0 m36491d(String str) {
        this.f33580c = str;
        return this;
    }

    /* JADX INFO: renamed from: e */
    public C6933d0 m36494e(int i10) {
        this.f33583f = i10;
        return this;
    }

    public String toString() {
        return "RGYellowTipPoiReviseModel{btnTitle='" + this.f33578a + ", btnLabel='" + this.f33579b + ", endInput='" + this.f33580c + ", hasShowPoint=" + this.f33581d + ", pointX=" + this.f33582e + ", pointY=" + this.f33583f + ", uid='" + this.f33584g + ", cityName='" + this.f33585h + ", cityId=" + this.f33587j + ", hasCityId=" + this.f33586i + ", hasBorderColor=" + this.f33588k + ", borderColor=" + this.f33589l + ", hasBackgroundColor=" + this.f33590m + ", backgroundColor=" + this.f33591n + '}';
    }

    /* JADX INFO: renamed from: b */
    public int m36482b() {
        return this.f33582e;
    }

    /* JADX INFO: renamed from: c */
    public C6933d0 m36488c(String str) {
        this.f33585h = str;
        return this;
    }

    /* JADX INFO: renamed from: d */
    public C6933d0 m36492d(boolean z10) {
        this.f33581d = z10;
        return this;
    }

    /* JADX INFO: renamed from: e */
    public C6933d0 m36495e(String str) {
        this.f33584g = str;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public C6933d0 m36485b(boolean z10) {
        this.f33588k = z10;
        return this;
    }

    /* JADX INFO: renamed from: c */
    public C6933d0 m36487c(int i10) {
        this.f33587j = i10;
        return this;
    }

    /* JADX INFO: renamed from: d */
    public C6933d0 m36490d(int i10) {
        this.f33582e = i10;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public C6933d0 m36483b(int i10) {
        this.f33589l = i10;
        return this;
    }

    /* JADX INFO: renamed from: c */
    public C6933d0 m36489c(boolean z10) {
        this.f33586i = z10;
        return this;
    }

    /* JADX INFO: renamed from: d */
    public String m36493d() {
        return this.f33584g;
    }

    /* JADX INFO: renamed from: a */
    public C6933d0 m36479a(String str) {
        this.f33579b = str;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public String m36481a() {
        return this.f33580c;
    }

    /* JADX INFO: renamed from: a */
    public C6933d0 m36480a(boolean z10) {
        this.f33590m = z10;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C6933d0 m36478a(int i10) {
        this.f33591n = i10;
        return this;
    }
}
