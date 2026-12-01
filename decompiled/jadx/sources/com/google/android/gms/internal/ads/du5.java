package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class du5 {

    /* JADX INFO: renamed from: a */
    public final lv5 f46193a;

    /* JADX INFO: renamed from: b */
    public final lv5 f46194b;

    /* JADX INFO: renamed from: c */
    public final int f46195c;

    /* JADX INFO: renamed from: d */
    public final int f46196d;

    /* JADX INFO: renamed from: e */
    public final rr5 f46197e;

    /* JADX INFO: renamed from: f */
    public final st0 f46198f;

    /* JADX INFO: renamed from: g */
    public final AbstractC9653xv f46199g;

    /* JADX INFO: renamed from: h */
    public final Object f46200h;

    public du5(lv5 lv5Var, lv5 lv5Var2, int i10, int i11, rr5 rr5Var, st0 st0Var, AbstractC9653xv abstractC9653xv, Object obj) {
        this.f46193a = lv5Var;
        this.f46194b = lv5Var2;
        this.f46195c = i10;
        this.f46196d = i11;
        this.f46197e = rr5Var;
        this.f46198f = st0Var;
        this.f46199g = abstractC9653xv;
        this.f46200h = obj;
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ du5 m48370a(rr5 rr5Var) {
        return new du5(this.f46193a, this.f46194b, this.f46195c, this.f46196d, rr5Var, this.f46198f, this.f46199g, this.f46200h);
    }

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ long m48371b(long j10) {
        return m93.m52700U(j10, this.f46193a.f52258K);
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ long m48372c(long j10) {
        return m93.m52700U(j10, this.f46197e.f55771b);
    }

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ ms5 m48373d() {
        rr5 rr5Var = this.f46197e;
        return new ms5(rr5Var.f55770a, rr5Var.f55771b, rr5Var.f55772c, false, false, rr5Var.f55774e);
    }

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ boolean m48374e() {
        return Objects.equals(this.f46193a.f52281p, "audio/raw");
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ lv5 m48375f() {
        return this.f46193a;
    }

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ lv5 m48376g() {
        return this.f46194b;
    }

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ int m48377h() {
        return this.f46195c;
    }

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int m48378i() {
        return this.f46196d;
    }

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ rr5 m48379j() {
        return this.f46197e;
    }

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ st0 m48380k() {
        return this.f46198f;
    }

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ AbstractC9653xv m48381l() {
        return this.f46199g;
    }

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object m48382m() {
        return this.f46200h;
    }

    public /* synthetic */ du5(lv5 lv5Var, lv5 lv5Var2, int i10, int i11, rr5 rr5Var, st0 st0Var, AbstractC9653xv abstractC9653xv, Object obj, byte[] bArr) {
        this(lv5Var, lv5Var2, i10, i11, rr5Var, st0Var, abstractC9653xv, obj);
    }
}
