package com.baidu.navisdk.pronavi.p154ui.lightfeedback;

import java.util.List;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import p687vo.C19614g0;
import p765yn.C20803r;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.lightfeedback.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C6221d {

    /* JADX INFO: renamed from: a */
    private String f28943a;

    /* JADX INFO: renamed from: b */
    private String f28944b;

    /* JADX INFO: renamed from: c */
    private List<C6218a> f28945c;

    /* JADX INFO: renamed from: d */
    private int f28946d;

    /* JADX INFO: renamed from: e */
    private boolean f28947e;

    /* JADX INFO: renamed from: f */
    private InterfaceC6219b f28948f;

    /* JADX INFO: renamed from: g */
    private C6222e f28949g;

    /* JADX INFO: renamed from: h */
    private int f28950h;

    public /* synthetic */ C6221d(String str, String str2, List list, int i10, boolean z10, InterfaceC6219b interfaceC6219b, C6222e c6222e, int i11, int i12, C15509j c15509j) {
        this((i12 & 1) != 0 ? "" : str, (i12 & 2) != 0 ? "" : str2, (i12 & 4) != 0 ? C20803r.m97725l() : list, (i12 & 8) != 0 ? 0 : i10, (i12 & 16) != 0 ? true : z10, (i12 & 32) != 0 ? null : interfaceC6219b, (i12 & 64) != 0 ? null : c6222e, (i12 & 128) != 0 ? 0 : i11);
    }

    /* JADX INFO: renamed from: a */
    public final void m30369a(String str) {
        str.getClass();
        this.f28944b = str;
    }

    /* JADX INFO: renamed from: b */
    public final List<C6218a> m30372b() {
        return this.f28945c;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m30374c() {
        return this.f28947e;
    }

    /* JADX INFO: renamed from: d */
    public final InterfaceC6219b m30375d() {
        return this.f28948f;
    }

    /* JADX INFO: renamed from: e */
    public final String m30376e() {
        return this.f28944b;
    }

    public boolean equals(Object obj) {
        if ((obj instanceof C6221d) && !C19614g0.m93923o0(this.f28943a)) {
            C6221d c6221d = (C6221d) obj;
            if (!C19614g0.m93923o0(c6221d.f28943a)) {
                return C15526s.m79938b(this.f28943a, c6221d.f28943a);
            }
        }
        return super.equals(obj);
    }

    /* JADX INFO: renamed from: f */
    public final int m30377f() {
        return this.f28950h;
    }

    /* JADX INFO: renamed from: g */
    public final C6222e m30378g() {
        return this.f28949g;
    }

    /* JADX INFO: renamed from: h */
    public final void m30379h() {
        this.f28943a = "";
        this.f28944b = "";
        this.f28945c = C20803r.m97725l();
        this.f28948f = null;
        this.f28949g = null;
        this.f28946d = 0;
        this.f28947e = false;
        this.f28950h = 0;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.f28943a.hashCode() * 31) + this.f28944b.hashCode()) * 31) + this.f28945c.hashCode()) * 31) + this.f28946d) * 31) + Boolean.hashCode(this.f28947e)) * 31;
        InterfaceC6219b interfaceC6219b = this.f28948f;
        int iHashCode2 = (iHashCode + (interfaceC6219b != null ? interfaceC6219b.hashCode() : 0)) * 31;
        C6222e c6222e = this.f28949g;
        return ((iHashCode2 + (c6222e != null ? c6222e.hashCode() : 0)) * 31) + this.f28950h;
    }

    public String toString() {
        return "viewId: " + this.f28943a + ", title: " + this.f28944b + ", buttonModels: " + this.f28945c + ", autoHideTimeMs: " + this.f28946d + ", hasCountDown: " + this.f28947e + ", type: " + this.f28950h;
    }

    /* JADX INFO: renamed from: b */
    public final void m30373b(int i10) {
        this.f28950h = i10;
    }

    /* JADX INFO: renamed from: a */
    public final void m30370a(List<C6218a> list) {
        list.getClass();
        this.f28945c = list;
    }

    /* JADX INFO: renamed from: a */
    public final int m30365a() {
        return this.f28946d;
    }

    /* JADX INFO: renamed from: a */
    public final void m30366a(int i10) {
        this.f28946d = i10;
    }

    /* JADX INFO: renamed from: a */
    public final void m30371a(boolean z10) {
        this.f28947e = z10;
    }

    /* JADX INFO: renamed from: a */
    public final void m30367a(InterfaceC6219b interfaceC6219b) {
        this.f28948f = interfaceC6219b;
    }

    /* JADX INFO: renamed from: a */
    public final void m30368a(C6222e c6222e) {
        this.f28949g = c6222e;
    }

    public C6221d(String str, String str2, List<C6218a> list, int i10, boolean z10, InterfaceC6219b interfaceC6219b, C6222e c6222e, int i11) {
        str.getClass();
        str2.getClass();
        list.getClass();
        this.f28943a = str;
        this.f28944b = str2;
        this.f28945c = list;
        this.f28946d = i10;
        this.f28947e = z10;
        this.f28948f = interfaceC6219b;
        this.f28949g = c6222e;
        this.f28950h = i11;
    }

    public C6221d() {
        this(null, null, null, 0, false, null, null, 0, 255, null);
    }
}
