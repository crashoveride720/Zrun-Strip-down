package com.google.android.gms.internal.ads;

import com.baidu.mapapi.UIMsg;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.id */
/* JADX INFO: loaded from: classes4.dex */
public final class C9077id {

    /* JADX INFO: renamed from: a */
    public final C9112jd f49839a = new C9112jd();

    /* JADX INFO: renamed from: b */
    public final rq2 f49840b = new rq2(new byte[UIMsg.m_AppUI.V_WM_WIFISTATECHANGE], 0);

    /* JADX INFO: renamed from: c */
    public int f49841c = -1;

    /* JADX INFO: renamed from: d */
    public int f49842d;

    /* JADX INFO: renamed from: e */
    public boolean f49843e;

    /* JADX INFO: renamed from: a */
    public final void m50675a() {
        this.f49839a.m51260a();
        this.f49840b.m55279z(0);
        this.f49841c = -1;
        this.f49843e = false;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m50676b(InterfaceC8845c6 interfaceC8845c6) throws IOException {
        if (this.f49843e) {
            this.f49843e = false;
            this.f49840b.m55279z(0);
        }
        while (true) {
            if (this.f49843e) {
                return true;
            }
            int i10 = this.f49841c;
            if (i10 < 0) {
                C9112jd c9112jd = this.f49839a;
                if (!c9112jd.m51261b(interfaceC8845c6, -1L) || !c9112jd.m51262c(interfaceC8845c6, true)) {
                    return false;
                }
                int iM50680f = c9112jd.f50721d;
                if ((c9112jd.f50718a & 1) == 1 && this.f49840b.m55235D() == 0) {
                    iM50680f += m50680f(0);
                    i10 = this.f49842d;
                } else {
                    i10 = 0;
                }
                if (!C8957f6.m49065d(interfaceC8845c6, iM50680f)) {
                    return false;
                }
                this.f49841c = i10;
            }
            int iM50680f2 = m50680f(i10);
            int i11 = this.f49841c + this.f49842d;
            if (iM50680f2 > 0) {
                rq2 rq2Var = this.f49840b;
                rq2Var.m55233B(rq2Var.m55235D() + iM50680f2);
                if (!C8957f6.m49064c(interfaceC8845c6, rq2Var.m55239H(), rq2Var.m55235D(), iM50680f2)) {
                    return false;
                }
                rq2Var.m55236E(rq2Var.m55235D() + iM50680f2);
                this.f49843e = this.f49839a.f50723f[i11 + (-1)] != 255;
            }
            if (i11 == this.f49839a.f50720c) {
                i11 = -1;
            }
            this.f49841c = i11;
        }
    }

    /* JADX INFO: renamed from: c */
    public final C9112jd m50677c() {
        return this.f49839a;
    }

    /* JADX INFO: renamed from: d */
    public final rq2 m50678d() {
        return this.f49840b;
    }

    /* JADX INFO: renamed from: e */
    public final void m50679e() {
        rq2 rq2Var = this.f49840b;
        if (rq2Var.m55239H().length == 65025) {
            return;
        }
        rq2Var.m55232A(Arrays.copyOf(rq2Var.m55239H(), Math.max(UIMsg.m_AppUI.V_WM_WIFISTATECHANGE, rq2Var.m55235D())), rq2Var.m55235D());
    }

    /* JADX INFO: renamed from: f */
    public final int m50680f(int i10) {
        int i11;
        int i12 = 0;
        this.f49842d = 0;
        do {
            int i13 = this.f49842d;
            int i14 = i10 + i13;
            C9112jd c9112jd = this.f49839a;
            if (i14 >= c9112jd.f50720c) {
                break;
            }
            this.f49842d = i13 + 1;
            i11 = c9112jd.f50723f[i14];
            i12 += i11;
        } while (i11 == 255);
        return i12;
    }
}
