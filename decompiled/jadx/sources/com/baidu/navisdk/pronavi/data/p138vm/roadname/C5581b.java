package com.baidu.navisdk.pronavi.data.p138vm.roadname;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.roadname.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C5581b {

    /* JADX INFO: renamed from: a */
    private int f27112a;

    /* JADX INFO: renamed from: b */
    private int f27113b;

    public C5581b(int i10, int i11) {
        this.f27112a = i10;
        this.f27113b = i11;
    }

    /* JADX INFO: renamed from: a */
    public final int m27169a() {
        return this.f27113b;
    }

    /* JADX INFO: renamed from: b */
    public final int m27170b() {
        return this.f27112a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5581b)) {
            return false;
        }
        C5581b c5581b = (C5581b) obj;
        return this.f27112a == c5581b.f27112a && this.f27113b == c5581b.f27113b;
    }

    public int hashCode() {
        return (Integer.hashCode(this.f27112a) * 31) + Integer.hashCode(this.f27113b);
    }

    public String toString() {
        return "RGRoadNameVDRData(state=" + this.f27112a + ", signal=" + this.f27113b + ')';
    }
}
