package com.baidu.navisdk.model.datastruct.chargestation;

import android.os.Bundle;
import com.baidu.navisdk.comapi.routeguide.RouteGuideParams;
import com.baidu.navisdk.model.datastruct.C4873b;
import com.baidu.nplatform.comapi.basestruct.C7505c;
import java.util.ArrayList;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: com.baidu.navisdk.model.datastruct.chargestation.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C4877a {

    /* JADX INFO: renamed from: l */
    public static final a f23081l = new a(null);

    /* JADX INFO: renamed from: b */
    private C4873b f23083b;

    /* JADX INFO: renamed from: e */
    private int f23086e;

    /* JADX INFO: renamed from: f */
    private int f23087f;

    /* JADX INFO: renamed from: h */
    private int f23089h;

    /* JADX INFO: renamed from: j */
    private C7505c f23091j;

    /* JADX INFO: renamed from: k */
    private int f23092k;

    /* JADX INFO: renamed from: a */
    private String f23082a = "77778888";

    /* JADX INFO: renamed from: c */
    private int f23084c = -1;

    /* JADX INFO: renamed from: d */
    private int f23085d = -1;

    /* JADX INFO: renamed from: g */
    private ArrayList<String> f23088g = new ArrayList<>();

    /* JADX INFO: renamed from: i */
    private final ArrayList<C7505c> f23090i = new ArrayList<>();

    /* JADX INFO: renamed from: a */
    public final void m22057a(String str) {
        str.getClass();
        this.f23082a = str;
    }

    /* JADX INFO: renamed from: b */
    public final void m22059b(int i10) {
        this.f23085d = i10;
    }

    /* JADX INFO: renamed from: c */
    public final int m22060c() {
        return this.f23085d;
    }

    /* JADX INFO: renamed from: d */
    public final void m22063d(int i10) {
        this.f23084c = i10;
    }

    /* JADX INFO: renamed from: e */
    public final int m22064e() {
        return this.f23084c;
    }

    /* JADX INFO: renamed from: f */
    public final int m22066f() {
        return this.f23089h;
    }

    /* JADX INFO: renamed from: g */
    public final String m22067g() {
        return this.f23082a;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("CsBubble(uid='");
        sb2.append(this.f23082a);
        sb2.append("', mapGData=");
        sb2.append(this.f23083b);
        sb2.append(", startLinkIdx=");
        sb2.append(this.f23084c);
        sb2.append(", endLindIdx=");
        sb2.append(this.f23085d);
        sb2.append(", startDist=");
        sb2.append(this.f23086e);
        sb2.append(", endDist=");
        sb2.append(this.f23087f);
        sb2.append(", contents=");
        sb2.append(this.f23088g);
        sb2.append(", type=");
        sb2.append(this.f23089h);
        sb2.append(", shapePointListSize=");
        sb2.append(this.f23090i.size());
        sb2.append(", startPoint=");
        C7505c c7505c = null;
        sb2.append(this.f23090i.size() > 0 ? this.f23090i.get(0) : null);
        sb2.append(", endPoint=");
        if (this.f23090i.size() > 0) {
            ArrayList<C7505c> arrayList = this.f23090i;
            c7505c = arrayList.get(arrayList.size() - 1);
        }
        sb2.append(c7505c);
        sb2.append(", middlePoint=");
        sb2.append(this.f23091j);
        sb2.append(", roadPatternID=");
        sb2.append(this.f23092k);
        sb2.append(')');
        return sb2.toString();
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.model.datastruct.chargestation.a$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C4877a m22068a(Bundle bundle) {
            if (bundle == null) {
                return null;
            }
            C4877a c4877a = new C4877a();
            c4877a.m22063d(bundle.getInt("start_link_idx", 0));
            c4877a.m22059b(bundle.getInt("end_link_idx", 0));
            c4877a.m22061c(bundle.getInt(RouteGuideParams.RGKey.SimpleGuideInfo.StartDist, 0));
            c4877a.m22056a(bundle.getInt("end_dist", 0));
            c4877a.m22065e(bundle.getInt("type", 0));
            c4877a.m22057a(c4877a.m22067g() + '_' + c4877a.m22064e() + '_' + c4877a.m22060c());
            return c4877a;
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: b */
    public final int m22058b() {
        return this.f23087f;
    }

    /* JADX INFO: renamed from: c */
    public final void m22061c(int i10) {
        this.f23086e = i10;
    }

    /* JADX INFO: renamed from: d */
    public final int m22062d() {
        return this.f23086e;
    }

    /* JADX INFO: renamed from: e */
    public final void m22065e(int i10) {
        this.f23089h = i10;
    }

    /* JADX INFO: renamed from: a */
    public final void m22056a(int i10) {
        this.f23087f = i10;
    }

    /* JADX INFO: renamed from: a */
    public final ArrayList<String> m22055a() {
        return this.f23088g;
    }
}
