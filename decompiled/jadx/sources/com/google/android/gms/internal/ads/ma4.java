package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class ma4 {

    /* JADX INFO: renamed from: a */
    public final boolean f52511a;

    /* JADX INFO: renamed from: b */
    public final boolean f52512b;

    /* JADX INFO: renamed from: c */
    public final boolean f52513c;

    /* JADX INFO: renamed from: d */
    public final boolean f52514d;

    /* JADX INFO: renamed from: e */
    public final boolean f52515e;

    /* JADX INFO: renamed from: f */
    public final int f52516f;

    /* JADX INFO: renamed from: g */
    public final int f52517g;

    /* JADX INFO: renamed from: h */
    public final boolean f52518h;

    /* JADX INFO: renamed from: i */
    public final boolean f52519i;

    /* JADX INFO: renamed from: j */
    public final boolean f52520j;

    /* JADX INFO: renamed from: k */
    public final boolean f52521k;

    /* JADX INFO: renamed from: l */
    public final byte f52522l;

    /* JADX INFO: renamed from: m */
    public final byte f52523m;

    /* JADX WARN: Code duplicated, block: B:68:0x011f  */
    /* JADX WARN: Code duplicated, block: B:69:0x0127  */
    public ma4(k94 k94Var) throws j84 {
        byte bM49766j;
        boolean zM49765i = false;
        g64.m49630a(k94Var.f51251a == 1);
        int iRemaining = k94Var.f51252b.remaining();
        byte[] bArr = new byte[iRemaining];
        k94Var.f51252b.asReadOnlyBuffer().get(bArr);
        gl2 gl2Var = new gl2(bArr, iRemaining);
        this.f52517g = gl2Var.m49766j(3);
        gl2Var.m49763g();
        boolean zM49765i2 = gl2Var.m49765i();
        this.f52511a = zM49765i2;
        if (zM49765i2) {
            gl2Var.m49766j(5);
            this.f52512b = false;
            this.f52518h = false;
        } else {
            if (gl2Var.m49765i()) {
                gl2Var.m49764h(64);
                if (gl2Var.m49765i()) {
                    int i10 = 0;
                    while (!gl2Var.m49765i()) {
                        i10++;
                    }
                    if (i10 < 32) {
                        gl2Var.m49764h(i10);
                    }
                }
                boolean zM49765i3 = gl2Var.m49765i();
                this.f52512b = zM49765i3;
                if (zM49765i3) {
                    gl2Var.m49764h(47);
                }
            } else {
                this.f52512b = false;
            }
            this.f52518h = gl2Var.m49765i();
            int iM49766j = gl2Var.m49766j(5);
            for (int i11 = 0; i11 <= iM49766j; i11++) {
                gl2Var.m49764h(12);
                if (i11 == 0) {
                    if (gl2Var.m49766j(5) > 7) {
                        gl2Var.m49765i();
                    }
                } else if (gl2Var.m49766j(5) > 7) {
                    gl2Var.m49763g();
                }
                if (this.f52512b) {
                    gl2Var.m49763g();
                }
                if (this.f52518h && gl2Var.m49765i()) {
                    if (i11 == 0) {
                        gl2Var.m49766j(4);
                    } else {
                        gl2Var.m49764h(4);
                    }
                }
            }
        }
        int iM49766j2 = gl2Var.m49766j(4);
        int iM49766j3 = gl2Var.m49766j(4);
        gl2Var.m49764h(iM49766j2 + 1);
        gl2Var.m49764h(iM49766j3 + 1);
        if (this.f52511a) {
            this.f52513c = false;
        } else {
            boolean zM49765i4 = gl2Var.m49765i();
            this.f52513c = zM49765i4;
            if (zM49765i4) {
                gl2Var.m49764h(4);
                gl2Var.m49764h(3);
            }
        }
        gl2Var.m49764h(3);
        if (this.f52511a) {
            this.f52515e = true;
            this.f52514d = true;
            this.f52516f = 0;
        } else {
            gl2Var.m49764h(4);
            boolean zM49765i5 = gl2Var.m49765i();
            if (zM49765i5) {
                gl2Var.m49764h(2);
            }
            if (gl2Var.m49765i()) {
                this.f52514d = true;
            } else {
                boolean zM49765i6 = gl2Var.m49765i();
                this.f52514d = zM49765i6;
                if (!zM49765i6) {
                    this.f52515e = true;
                }
                if (zM49765i5) {
                    this.f52516f = gl2Var.m49766j(3) + 1;
                } else {
                    this.f52516f = 0;
                }
            }
            if (gl2Var.m49765i()) {
                this.f52515e = true;
            } else {
                this.f52515e = gl2Var.m49765i();
            }
            if (zM49765i5) {
                this.f52516f = gl2Var.m49766j(3) + 1;
            } else {
                this.f52516f = 0;
            }
        }
        gl2Var.m49764h(3);
        boolean zM49765i7 = gl2Var.m49765i();
        if (this.f52517g == 2 && zM49765i7) {
            this.f52519i = gl2Var.m49765i();
        } else {
            this.f52519i = false;
        }
        if (this.f52517g != 1) {
            this.f52520j = gl2Var.m49765i();
        } else {
            this.f52520j = false;
        }
        if (gl2Var.m49765i()) {
            this.f52522l = (byte) gl2Var.m49766j(8);
            this.f52523m = (byte) gl2Var.m49766j(8);
            bM49766j = (byte) gl2Var.m49766j(8);
        } else {
            this.f52522l = (byte) 0;
            this.f52523m = (byte) 0;
            bM49766j = 0;
        }
        if (this.f52520j) {
            gl2Var.m49763g();
            this.f52521k = false;
        } else if (this.f52522l == 1 && this.f52523m == 13 && bM49766j == 0) {
            this.f52521k = false;
        } else {
            gl2Var.m49763g();
            int i12 = this.f52517g;
            if (i12 == 0) {
                this.f52521k = true;
                zM49765i = true;
            } else if (i12 == 1) {
                this.f52521k = false;
            } else if (this.f52519i) {
                boolean zM49765i8 = gl2Var.m49765i();
                this.f52521k = zM49765i8;
                if (zM49765i8) {
                    zM49765i = gl2Var.m49765i();
                }
            } else {
                this.f52521k = true;
            }
            if (this.f52521k && zM49765i) {
                gl2Var.m49766j(2);
            }
        }
        gl2Var.m49763g();
    }

    /* JADX INFO: renamed from: a */
    public static ma4 m52753a(k94 k94Var) {
        try {
            return new ma4(k94Var);
        } catch (j84 unused) {
            return null;
        }
    }
}
