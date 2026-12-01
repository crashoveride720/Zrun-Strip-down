package com.artillery.wechat.helper;

import com.artillery.wechat.base.Urls;
import com.artillery.wechat.model.WxAccountState;
import com.artillery.wechat.model.WxAccountStatus;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import p035bp.C2030f;
import p035bp.C2045m0;
import p035bp.InterfaceC2041k0;
import p035bp.InterfaceC2058w;
import p687vo.C19614g0;
import p739xn.C20221e0;

/* JADX INFO: renamed from: com.artillery.wechat.helper.a */
/* JADX INFO: loaded from: classes.dex */
public final class C2767a {

    /* JADX INFO: renamed from: a */
    public static final C2767a f13136a = new C2767a();

    /* JADX INFO: renamed from: b */
    public static final Object f13137b = new Object();

    /* JADX INFO: renamed from: c */
    public static long f13138c;

    /* JADX INFO: renamed from: d */
    public static long f13139d;

    /* JADX INFO: renamed from: e */
    public static long f13140e;

    /* JADX INFO: renamed from: f */
    public static long f13141f;

    /* JADX INFO: renamed from: g */
    public static final InterfaceC2058w f13142g;

    /* JADX INFO: renamed from: h */
    public static final InterfaceC2041k0 f13143h;

    /* JADX INFO: renamed from: i */
    public static volatile a f13144i;

    /* JADX INFO: renamed from: com.artillery.wechat.helper.a$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final String f13145a;

        /* JADX INFO: renamed from: b */
        public final String f13146b;

        public a(String str, String str2) {
            str.getClass();
            str2.getClass();
            this.f13145a = str;
            this.f13146b = str2;
        }

        /* JADX INFO: renamed from: a */
        public final String m12006a() {
            return this.f13146b;
        }

        /* JADX INFO: renamed from: b */
        public final String m12007b() {
            return this.f13145a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return C15526s.m79938b(this.f13145a, aVar.f13145a) && C15526s.m79938b(this.f13146b, aVar.f13146b);
        }

        public int hashCode() {
            return (this.f13145a.hashCode() * 31) + this.f13146b.hashCode();
        }

        public String toString() {
            return "Identity(wxid=" + this.f13145a + ", appId=" + this.f13146b + ")";
        }
    }

    static {
        InterfaceC2058w interfaceC2058wM8759a = C2045m0.m8759a(new WxAccountState(null, null, null, 7, null));
        f13142g = interfaceC2058wM8759a;
        f13143h = C2030f.m8696b(interfaceC2058wM8759a);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0054  */
    /* JADX INFO: renamed from: a */
    public final boolean m11996a(b bVar, boolean z10) {
        boolean z11;
        bVar.getClass();
        synchronized (f13137b) {
            try {
                if (bVar.m12012c() != f13138c) {
                    z11 = false;
                } else if (bVar.m12014e() != null) {
                    Long lM12014e = bVar.m12014e();
                    long j10 = f13139d;
                    if (lM12014e == null || lM12014e.longValue() != j10) {
                        z11 = false;
                    } else if (C19614g0.m93923o0(bVar.m12010a()) && C15526s.m79938b(bVar.m12010a(), AbstractC2799q.m12384d()) && (!z10 || bVar.m12011b() == Urls.INSTANCE.endpointVersion$WeChat_release())) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                } else if (C19614g0.m93923o0(bVar.m12010a())) {
                    z11 = false;
                } else {
                    z11 = false;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z11;
    }

    /* JADX INFO: renamed from: b */
    public final b m11998b() {
        b bVarM12008a;
        synchronized (f13137b) {
            bVarM12008a = b.m12008a(f13136a.m11993a(), 0L, null, 0L, null, 0L, null, 31, null);
        }
        return bVarM12008a;
    }

    /* JADX INFO: renamed from: c */
    public final a m11999c() {
        return f13144i;
    }

    /* JADX INFO: renamed from: d */
    public final Object m12000d() {
        return f13137b;
    }

    /* JADX INFO: renamed from: e */
    public final InterfaceC2041k0 m12001e() {
        return f13143h;
    }

    /* JADX INFO: renamed from: f */
    public final long m12002f() {
        long j10;
        synchronized (f13137b) {
            j10 = f13138c;
            f13138c = 1 + j10;
        }
        return j10;
    }

    /* JADX INFO: renamed from: g */
    public final long m12003g() {
        long j10;
        synchronized (f13137b) {
            j10 = f13139d;
            f13139d = 1 + j10;
        }
        return j10;
    }

    /* JADX INFO: renamed from: h */
    public final a m12004h() {
        a aVar = new a(AbstractC2799q.m12396j(), AbstractC2799q.m12386e());
        f13144i = aVar;
        return aVar;
    }

    /* JADX INFO: renamed from: i */
    public final void m12005i() {
        synchronized (f13137b) {
            try {
                if (((WxAccountState) f13142g.getValue()).getStatus() == WxAccountStatus.IDLE && !C19614g0.m93923o0(AbstractC2799q.m12384d())) {
                    f13136a.m11994a(WxAccountStatus.UNKNOWN);
                }
                C20221e0 c20221e0 = C20221e0.f100007a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: com.artillery.wechat.helper.a$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final long f13147a;

        /* JADX INFO: renamed from: b */
        public final String f13148b;

        /* JADX INFO: renamed from: c */
        public final long f13149c;

        /* JADX INFO: renamed from: d */
        public final String f13150d;

        /* JADX INFO: renamed from: e */
        public final long f13151e;

        /* JADX INFO: renamed from: f */
        public final Long f13152f;

        public b(long j10, String str, long j11, String str2, long j12, Long l10) {
            str.getClass();
            str2.getClass();
            this.f13147a = j10;
            this.f13148b = str;
            this.f13149c = j11;
            this.f13150d = str2;
            this.f13151e = j12;
            this.f13152f = l10;
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ b m12008a(b bVar, long j10, String str, long j11, String str2, long j12, Long l10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                j10 = bVar.f13147a;
            }
            long j13 = j10;
            if ((i10 & 2) != 0) {
                str = bVar.f13148b;
            }
            String str3 = str;
            if ((i10 & 4) != 0) {
                j11 = bVar.f13149c;
            }
            return bVar.m12009a(j13, str3, j11, (i10 & 8) != 0 ? bVar.f13150d : str2, (i10 & 16) != 0 ? bVar.f13151e : j12, (i10 & 32) != 0 ? bVar.f13152f : l10);
        }

        /* JADX INFO: renamed from: b */
        public final long m12011b() {
            return this.f13149c;
        }

        /* JADX INFO: renamed from: c */
        public final long m12012c() {
            return this.f13147a;
        }

        /* JADX INFO: renamed from: d */
        public final long m12013d() {
            return this.f13151e;
        }

        /* JADX INFO: renamed from: e */
        public final Long m12014e() {
            return this.f13152f;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f13147a == bVar.f13147a && C15526s.m79938b(this.f13148b, bVar.f13148b) && this.f13149c == bVar.f13149c && C15526s.m79938b(this.f13150d, bVar.f13150d) && this.f13151e == bVar.f13151e && C15526s.m79938b(this.f13152f, bVar.f13152f);
        }

        /* JADX INFO: renamed from: f */
        public final String m12015f() {
            return this.f13150d;
        }

        public int hashCode() {
            int iHashCode = ((((((((Long.hashCode(this.f13147a) * 31) + this.f13148b.hashCode()) * 31) + Long.hashCode(this.f13149c)) * 31) + this.f13150d.hashCode()) * 31) + Long.hashCode(this.f13151e)) * 31;
            Long l10 = this.f13152f;
            return iHashCode + (l10 == null ? 0 : l10.hashCode());
        }

        public String toString() {
            return "Token(generation=" + this.f13147a + ", appId=" + this.f13148b + ", endpoint=" + this.f13149c + ", wxid=" + this.f13150d + ", sequence=" + this.f13151e + ", taskGeneration=" + this.f13152f + ")";
        }

        /* JADX INFO: renamed from: a */
        public final b m12009a(long j10, String str, long j11, String str2, long j12, Long l10) {
            str.getClass();
            str2.getClass();
            return new b(j10, str, j11, str2, j12, l10);
        }

        /* JADX INFO: renamed from: a */
        public final String m12010a() {
            return this.f13148b;
        }
    }

    /* JADX INFO: renamed from: a */
    public final b m11993a() {
        b bVar;
        synchronized (f13137b) {
            try {
                a aVarM12004h = f13136a.m12004h();
                long j10 = f13138c;
                String strM12006a = aVarM12004h.m12006a();
                if (strM12006a.length() == 0) {
                    strM12006a = aVarM12004h.m12007b();
                }
                String str = strM12006a;
                long jEndpointVersion$WeChat_release = Urls.INSTANCE.endpointVersion$WeChat_release();
                String strM12007b = aVarM12004h.m12007b();
                long j11 = f13140e + 1;
                f13140e = j11;
                bVar = new b(j10, str, jEndpointVersion$WeChat_release, strM12007b, j11, Long.valueOf(f13139d));
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return bVar;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m11991a(C2767a c2767a, b bVar, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        return c2767a.m11996a(bVar, z10);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m11997a(b bVar, boolean z10, InterfaceC16556a interfaceC16556a) {
        boolean z11;
        bVar.getClass();
        interfaceC16556a.getClass();
        synchronized (f13137b) {
            if (f13136a.m11996a(bVar, z10)) {
                interfaceC16556a.invoke();
                z11 = true;
            } else {
                z11 = false;
            }
        }
        return z11;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m11992a(C2767a c2767a, b bVar, boolean z10, InterfaceC16556a interfaceC16556a, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        return c2767a.m11997a(bVar, z10, interfaceC16556a);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m11995a(b bVar, InterfaceC16556a interfaceC16556a) {
        boolean z10;
        bVar.getClass();
        interfaceC16556a.getClass();
        synchronized (f13137b) {
            z10 = false;
            if (m11991a(f13136a, bVar, false, 2, null) && bVar.m12013d() >= f13141f) {
                f13141f = bVar.m12013d();
                interfaceC16556a.invoke();
                z10 = true;
            }
        }
        return z10;
    }

    /* JADX INFO: renamed from: a */
    public final void m11994a(WxAccountStatus wxAccountStatus) {
        wxAccountStatus.getClass();
        synchronized (f13137b) {
            try {
                a aVarM12004h = f13136a.m12004h();
                InterfaceC2058w interfaceC2058w = f13142g;
                String strM12007b = aVarM12004h.m12007b();
                String strM12006a = aVarM12004h.m12006a();
                if (strM12006a.length() == 0) {
                    strM12006a = aVarM12004h.m12007b();
                }
                interfaceC2058w.setValue(new WxAccountState(wxAccountStatus, strM12007b, strM12006a));
                C20221e0 c20221e0 = C20221e0.f100007a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
