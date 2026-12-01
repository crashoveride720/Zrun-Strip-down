package com.zijun.zrun.p266ui.mine.feedback;

import bo.InterfaceC2014e;
import co.C2524c;
import com.zijun.zrun.R;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16567l;
import p020ap.EnumC1304a;
import p034bl.C1637f;
import p035bp.C2025c0;
import p035bp.C2030f;
import p035bp.C2045m0;
import p035bp.InterfaceC2021a0;
import p035bp.InterfaceC2041k0;
import p035bp.InterfaceC2057v;
import p035bp.InterfaceC2058w;
import p314eo.AbstractC13442m;
import p314eo.C13441l;
import p314eo.InterfaceC13435f;
import p614rp.C18248r0;
import p687vo.C19614g0;
import p687vo.C19618i0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p766yo.C20917x0;

/* JADX INFO: renamed from: com.zijun.zrun.ui.mine.feedback.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C12763a extends C1637f {

    /* JADX INFO: renamed from: x */
    public static final a f72066x = new a(null);

    /* JADX INFO: renamed from: s */
    public String f72067s = "";

    /* JADX INFO: renamed from: t */
    public final InterfaceC2058w<c> f72068t;

    /* JADX INFO: renamed from: u */
    public final InterfaceC2041k0<c> f72069u;

    /* JADX INFO: renamed from: v */
    public final InterfaceC2057v<b> f72070v;

    /* JADX INFO: renamed from: w */
    public final InterfaceC2021a0<b> f72071w;

    /* JADX INFO: renamed from: com.zijun.zrun.ui.mine.feedback.a$d */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.mine.feedback.FeedbackViewModel$onSendClick$1", m71961f = "FeedbackViewModel.kt", m71962l = {55, 59, 65, 66, 67, 68}, m71963m = "invokeSuspend")
    public static final class d extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f72079h;

        /* JADX INFO: renamed from: i */
        public int f72080i;

        public d(InterfaceC2014e<? super d> interfaceC2014e) {
            super(1, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C12763a.this.new d(interfaceC2014e);
        }

        /* JADX WARN: Code duplicated, block: B:32:0x00d1 A[PHI: r1
          0x00d1: PHI (r1v9 java.lang.String) = (r1v6 java.lang.String), (r1v11 java.lang.String) binds: [B:30:0x00ce, B:8:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:35:0x00e5 A[PHI: r1
          0x00e5: PHI (r1v12 java.lang.String) = (r1v9 java.lang.String), (r1v16 java.lang.String) binds: [B:33:0x00e2, B:7:0x0019] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x006c, code lost:
        
            if (r10.m69020V(r2, r9) == r0) goto L37;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x008c, code lost:
        
            if (r2.m69020V(r10, r9) == r0) goto L37;
         */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x00fd, code lost:
        
            if (r10.emit(r2, r9) == r0) goto L37;
         */
        @Override // p314eo.AbstractC13430a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            String string;
            InterfaceC2057v interfaceC2057v;
            b.a aVar;
            Object objM10689f = C2524c.m10689f();
            switch (this.f72080i) {
                case 0:
                    C20234p.m95621b(obj);
                    string = C19614g0.m93920m1(C12763a.this.f72067s).toString();
                    if (string.length() == 0) {
                        C12763a c12763a = C12763a.this;
                        int i10 = R.string.feedback_empty_error;
                        this.f72079h = C13441l.m71974a(string);
                        this.f72080i = 1;
                        break;
                    } else {
                        int length = string.length();
                        C12763a c12763a2 = C12763a.this;
                        if (length >= 15) {
                            c12763a2.f72068t.setValue(c.m69027b((c) C12763a.this.f72068t.getValue(), null, false, false, 3, null));
                            InterfaceC2057v interfaceC2057v2 = C12763a.this.f72070v;
                            b.c cVar = b.c.f72074a;
                            this.f72079h = string;
                            this.f72080i = 3;
                            if (interfaceC2057v2.emit(cVar, this) != objM10689f) {
                                this.f72079h = string;
                                this.f72080i = 4;
                                if (C20917x0.m98062a(120L, this) != objM10689f) {
                                    interfaceC2057v = C12763a.this.f72070v;
                                    aVar = b.a.f72072a;
                                    this.f72079h = string;
                                    this.f72080i = 5;
                                    if (interfaceC2057v.emit(aVar, this) != objM10689f) {
                                        InterfaceC2057v interfaceC2057v3 = C12763a.this.f72070v;
                                        b.C21663b c21663b = new b.C21663b(string);
                                        this.f72079h = C13441l.m71974a(string);
                                        this.f72080i = 6;
                                    }
                                }
                            }
                        } else {
                            int i11 = R.string.feedback_min_length_error;
                            this.f72079h = C13441l.m71974a(string);
                            this.f72080i = 2;
                        }
                        break;
                    }
                    return objM10689f;
                case 1:
                    C20234p.m95621b(obj);
                    return C20221e0.f100007a;
                case 2:
                    C20234p.m95621b(obj);
                    return C20221e0.f100007a;
                case 3:
                    string = (String) this.f72079h;
                    C20234p.m95621b(obj);
                    this.f72079h = string;
                    this.f72080i = 4;
                    if (C20917x0.m98062a(120L, this) != objM10689f) {
                        interfaceC2057v = C12763a.this.f72070v;
                        aVar = b.a.f72072a;
                        this.f72079h = string;
                        this.f72080i = 5;
                        if (interfaceC2057v.emit(aVar, this) != objM10689f) {
                            InterfaceC2057v interfaceC2057v4 = C12763a.this.f72070v;
                            b.C21663b c21663b2 = new b.C21663b(string);
                            this.f72079h = C13441l.m71974a(string);
                            this.f72080i = 6;
                        }
                        break;
                    }
                    return objM10689f;
                case 4:
                    string = (String) this.f72079h;
                    C20234p.m95621b(obj);
                    interfaceC2057v = C12763a.this.f72070v;
                    aVar = b.a.f72072a;
                    this.f72079h = string;
                    this.f72080i = 5;
                    if (interfaceC2057v.emit(aVar, this) != objM10689f) {
                        InterfaceC2057v interfaceC2057v5 = C12763a.this.f72070v;
                        b.C21663b c21663b3 = new b.C21663b(string);
                        this.f72079h = C13441l.m71974a(string);
                        this.f72080i = 6;
                        break;
                    }
                    return objM10689f;
                case 5:
                    string = (String) this.f72079h;
                    C20234p.m95621b(obj);
                    InterfaceC2057v interfaceC2057v6 = C12763a.this.f72070v;
                    b.C21663b c21663b4 = new b.C21663b(string);
                    this.f72079h = C13441l.m71974a(string);
                    this.f72080i = 6;
                    break;
                case 6:
                    C20234p.m95621b(obj);
                    return C20221e0.f100007a;
                default:
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
            }
        }

        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((d) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    public C12763a() {
        InterfaceC2058w<c> interfaceC2058wM8759a = C2045m0.m8759a(new c(null, false, false, 7, null));
        this.f72068t = interfaceC2058wM8759a;
        this.f72069u = C2030f.m8696b(interfaceC2058wM8759a);
        InterfaceC2057v<b> interfaceC2057vM8675a = C2025c0.m8675a(0, 4, EnumC1304a.SUSPEND);
        this.f72070v = interfaceC2057vM8675a;
        this.f72071w = C2030f.m8695a(interfaceC2057vM8675a);
    }

    /* JADX INFO: renamed from: V */
    public final Object m69020V(int i10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        Object objEmit = this.f72070v.emit(new b.d(i10), interfaceC2014e);
        return objEmit == C2524c.m10689f() ? objEmit : C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: W */
    public final InterfaceC2041k0<c> m69021W() {
        return this.f72069u;
    }

    /* JADX INFO: renamed from: X */
    public final void m69022X(String str) {
        boolean z10;
        str.getClass();
        if (str.length() > 500) {
            str = C19618i0.m93942u1(str, 500);
            z10 = true;
        } else {
            z10 = false;
        }
        this.f72067s = str;
        this.f72068t.setValue(new c(str.length() + "/500", str.length() >= 15, z10));
    }

    /* JADX INFO: renamed from: Y */
    public final void m69023Y() {
        m8339P(new d(null));
    }

    /* JADX INFO: renamed from: Z */
    public final void m69024Z() {
        InterfaceC2058w<c> interfaceC2058w = this.f72068t;
        interfaceC2058w.setValue(c.m69027b(interfaceC2058w.getValue(), null, false, false, 3, null));
    }

    public final InterfaceC2021a0<b> getUiEvents() {
        return this.f72071w;
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.mine.feedback.a$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        public a() {
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.mine.feedback.a$b */
    public static abstract class b {

        /* JADX INFO: renamed from: com.zijun.zrun.ui.mine.feedback.a$b$a */
        public static final class a extends b {

            /* JADX INFO: renamed from: a */
            public static final a f72072a = new a();

            public a() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: com.zijun.zrun.ui.mine.feedback.a$b$b, reason: collision with other inner class name */
        public static final class C21663b extends b {

            /* JADX INFO: renamed from: a */
            public final String f72073a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C21663b(String str) {
                super(null);
                str.getClass();
                this.f72073a = str;
            }

            /* JADX INFO: renamed from: a */
            public final String m69025a() {
                return this.f72073a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C21663b) && C15526s.m79938b(this.f72073a, ((C21663b) obj).f72073a);
            }

            public int hashCode() {
                return this.f72073a.hashCode();
            }

            public String toString() {
                return "LaunchEmail(content=" + this.f72073a + ")";
            }
        }

        /* JADX INFO: renamed from: com.zijun.zrun.ui.mine.feedback.a$b$c */
        public static final class c extends b {

            /* JADX INFO: renamed from: a */
            public static final c f72074a = new c();

            public c() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: com.zijun.zrun.ui.mine.feedback.a$b$d */
        public static final class d extends b {

            /* JADX INFO: renamed from: a */
            public final int f72075a;

            public d(int i10) {
                super(null);
                this.f72075a = i10;
            }

            /* JADX INFO: renamed from: a */
            public final int m69026a() {
                return this.f72075a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof d) && this.f72075a == ((d) obj).f72075a;
            }

            public int hashCode() {
                return Integer.hashCode(this.f72075a);
            }

            public String toString() {
                return "ShowToast(messageRes=" + this.f72075a + ")";
            }
        }

        public /* synthetic */ b(C15509j c15509j) {
            this();
        }

        public b() {
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.mine.feedback.a$c */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public final String f72076a;

        /* JADX INFO: renamed from: b */
        public final boolean f72077b;

        /* JADX INFO: renamed from: c */
        public final boolean f72078c;

        public /* synthetic */ c(String str, boolean z10, boolean z11, int i10, C15509j c15509j) {
            this((i10 & 1) != 0 ? "0/500" : str, (i10 & 2) != 0 ? false : z10, (i10 & 4) != 0 ? false : z11);
        }

        /* JADX INFO: renamed from: b */
        public static /* synthetic */ c m69027b(c cVar, String str, boolean z10, boolean z11, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = cVar.f72076a;
            }
            if ((i10 & 2) != 0) {
                z10 = cVar.f72077b;
            }
            if ((i10 & 4) != 0) {
                z11 = cVar.f72078c;
            }
            return cVar.m69028a(str, z10, z11);
        }

        /* JADX INFO: renamed from: a */
        public final c m69028a(String str, boolean z10, boolean z11) {
            str.getClass();
            return new c(str, z10, z11);
        }

        /* JADX INFO: renamed from: c */
        public final String m69029c() {
            return this.f72076a;
        }

        /* JADX INFO: renamed from: d */
        public final boolean m69030d() {
            return this.f72077b;
        }

        /* JADX INFO: renamed from: e */
        public final boolean m69031e() {
            return this.f72078c;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return C15526s.m79938b(this.f72076a, cVar.f72076a) && this.f72077b == cVar.f72077b && this.f72078c == cVar.f72078c;
        }

        public int hashCode() {
            return (((this.f72076a.hashCode() * 31) + Boolean.hashCode(this.f72077b)) * 31) + Boolean.hashCode(this.f72078c);
        }

        public String toString() {
            return "UiState(charCount=" + this.f72076a + ", enableSend=" + this.f72077b + ", showTrimmedTip=" + this.f72078c + ")";
        }

        public c(String str, boolean z10, boolean z11) {
            str.getClass();
            this.f72076a = str;
            this.f72077b = z10;
            this.f72078c = z11;
        }

        public c() {
            this(null, false, false, 7, null);
        }
    }
}
