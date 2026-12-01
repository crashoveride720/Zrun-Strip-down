package com.baidu.navisdk.pronavi.data.p138vm.devicestate;

import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.devicestate.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C5504d {

    /* JADX INFO: renamed from: a */
    private boolean f26900a;

    /* JADX INFO: renamed from: b */
    private int f26901b;

    /* JADX INFO: renamed from: c */
    private String f26902c;

    /* JADX INFO: renamed from: d */
    private int f26903d;

    /* JADX INFO: renamed from: e */
    private int f26904e;

    /* JADX INFO: renamed from: f */
    private boolean f26905f;

    public C5504d(boolean z10, int i10, String str, int i11, int i12, boolean z11) {
        str.getClass();
        this.f26900a = z10;
        this.f26901b = i10;
        this.f26902c = str;
        this.f26903d = i11;
        this.f26904e = i12;
        this.f26905f = z11;
    }

    /* JADX INFO: renamed from: a */
    public final void m26841a(String str) {
        str.getClass();
        this.f26902c = str;
    }

    /* JADX INFO: renamed from: b */
    public final int m26843b() {
        return this.f26904e;
    }

    /* JADX INFO: renamed from: c */
    public final String m26846c() {
        return this.f26902c;
    }

    /* JADX INFO: renamed from: d */
    public final int m26848d() {
        return this.f26903d;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m26849e() {
        return this.f26905f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5504d)) {
            return false;
        }
        C5504d c5504d = (C5504d) obj;
        return this.f26900a == c5504d.f26900a && this.f26901b == c5504d.f26901b && C15526s.m79938b(this.f26902c, c5504d.f26902c) && this.f26903d == c5504d.f26903d && this.f26904e == c5504d.f26904e && this.f26905f == c5504d.f26905f;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m26850f() {
        return this.f26900a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v11, types: [int] */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    public int hashCode() {
        boolean z10 = this.f26900a;
        ?? r10 = z10;
        if (z10) {
            r10 = 1;
        }
        int iHashCode = ((((((((r10 * 31) + Integer.hashCode(this.f26901b)) * 31) + this.f26902c.hashCode()) * 31) + Integer.hashCode(this.f26903d)) * 31) + Integer.hashCode(this.f26904e)) * 31;
        boolean z11 = this.f26905f;
        return iHashCode + (z11 ? 1 : z11);
    }

    public String toString() {
        return "RGSatelliteSignalData(isShow=" + this.f26900a + ", gpsIconId=" + this.f26901b + ", signalText=" + this.f26902c + ", signalTextColor=" + this.f26903d + ", gpsSignal=" + this.f26904e + ", supportBeiDou=" + this.f26905f + ')';
    }

    /* JADX INFO: renamed from: b */
    public final void m26844b(int i10) {
        this.f26904e = i10;
    }

    /* JADX INFO: renamed from: c */
    public final void m26847c(int i10) {
        this.f26903d = i10;
    }

    /* JADX INFO: renamed from: b */
    public final void m26845b(boolean z10) {
        this.f26905f = z10;
    }

    /* JADX INFO: renamed from: a */
    public final int m26839a() {
        return this.f26901b;
    }

    /* JADX INFO: renamed from: a */
    public final void m26840a(int i10) {
        this.f26901b = i10;
    }

    /* JADX INFO: renamed from: a */
    public final void m26842a(boolean z10) {
        this.f26900a = z10;
    }
}
