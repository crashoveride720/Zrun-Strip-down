package com.artillery.wechat.helper;

import com.artillery.wechat.base.Urls;
import com.artillery.wechat.helper.C2811w;
import com.artillery.wechat.model.ErrorCode;
import com.artillery.wechat.model.WxAccountState;
import com.artillery.wechat.model.WxAccountStatus;
import java.util.List;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import p687vo.C19614g0;
import p739xn.C20221e0;
import p765yn.C20771a0;
import p765yn.C20803r;

/* JADX INFO: renamed from: com.artillery.wechat.helper.w */
/* JADX INFO: loaded from: classes.dex */
public final class C2811w {

    /* JADX INFO: renamed from: a */
    public static final C2811w f13482a = new C2811w();

    /* JADX INFO: renamed from: b */
    public static a f13483b;

    /* JADX INFO: renamed from: com.artillery.wechat.helper.w$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final InterfaceC16567l f13493a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC16567l f13494b;

        /* JADX INFO: renamed from: c */
        public final InterfaceC16556a f13495c;

        /* JADX INFO: renamed from: d */
        public final InterfaceC16567l f13496d;

        /* JADX INFO: renamed from: e */
        public final InterfaceC16556a f13497e;

        public b(InterfaceC16567l interfaceC16567l, InterfaceC16567l interfaceC16567l2, InterfaceC16556a interfaceC16556a, InterfaceC16567l interfaceC16567l3, InterfaceC16556a interfaceC16556a2) {
            interfaceC16567l.getClass();
            interfaceC16567l2.getClass();
            interfaceC16556a.getClass();
            interfaceC16567l3.getClass();
            interfaceC16556a2.getClass();
            this.f13493a = interfaceC16567l;
            this.f13494b = interfaceC16567l2;
            this.f13495c = interfaceC16556a;
            this.f13496d = interfaceC16567l3;
            this.f13497e = interfaceC16556a2;
        }

        /* JADX INFO: renamed from: a */
        public final InterfaceC16567l m12493a() {
            return this.f13496d;
        }

        /* JADX INFO: renamed from: b */
        public final InterfaceC16567l m12494b() {
            return this.f13493a;
        }

        /* JADX INFO: renamed from: c */
        public final InterfaceC16556a m12495c() {
            return this.f13497e;
        }

        /* JADX INFO: renamed from: d */
        public final InterfaceC16556a m12496d() {
            return this.f13495c;
        }

        /* JADX INFO: renamed from: e */
        public final InterfaceC16567l m12497e() {
            return this.f13494b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return C15526s.m79938b(this.f13493a, bVar.f13493a) && C15526s.m79938b(this.f13494b, bVar.f13494b) && C15526s.m79938b(this.f13495c, bVar.f13495c) && C15526s.m79938b(this.f13496d, bVar.f13496d) && C15526s.m79938b(this.f13497e, bVar.f13497e);
        }

        public int hashCode() {
            return (((((((this.f13493a.hashCode() * 31) + this.f13494b.hashCode()) * 31) + this.f13495c.hashCode()) * 31) + this.f13496d.hashCode()) * 31) + this.f13497e.hashCode();
        }

        public String toString() {
            return "Callbacks(qr=" + this.f13493a + ", user=" + this.f13494b + ", success=" + this.f13495c + ", error=" + this.f13496d + ", scanned=" + this.f13497e + ")";
        }
    }

    /* JADX INFO: renamed from: b */
    public static final C20221e0 m12467b(a aVar) {
        C20221e0 c20221e0;
        synchronized (C2767a.f13136a.m12000d()) {
            try {
                if (!aVar.m12481a()) {
                    aVar.m12485c(true);
                    m12465a(aVar, new InterfaceC16567l() { // from class: i8.v0
                        @Override // no.InterfaceC16567l
                        public final Object invoke(Object obj) {
                            return C2811w.m12462a((C2811w.b) obj);
                        }
                    });
                }
                c20221e0 = C20221e0.f100007a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c20221e0;
    }

    /* JADX INFO: renamed from: a */
    public final void m12471a(b bVar, boolean z10, InterfaceC16567l interfaceC16567l) {
        bVar.getClass();
        interfaceC16567l.getClass();
        C2767a c2767a = C2767a.f13136a;
        synchronized (c2767a.m12000d()) {
            try {
                if (C2773d.f13165r.m12168a().m12157j()) {
                    try {
                        bVar.m12493a().invoke(Integer.valueOf(ErrorCode.ERROR_CODE_LOGOUT_IN_PROGRESS));
                    } catch (Exception e10) {
                        e10.printStackTrace();
                    }
                    return;
                }
                a aVar = f13483b;
                if (aVar != null) {
                    if (!f13482a.m12474a((String) null)) {
                        aVar = null;
                    }
                    if (aVar != null) {
                        aVar.m12484c().add(bVar);
                        String strM12486d = aVar.m12486d();
                        if (strM12486d != null) {
                            try {
                                bVar.m12494b().invoke(strM12486d);
                            } catch (Exception e11) {
                                e11.printStackTrace();
                            }
                        }
                        if (!aVar.m12481a() && aVar.m12489f()) {
                            try {
                                bVar.m12495c().invoke();
                            } catch (Exception e12) {
                                e12.printStackTrace();
                            }
                        }
                        return;
                    }
                }
                if (z10 && ((WxAccountState) c2767a.m12001e().getValue()).getStatus() == WxAccountStatus.ONLINE) {
                    try {
                        bVar.m12496d().invoke();
                    } catch (Exception e13) {
                        e13.printStackTrace();
                    }
                    return;
                }
                f13482a.m12470a();
                final a aVar2 = new a(AbstractC2799q.m12396j(), Urls.INSTANCE.endpointVersion$WeChat_release(), C20803r.m97730q(bVar));
                f13483b = aVar2;
                try {
                    C2807u.f13475a.m12439a();
                    interfaceC16567l.invoke(new b(new InterfaceC16567l() { // from class: i8.q0
                        @Override // no.InterfaceC16567l
                        public final Object invoke(Object obj) {
                            return C2811w.m12461a(aVar2, (String) obj);
                        }
                    }, new InterfaceC16567l() { // from class: i8.r0
                        @Override // no.InterfaceC16567l
                        public final Object invoke(Object obj) {
                            return C2811w.m12468b(aVar2, (String) obj);
                        }
                    }, new InterfaceC16556a() { // from class: i8.s0
                        @Override // no.InterfaceC16556a
                        public final Object invoke() {
                            return C2811w.m12459a(aVar2);
                        }
                    }, new InterfaceC16567l() { // from class: i8.t0
                        @Override // no.InterfaceC16567l
                        public final Object invoke(Object obj) {
                            return C2811w.m12460a(aVar2, ((Integer) obj).intValue());
                        }
                    }, new InterfaceC16556a() { // from class: i8.u0
                        @Override // no.InterfaceC16556a
                        public final Object invoke() {
                            return C2811w.m12467b(aVar2);
                        }
                    }));
                } catch (Exception unused) {
                    m12464a(aVar2, Integer.valueOf(ErrorCode.ERROR_CODE_QR_FAIL_9104));
                }
                C20221e0 c20221e0 = C20221e0.f100007a;
                return;
            } catch (Throwable th2) {
                throw th2;
            }
            throw th2;
        }
    }

    /* JADX INFO: renamed from: com.artillery.wechat.helper.w$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final String f13484a;

        /* JADX INFO: renamed from: b */
        public final long f13485b;

        /* JADX INFO: renamed from: c */
        public final List f13486c;

        /* JADX INFO: renamed from: d */
        public String f13487d;

        /* JADX INFO: renamed from: e */
        public boolean f13488e;

        /* JADX INFO: renamed from: f */
        public boolean f13489f;

        /* JADX INFO: renamed from: g */
        public boolean f13490g;

        /* JADX INFO: renamed from: h */
        public InterfaceC16556a f13491h;

        /* JADX INFO: renamed from: i */
        public InterfaceC16567l f13492i;

        public a(String str, long j10, List list) {
            str.getClass();
            list.getClass();
            this.f13484a = str;
            this.f13485b = j10;
            this.f13486c = list;
            this.f13491h = new InterfaceC16556a() { // from class: i8.w0
                @Override // no.InterfaceC16556a
                public final Object invoke() {
                    return Boolean.valueOf(C2811w.a.m12477j());
                }
            };
            this.f13492i = new InterfaceC16567l() { // from class: i8.x0
                @Override // no.InterfaceC16567l
                public final Object invoke(Object obj) {
                    return C2811w.a.m12476a(((Boolean) obj).booleanValue());
                }
            };
        }

        /* JADX INFO: renamed from: j */
        public static final boolean m12477j() {
            return true;
        }

        /* JADX INFO: renamed from: a */
        public final void m12479a(InterfaceC16556a interfaceC16556a) {
            interfaceC16556a.getClass();
            this.f13491h = interfaceC16556a;
        }

        /* JADX INFO: renamed from: b */
        public final long m12482b() {
            return this.f13485b;
        }

        /* JADX INFO: renamed from: c */
        public final List m12484c() {
            return this.f13486c;
        }

        /* JADX INFO: renamed from: d */
        public final String m12486d() {
            return this.f13487d;
        }

        /* JADX INFO: renamed from: e */
        public final InterfaceC16567l m12488e() {
            return this.f13492i;
        }

        /* JADX INFO: renamed from: f */
        public final boolean m12489f() {
            return this.f13488e;
        }

        /* JADX INFO: renamed from: g */
        public final boolean m12490g() {
            return this.f13490g;
        }

        /* JADX INFO: renamed from: h */
        public final String m12491h() {
            return this.f13484a;
        }

        /* JADX INFO: renamed from: i */
        public final InterfaceC16556a m12492i() {
            return this.f13491h;
        }

        /* JADX INFO: renamed from: b */
        public final void m12483b(boolean z10) {
            this.f13489f = z10;
        }

        /* JADX INFO: renamed from: c */
        public final void m12485c(boolean z10) {
            this.f13488e = z10;
        }

        /* JADX INFO: renamed from: d */
        public final void m12487d(boolean z10) {
            this.f13490g = z10;
        }

        /* JADX INFO: renamed from: a */
        public final boolean m12481a() {
            return this.f13489f;
        }

        /* JADX INFO: renamed from: a */
        public final void m12478a(String str) {
            this.f13487d = str;
        }

        /* JADX INFO: renamed from: a */
        public static final C20221e0 m12476a(boolean z10) {
            return C20221e0.f100007a;
        }

        /* JADX INFO: renamed from: a */
        public final void m12480a(InterfaceC16567l interfaceC16567l) {
            interfaceC16567l.getClass();
            this.f13492i = interfaceC16567l;
        }
    }

    /* JADX INFO: renamed from: b */
    public static final C20221e0 m12468b(a aVar, final String str) {
        str.getClass();
        m12465a(aVar, new InterfaceC16567l() { // from class: i8.p0
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C2811w.m12469b(str, (C2811w.b) obj);
            }
        });
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: b */
    public static final C20221e0 m12469b(String str, b bVar) {
        bVar.getClass();
        bVar.m12497e().invoke(str);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: b */
    public final void m12475b() {
        synchronized (C2767a.f13136a.m12000d()) {
            try {
                a aVar = f13483b;
                if (aVar != null) {
                    aVar.m12478a((String) null);
                }
                a aVar2 = f13483b;
                if (aVar2 != null) {
                    aVar2.m12485c(false);
                }
                C20221e0 c20221e0 = C20221e0.f100007a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m12470a() {
        synchronized (C2767a.f13136a.m12000d()) {
            try {
                a aVar = f13483b;
                if (aVar != null) {
                    aVar.m12483b(true);
                }
                f13483b = null;
                C2807u.f13475a.m12440b();
                C20221e0 c20221e0 = C20221e0.f100007a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m12472a(InterfaceC16567l interfaceC16567l, InterfaceC16556a interfaceC16556a) {
        interfaceC16567l.getClass();
        interfaceC16556a.getClass();
        synchronized (C2767a.f13136a.m12000d()) {
            try {
                a aVar = f13483b;
                if (aVar != null) {
                    aVar.m12479a(interfaceC16556a);
                }
                a aVar2 = f13483b;
                if (aVar2 != null) {
                    aVar2.m12480a(interfaceC16567l);
                }
                C20221e0 c20221e0 = C20221e0.f100007a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m12473a(boolean z10) {
        InterfaceC16567l interfaceC16567lM12488e;
        synchronized (C2767a.f13136a.m12000d()) {
            try {
                a aVar = f13483b;
                if (aVar != null) {
                    if (!f13482a.m12474a((String) null)) {
                        aVar = null;
                    }
                    if (aVar != null && (interfaceC16567lM12488e = aVar.m12488e()) != null) {
                        interfaceC16567lM12488e.invoke(Boolean.valueOf(z10));
                    }
                }
                C20221e0 c20221e0 = C20221e0.f100007a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m12466a(C2811w c2811w, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        c2811w.m12473a(z10);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m12474a(String str) {
        boolean z10;
        synchronized (C2767a.f13136a.m12000d()) {
            a aVar = f13483b;
            z10 = aVar != null && !aVar.m12481a() && ((Boolean) aVar.m12492i().invoke()).booleanValue() && aVar.m12482b() == Urls.INSTANCE.endpointVersion$WeChat_release() && (str == null || C15526s.m79938b(C19614g0.m93920m1(str).toString(), aVar.m12491h()));
        }
        return z10;
    }

    /* JADX INFO: renamed from: a */
    public static final void m12465a(a aVar, InterfaceC16567l interfaceC16567l) {
        synchronized (C2767a.f13136a.m12000d()) {
            if (!aVar.m12481a() && ((Boolean) aVar.m12492i().invoke()).booleanValue()) {
                for (b bVar : C20771a0.m97515D0(aVar.m12484c())) {
                    if (!aVar.m12481a() && ((Boolean) aVar.m12492i().invoke()).booleanValue()) {
                        try {
                            interfaceC16567l.invoke(bVar);
                        } catch (Exception e10) {
                            e10.printStackTrace();
                        }
                    }
                }
            }
            C20221e0 c20221e0 = C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m12464a(a aVar, Integer num) {
        synchronized (C2767a.f13136a.m12000d()) {
            try {
                if (!aVar.m12481a() && !aVar.m12490g()) {
                    if (f13483b == aVar) {
                        f13483b = null;
                        C2807u.f13475a.m12440b();
                    }
                    aVar.m12487d(num == null);
                    List<b> listM97515D0 = C20771a0.m97515D0(aVar.m12484c());
                    if (num != null) {
                        aVar.m12483b(true);
                    }
                    for (b bVar : listM97515D0) {
                        if (num == null) {
                            try {
                                bVar.m12496d().invoke();
                            } catch (Exception e10) {
                                e10.printStackTrace();
                            }
                        } else {
                            bVar.m12493a().invoke(num);
                        }
                    }
                }
                C20221e0 c20221e0 = C20221e0.f100007a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static final C20221e0 m12461a(a aVar, final String str) {
        C20221e0 c20221e0;
        str.getClass();
        synchronized (C2767a.f13136a.m12000d()) {
            try {
                if (!aVar.m12481a()) {
                    aVar.m12478a(str);
                    aVar.m12485c(false);
                    m12465a(aVar, new InterfaceC16567l() { // from class: i8.o0
                        @Override // no.InterfaceC16567l
                        public final Object invoke(Object obj) {
                            return C2811w.m12463a(str, (C2811w.b) obj);
                        }
                    });
                }
                c20221e0 = C20221e0.f100007a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c20221e0;
    }

    /* JADX INFO: renamed from: a */
    public static final C20221e0 m12463a(String str, b bVar) {
        bVar.getClass();
        bVar.m12494b().invoke(str);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: a */
    public static final C20221e0 m12459a(a aVar) {
        m12464a(aVar, (Integer) null);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: a */
    public static final C20221e0 m12460a(a aVar, int i10) {
        m12464a(aVar, Integer.valueOf(i10));
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: a */
    public static final C20221e0 m12462a(b bVar) {
        bVar.getClass();
        bVar.m12495c().invoke();
        return C20221e0.f100007a;
    }
}
