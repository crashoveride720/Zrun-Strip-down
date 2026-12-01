package com.umeng.analytics.pro;

/* JADX INFO: renamed from: com.umeng.analytics.pro.cf */
/* JADX INFO: loaded from: classes3.dex */
public class C11821cf {

    /* JADX INFO: renamed from: a */
    private short[] f67223a;

    /* JADX INFO: renamed from: b */
    private int f67224b = -1;

    public C11821cf(int i10) {
        this.f67223a = new short[i10];
    }

    /* JADX INFO: renamed from: d */
    private void m64857d() {
        short[] sArr = this.f67223a;
        short[] sArr2 = new short[sArr.length * 2];
        System.arraycopy(sArr, 0, sArr2, 0, sArr.length);
        this.f67223a = sArr2;
    }

    /* JADX INFO: renamed from: a */
    public void m64859a(short s10) {
        if (this.f67223a.length == this.f67224b + 1) {
            m64857d();
        }
        short[] sArr = this.f67223a;
        int i10 = this.f67224b + 1;
        this.f67224b = i10;
        sArr[i10] = s10;
    }

    /* JADX INFO: renamed from: b */
    public short m64860b() {
        return this.f67223a[this.f67224b];
    }

    /* JADX INFO: renamed from: c */
    public void m64861c() {
        this.f67224b = -1;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("<ShortStack vector:[");
        for (int i10 = 0; i10 < this.f67223a.length; i10++) {
            if (i10 != 0) {
                sb2.append(" ");
            }
            if (i10 == this.f67224b) {
                sb2.append(">>");
            }
            sb2.append((int) this.f67223a[i10]);
            if (i10 == this.f67224b) {
                sb2.append("<<");
            }
        }
        sb2.append("]>");
        return sb2.toString();
    }

    /* JADX INFO: renamed from: a */
    public short m64858a() {
        short[] sArr = this.f67223a;
        int i10 = this.f67224b;
        this.f67224b = i10 - 1;
        return sArr[i10];
    }
}
