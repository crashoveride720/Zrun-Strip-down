package com.baidu.navisdk.pronavi.data.p138vm.devicestate;

import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.devicestate.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5501a {

    /* JADX INFO: renamed from: a */
    private boolean f26874a;

    /* JADX INFO: renamed from: b */
    private String f26875b;

    /* JADX INFO: renamed from: c */
    private int f26876c;

    /* JADX INFO: renamed from: d */
    private int f26877d;

    /* JADX INFO: renamed from: e */
    private String f26878e;

    public /* synthetic */ C5501a(boolean z10, String str, int i10, int i11, String str2, int i12, C15509j c15509j) {
        this(z10, str, i10, (i12 & 8) != 0 ? 0 : i11, (i12 & 16) != 0 ? null : str2);
    }

    /* JADX INFO: renamed from: a */
    public final void m26786a(boolean z10) {
        this.f26874a = z10;
    }

    /* JADX INFO: renamed from: b */
    public final void m26788b(String str) {
        str.getClass();
        this.f26875b = str;
    }

    /* JADX INFO: renamed from: c */
    public final String m26789c() {
        return this.f26875b;
    }

    /* JADX INFO: renamed from: d */
    public final int m26790d() {
        return this.f26876c;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m26791e() {
        return this.f26874a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5501a)) {
            return false;
        }
        C5501a c5501a = (C5501a) obj;
        return this.f26874a == c5501a.f26874a && C15526s.m79938b(this.f26875b, c5501a.f26875b) && this.f26876c == c5501a.f26876c && this.f26877d == c5501a.f26877d && C15526s.m79938b(this.f26878e, c5501a.f26878e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    public int hashCode() {
        boolean z10 = this.f26874a;
        ?? r10 = z10;
        if (z10) {
            r10 = 1;
        }
        int iHashCode = ((((((r10 * 31) + this.f26875b.hashCode()) * 31) + Integer.hashCode(this.f26876c)) * 31) + Integer.hashCode(this.f26877d)) * 31;
        String str = this.f26878e;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "RGBluetoothShowData(isShowBluetooth=" + this.f26874a + ", signalText=" + this.f26875b + ", signalTextColor=" + this.f26876c + ", icon=" + this.f26877d + ", iconUrl=" + this.f26878e + ')';
    }

    /* JADX INFO: renamed from: a */
    public final void m26784a(int i10) {
        this.f26876c = i10;
    }

    /* JADX INFO: renamed from: a */
    public final int m26783a() {
        return this.f26877d;
    }

    /* JADX INFO: renamed from: a */
    public final void m26785a(String str) {
        this.f26878e = str;
    }

    /* JADX INFO: renamed from: b */
    public final String m26787b() {
        return this.f26878e;
    }

    public C5501a(boolean z10, String str, int i10, int i11, String str2) {
        str.getClass();
        this.f26874a = z10;
        this.f26875b = str;
        this.f26876c = i10;
        this.f26877d = i11;
        this.f26878e = str2;
    }
}
