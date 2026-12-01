package com.google.android.gms.internal.ads;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.IOException;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.n5 */
/* JADX INFO: loaded from: classes4.dex */
public class C9254n5 {

    /* JADX INFO: renamed from: a */
    public final C8994g5 f53122a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC9179l5 f53123b;

    /* JADX INFO: renamed from: c */
    public C9069i5 f53124c;

    /* JADX INFO: renamed from: d */
    public final int f53125d;

    public C9254n5(InterfaceC9104j5 interfaceC9104j5, InterfaceC9179l5 interfaceC9179l5, long j10, long j11, long j12, long j13, long j14, long j15, int i10) {
        this.f53123b = interfaceC9179l5;
        this.f53125d = i10;
        this.f53122a = new C8994g5(interfaceC9104j5, j10, 0L, j12, j13, j14, j15);
    }

    /* JADX INFO: renamed from: f */
    public static final int m53269f(InterfaceC8845c6 interfaceC8845c6, long j10, C8810b7 c8810b7) {
        if (j10 == interfaceC8845c6.mo47644O0()) {
            return 0;
        }
        c8810b7.f44327a = j10;
        return 1;
    }

    /* JADX INFO: renamed from: g */
    public static final boolean m53270g(InterfaceC8845c6 interfaceC8845c6, long j10) throws IOException {
        long jMo47644O0 = j10 - interfaceC8845c6.mo47644O0();
        if (jMo47644O0 < 0 || jMo47644O0 > PlaybackStateCompat.ACTION_SET_REPEAT_MODE) {
            return false;
        }
        interfaceC8845c6.mo47654c((int) jMo47644O0);
        return true;
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC8920e7 m53271a() {
        return this.f53122a;
    }

    /* JADX INFO: renamed from: b */
    public final void m53272b(long j10) {
        C9069i5 c9069i5 = this.f53124c;
        if (c9069i5 == null || c9069i5.m50602e() != j10) {
            C8994g5 c8994g5 = this.f53122a;
            this.f53124c = new C9069i5(j10, c8994g5.m49596c(j10), 0L, c8994g5.m49597d(), c8994g5.m49598e(), c8994g5.m49599f(), c8994g5.m49600g());
        }
    }

    /* JADX INFO: renamed from: c */
    public final boolean m53273c() {
        return this.f53124c != null;
    }

    /* JADX INFO: renamed from: d */
    public final int m53274d(InterfaceC8845c6 interfaceC8845c6, C8810b7 c8810b7) throws IOException {
        while (true) {
            C9069i5 c9069i5 = this.f53124c;
            c9069i5.getClass();
            long jM50599b = c9069i5.m50599b();
            long jM50600c = c9069i5.m50600c();
            long jM50605h = c9069i5.m50605h();
            if (jM50600c - jM50599b <= this.f53125d) {
                m53275e(false, jM50599b);
                return m53269f(interfaceC8845c6, jM50599b, c8810b7);
            }
            if (!m53270g(interfaceC8845c6, jM50605h)) {
                return m53269f(interfaceC8845c6, jM50605h, c8810b7);
            }
            interfaceC8845c6.mo47642K0();
            C9141k5 c9141k5Mo50213a = this.f53123b.mo50213a(interfaceC8845c6, c9069i5.m50601d());
            int iM51650d = c9141k5Mo50213a.m51650d();
            if (iM51650d == -3) {
                m53275e(false, jM50605h);
                return m53269f(interfaceC8845c6, jM50605h, c8810b7);
            }
            if (iM51650d == -2) {
                c9069i5.m50603f(c9141k5Mo50213a.m51651e(), c9141k5Mo50213a.m51652f());
            } else {
                if (iM51650d != -1) {
                    m53270g(interfaceC8845c6, c9141k5Mo50213a.m51652f());
                    m53275e(true, c9141k5Mo50213a.m51652f());
                    return m53269f(interfaceC8845c6, c9141k5Mo50213a.m51652f(), c8810b7);
                }
                c9069i5.m50604g(c9141k5Mo50213a.m51651e(), c9141k5Mo50213a.m51652f());
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m53275e(boolean z10, long j10) {
        this.f53124c = null;
        this.f53123b.mo50332p();
    }
}
