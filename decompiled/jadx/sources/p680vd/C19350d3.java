package p680vd;

import ae.C0195o;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: vd.d3 */
/* JADX INFO: loaded from: classes3.dex */
public final class C19350d3 {

    /* JADX INFO: renamed from: g */
    public String f97765g;

    /* JADX INFO: renamed from: i */
    public String f97767i;

    /* JADX INFO: renamed from: j */
    public String f97768j;

    /* JADX INFO: renamed from: l */
    public boolean f97770l;

    /* JADX INFO: renamed from: m */
    public String f97771m;

    /* JADX INFO: renamed from: o */
    public long f97773o;

    /* JADX INFO: renamed from: a */
    public final HashSet f97759a = new HashSet();

    /* JADX INFO: renamed from: b */
    public final Bundle f97760b = new Bundle();

    /* JADX INFO: renamed from: c */
    public final HashMap f97761c = new HashMap();

    /* JADX INFO: renamed from: d */
    public final HashSet f97762d = new HashSet();

    /* JADX INFO: renamed from: e */
    public final Bundle f97763e = new Bundle();

    /* JADX INFO: renamed from: f */
    public final HashSet f97764f = new HashSet();

    /* JADX INFO: renamed from: h */
    public final List f97766h = new ArrayList();

    /* JADX INFO: renamed from: k */
    public int f97769k = -1;

    /* JADX INFO: renamed from: n */
    public int f97772n = 60000;

    /* JADX INFO: renamed from: A */
    public final /* synthetic */ String m93480A() {
        return this.f97767i;
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String m93481a() {
        return this.f97768j;
    }

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int m93482b() {
        return this.f97769k;
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ boolean m93483c() {
        return this.f97770l;
    }

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String m93484d() {
        return this.f97771m;
    }

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int m93485e() {
        return this.f97772n;
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ long m93486f() {
        return this.f97773o;
    }

    /* JADX INFO: renamed from: g */
    public final void m93487g(String str) {
        this.f97759a.add(str);
    }

    /* JADX INFO: renamed from: h */
    public final void m93488h(Class cls, Bundle bundle) {
        this.f97760b.putBundle(cls.getName(), bundle);
    }

    /* JADX INFO: renamed from: i */
    public final void m93489i(String str) {
        this.f97762d.add(str);
    }

    /* JADX INFO: renamed from: j */
    public final void m93490j(String str) {
        this.f97762d.remove("B3EEABB8EE11C2BE770B684D95219ECB");
    }

    /* JADX INFO: renamed from: k */
    public final void m93491k(String str) {
        this.f97765g = str;
    }

    /* JADX INFO: renamed from: l */
    public final void m93492l(List list) {
        List list2 = this.f97766h;
        list2.clear();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (TextUtils.isEmpty(str)) {
                C0195o.m907f("neighboring content URL should not be null or empty");
            } else {
                list2.add(str);
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m93493m(String str) {
        this.f97767i = str;
    }

    /* JADX INFO: renamed from: n */
    public final void m93494n(String str) {
        this.f97768j = str;
    }

    @Deprecated
    /* JADX INFO: renamed from: o */
    public final void m93495o(boolean z10) {
        this.f97769k = z10 ? 1 : 0;
    }

    /* JADX INFO: renamed from: p */
    public final void m93496p(String str, String str2) {
        this.f97763e.putString(str, str2);
    }

    /* JADX INFO: renamed from: q */
    public final void m93497q(String str) {
        this.f97764f.add(str);
    }

    @Deprecated
    /* JADX INFO: renamed from: r */
    public final void m93498r(boolean z10) {
        this.f97770l = z10;
    }

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ HashSet m93499s() {
        return this.f97759a;
    }

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ Bundle m93500t() {
        return this.f97760b;
    }

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ HashMap m93501u() {
        return this.f97761c;
    }

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ HashSet m93502v() {
        return this.f97762d;
    }

    /* JADX INFO: renamed from: w */
    public final /* synthetic */ Bundle m93503w() {
        return this.f97763e;
    }

    /* JADX INFO: renamed from: x */
    public final /* synthetic */ HashSet m93504x() {
        return this.f97764f;
    }

    /* JADX INFO: renamed from: y */
    public final /* synthetic */ String m93505y() {
        return this.f97765g;
    }

    /* JADX INFO: renamed from: z */
    public final /* synthetic */ List m93506z() {
        return this.f97766h;
    }
}
