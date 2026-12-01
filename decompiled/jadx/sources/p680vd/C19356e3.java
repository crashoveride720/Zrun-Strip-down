package p680vd;

import ae.C0186f;
import android.content.Context;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import p515od.C16765r;

/* JADX INFO: renamed from: vd.e3 */
/* JADX INFO: loaded from: classes3.dex */
public final class C19356e3 {

    /* JADX INFO: renamed from: a */
    public final String f97776a;

    /* JADX INFO: renamed from: b */
    public final List f97777b;

    /* JADX INFO: renamed from: c */
    public final Set f97778c;

    /* JADX INFO: renamed from: d */
    public final Bundle f97779d;

    /* JADX INFO: renamed from: e */
    public final String f97780e;

    /* JADX INFO: renamed from: f */
    public final String f97781f;

    /* JADX INFO: renamed from: g */
    public final int f97782g;

    /* JADX INFO: renamed from: h */
    public final Set f97783h;

    /* JADX INFO: renamed from: i */
    public final Bundle f97784i;

    /* JADX INFO: renamed from: j */
    public final Set f97785j;

    /* JADX INFO: renamed from: k */
    public final boolean f97786k;

    /* JADX INFO: renamed from: l */
    public final String f97787l;

    /* JADX INFO: renamed from: m */
    public final int f97788m;

    /* JADX INFO: renamed from: n */
    public long f97789n = 0;

    /* JADX INFO: renamed from: o */
    public long f97790o;

    public C19356e3(C19350d3 c19350d3) {
        this.f97790o = 0L;
        this.f97776a = c19350d3.m93505y();
        this.f97777b = c19350d3.m93506z();
        this.f97778c = Collections.unmodifiableSet(c19350d3.m93499s());
        this.f97779d = c19350d3.m93500t();
        Collections.unmodifiableMap(c19350d3.m93501u());
        this.f97780e = c19350d3.m93480A();
        this.f97781f = c19350d3.m93481a();
        this.f97782g = c19350d3.m93482b();
        this.f97783h = Collections.unmodifiableSet(c19350d3.m93502v());
        this.f97784i = c19350d3.m93503w();
        this.f97785j = Collections.unmodifiableSet(c19350d3.m93504x());
        this.f97786k = c19350d3.m93483c();
        this.f97787l = c19350d3.m93484d();
        this.f97788m = c19350d3.m93485e();
        this.f97790o = c19350d3.m93486f();
    }

    /* JADX INFO: renamed from: a */
    public final String m93508a() {
        return this.f97776a;
    }

    /* JADX INFO: renamed from: b */
    public final List m93509b() {
        return new ArrayList(this.f97777b);
    }

    /* JADX INFO: renamed from: c */
    public final Set m93510c() {
        return this.f97778c;
    }

    /* JADX INFO: renamed from: d */
    public final Bundle m93511d(Class cls) {
        return this.f97779d.getBundle(cls.getName());
    }

    /* JADX INFO: renamed from: e */
    public final String m93512e() {
        return this.f97780e;
    }

    /* JADX INFO: renamed from: f */
    public final String m93513f() {
        return this.f97781f;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m93514g(Context context) {
        C16765r c16765rM93571i = C19416o3.m93563e().m93571i();
        C19466x.m93622a();
        Set set = this.f97783h;
        String strM855f = C0186f.m855f(context);
        return set.contains(strM855f) || c16765rM93571i.m83924e().contains(strM855f);
    }

    /* JADX INFO: renamed from: h */
    public final Bundle m93515h() {
        return this.f97779d;
    }

    /* JADX INFO: renamed from: i */
    public final int m93516i() {
        return this.f97782g;
    }

    /* JADX INFO: renamed from: j */
    public final Bundle m93517j() {
        return this.f97784i;
    }

    /* JADX INFO: renamed from: k */
    public final Set m93518k() {
        return this.f97785j;
    }

    @Deprecated
    /* JADX INFO: renamed from: l */
    public final boolean m93519l() {
        return this.f97786k;
    }

    /* JADX INFO: renamed from: m */
    public final String m93520m() {
        return this.f97787l;
    }

    /* JADX INFO: renamed from: n */
    public final int m93521n() {
        return this.f97788m;
    }

    /* JADX INFO: renamed from: o */
    public final void m93522o(long j10) {
        this.f97789n = j10;
    }

    /* JADX INFO: renamed from: p */
    public final long m93523p() {
        return this.f97789n;
    }

    /* JADX INFO: renamed from: q */
    public final long m93524q() {
        return this.f97790o;
    }
}
