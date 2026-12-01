package com.baidu.navisdk.pronavi.data;

import android.os.Bundle;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.j */
/* JADX INFO: loaded from: classes2.dex */
public final class C5454j extends C5453i {

    /* JADX INFO: renamed from: j */
    public static final a f26581j = new a(null);

    /* JADX INFO: renamed from: g */
    private int f26582g;

    /* JADX INFO: renamed from: h */
    private int f26583h;

    /* JADX INFO: renamed from: i */
    private int f26584i;

    /* JADX INFO: renamed from: c */
    public final void m26359c(int i10) {
        this.f26583h = i10;
    }

    /* JADX INFO: renamed from: d */
    public final void m26360d(int i10) {
        this.f26582g = i10;
    }

    /* JADX INFO: renamed from: e */
    public final void m26361e(int i10) {
        this.f26584i = i10;
    }

    /* JADX INFO: renamed from: f */
    public final int m26362f() {
        return this.f26583h;
    }

    /* JADX INFO: renamed from: g */
    public final int m26363g() {
        return this.f26584i;
    }

    @Override // com.baidu.navisdk.pronavi.data.C5453i
    public String toString() {
        return "RGRoutePanelSwitchRouteData(uiSwitchType=" + this.f26582g + ", uiSubType=" + this.f26583h + ", uiUpdateRouteSource=" + this.f26584i + ") " + super.toString();
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.j$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C5454j m26364a(Bundle bundle) {
            bundle.getClass();
            C5454j c5454j = new C5454j();
            String string = bundle.getString("usUITxt", "");
            string.getClass();
            c5454j.m26354b(string);
            String string2 = bundle.getString("usVoiceTxt", "");
            string2.getClass();
            c5454j.m26356c(string2);
            c5454j.m26353b(bundle.getInt("enType", -1));
            c5454j.m26350a(bundle.getInt("enBaseMapType", 0));
            c5454j.m26360d(bundle.getInt("enSwitchType", 0));
            String string3 = bundle.getString("usIconUrl", "");
            string3.getClass();
            c5454j.m26351a(string3);
            c5454j.m26359c(bundle.getInt("subType", 0));
            c5454j.m26361e(bundle.getInt("enUpdateRouteSource", 0));
            return c5454j;
        }

        private a() {
        }
    }
}
