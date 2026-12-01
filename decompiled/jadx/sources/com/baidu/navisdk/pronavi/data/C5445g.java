package com.baidu.navisdk.pronavi.data;

import android.os.Bundle;
import com.baidu.navisdk.util.common.EnumC7268i;
import java.util.ArrayList;
import kotlin.jvm.internal.C15509j;
import p687vo.C19614g0;
import p765yn.C20803r;
import p765yn.C20808w;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C5445g {

    /* JADX INFO: renamed from: e */
    public static final a f26530e = new a(null);

    /* JADX INFO: renamed from: a */
    private int f26531a;

    /* JADX INFO: renamed from: b */
    private String f26532b;

    /* JADX INFO: renamed from: c */
    private String f26533c;

    /* JADX INFO: renamed from: d */
    private ArrayList<String> f26534d;

    /* JADX INFO: renamed from: a */
    public final void m26283a(int i10) {
        this.f26531a = i10;
    }

    /* JADX INFO: renamed from: b */
    public final C5452h m26286b(int i10) {
        return new C5452h(this.f26534d, this.f26531a * 1000, i10);
    }

    /* JADX INFO: renamed from: c */
    public final ArrayList<String> m26289c() {
        return this.f26534d;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m26290d() {
        String str = this.f26532b;
        if (str != null && !C19614g0.m93923o0(str)) {
            return true;
        }
        ArrayList<String> arrayList = this.f26534d;
        return (arrayList == null || arrayList.isEmpty()) ? false : true;
    }

    public String toString() {
        return "RGRoadNameHighwayData(showTime=" + this.f26531a + ", roadName=" + this.f26532b + ", playText=" + this.f26533c + ", showTextArr=" + this.f26534d + ')';
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.g$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C5445g m26292a(Bundle bundle) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGRoadNameHighwayData", "createFromBundle--> bundle:" + bundle);
            }
            if (bundle == null) {
                return null;
            }
            C5445g c5445g = new C5445g();
            c5445g.m26283a(bundle.getInt("showTime", 0));
            c5445g.m26288b(bundle.getString("roadName", ""));
            c5445g.m26284a(bundle.getString("playText", ""));
            String[] stringArray = bundle.getStringArray("showText");
            if (stringArray != null) {
                c5445g.m26285a(new ArrayList<>(stringArray.length));
                ArrayList<String> arrayListM26289c = c5445g.m26289c();
                if (arrayListM26289c != null) {
                    C20808w.m97741B(arrayListM26289c, stringArray);
                }
            }
            return c5445g;
        }

        private a() {
        }

        /* JADX INFO: renamed from: a */
        public final C5445g m26291a() {
            C5445g c5445g = new C5445g();
            c5445g.m26283a(3);
            c5445g.m26288b("测试高速");
            c5445g.m26284a("您已进入测试高速,广东智慧高速为您提供智能出行服务");
            c5445g.m26285a(C20803r.m97720g("智慧高速", "交通集团"));
            return c5445g;
        }
    }

    /* JADX INFO: renamed from: a */
    public final String m26282a() {
        return this.f26533c;
    }

    /* JADX INFO: renamed from: a */
    public final void m26284a(String str) {
        this.f26533c = str;
    }

    /* JADX INFO: renamed from: a */
    public final void m26285a(ArrayList<String> arrayList) {
        this.f26534d = arrayList;
    }

    /* JADX INFO: renamed from: b */
    public final void m26288b(String str) {
        this.f26532b = str;
    }

    /* JADX INFO: renamed from: b */
    public final String m26287b() {
        return this.f26532b;
    }
}
