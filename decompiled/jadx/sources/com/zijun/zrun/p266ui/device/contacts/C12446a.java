package com.zijun.zrun.p266ui.device.contacts;

import androidx.lifecycle.C1064x0;
import bo.InterfaceC2014e;
import co.C2524c;
import com.qix.library.sdk.BTCommandManager;
import java.util.List;
import kotlin.jvm.internal.C15509j;
import nl.C16510i;
import no.InterfaceC16567l;
import p034bl.C1637f;
import p035bp.C2030f;
import p035bp.C2045m0;
import p035bp.InterfaceC2026d;
import p035bp.InterfaceC2033g0;
import p035bp.InterfaceC2041k0;
import p035bp.InterfaceC2058w;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p499nm.C16545r;
import p585ql.C17762r;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p789zl.C21275b0;
import p789zl.C21328y0;

/* JADX INFO: renamed from: com.zijun.zrun.ui.device.contacts.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C12446a extends C1637f {

    /* JADX INFO: renamed from: s */
    public final C16545r f70185s;

    /* JADX INFO: renamed from: t */
    public final InterfaceC2058w<b> f70186t;

    /* JADX INFO: renamed from: u */
    public final InterfaceC2041k0<b> f70187u;

    /* JADX INFO: renamed from: v */
    public final InterfaceC2058w<Boolean> f70188v;

    /* JADX INFO: renamed from: w */
    public final InterfaceC2041k0<Boolean> f70189w;

    /* JADX INFO: renamed from: x */
    public final InterfaceC2041k0<Integer> f70190x;

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.contacts.a$c */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.contacts.ContactsViewModel$deleteContact$1", m71961f = "ContactsViewModel.kt", m71962l = {52, 53}, m71963m = "invokeSuspend")
    public static final class c extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f70198h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C16510i f70200j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C16510i c16510i, InterfaceC2014e<? super c> interfaceC2014e) {
            super(1, interfaceC2014e);
            this.f70200j = c16510i;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C12446a.this.new c(this.f70200j, interfaceC2014e);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x003d, code lost:
        
            if (r5 == r0) goto L15;
         */
        @Override // p314eo.AbstractC13430a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f70198h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                C16545r c16545r = C12446a.this.f70185s;
                C16510i c16510i = this.f70200j;
                this.f70198h = 1;
                if (c16545r.m83127b(c16510i, this) != objM10689f) {
                }
                return objM10689f;
            }
            if (i10 == 1) {
                C20234p.m95621b(obj);
            } else {
                if (i10 != 2) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            if (((List) obj).isEmpty()) {
                C12446a.this.m67570U();
            }
            return C20221e0.f100007a;
            C16545r c16545r2 = C12446a.this.f70185s;
            this.f70198h = 2;
            obj = c16545r2.m83129d(this);
        }

        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((c) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.contacts.a$d */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.contacts.ContactsViewModel$syncContact$1", m71961f = "ContactsViewModel.kt", m71962l = {95}, m71963m = "invokeSuspend")
    public static final class d extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f70201h;

        /* JADX INFO: renamed from: i */
        public Object f70202i;

        /* JADX INFO: renamed from: j */
        public Object f70203j;

        /* JADX INFO: renamed from: k */
        public Object f70204k;

        /* JADX INFO: renamed from: l */
        public Object f70205l;

        /* JADX INFO: renamed from: m */
        public Object f70206m;

        /* JADX INFO: renamed from: n */
        public Object f70207n;

        /* JADX INFO: renamed from: o */
        public Object f70208o;

        /* JADX INFO: renamed from: p */
        public int f70209p;

        /* JADX INFO: renamed from: q */
        public int f70210q;

        /* JADX INFO: renamed from: r */
        public int f70211r;

        /* JADX INFO: renamed from: s */
        public int f70212s;

        /* JADX INFO: renamed from: t */
        public int f70213t;

        /* JADX INFO: renamed from: u */
        public int f70214u;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ List<C16510i> f70216w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(List<C16510i> list, InterfaceC2014e<? super d> interfaceC2014e) {
            super(1, interfaceC2014e);
            this.f70216w = list;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C12446a.this.new d(this.f70216w, interfaceC2014e);
        }

        /* JADX WARN: Code duplicated, block: B:18:0x0084 A[Catch: all -> 0x0038, Exception -> 0x003b, TryCatch #0 {Exception -> 0x003b, blocks: (B:6:0x0031, B:27:0x00fe, B:31:0x0107, B:32:0x010a, B:36:0x0122, B:16:0x007e, B:18:0x0084, B:20:0x008c, B:21:0x008f, B:23:0x00be, B:15:0x0048), top: B:46:0x0009, outer: #1 }] */
        /* JADX WARN: Code duplicated, block: B:20:0x008c A[Catch: all -> 0x0038, Exception -> 0x003b, TryCatch #0 {Exception -> 0x003b, blocks: (B:6:0x0031, B:27:0x00fe, B:31:0x0107, B:32:0x010a, B:36:0x0122, B:16:0x007e, B:18:0x0084, B:20:0x008c, B:21:0x008f, B:23:0x00be, B:15:0x0048), top: B:46:0x0009, outer: #1 }] */
        /* JADX WARN: Code duplicated, block: B:23:0x00be A[Catch: all -> 0x0038, Exception -> 0x003b, TryCatch #0 {Exception -> 0x003b, blocks: (B:6:0x0031, B:27:0x00fe, B:31:0x0107, B:32:0x010a, B:36:0x0122, B:16:0x007e, B:18:0x0084, B:20:0x008c, B:21:0x008f, B:23:0x00be, B:15:0x0048), top: B:46:0x0009, outer: #1 }] */
        /* JADX WARN: Code duplicated, block: B:25:0x00fc A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:26:0x00fd  */
        /* JADX WARN: Code duplicated, block: B:34:0x011e  */
        /* JADX WARN: Code duplicated, block: B:35:0x0121  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x00bc -> B:32:0x010a). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00fd -> B:27:0x00fe). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // p314eo.AbstractC13430a
        public final java.lang.Object invokeSuspend(java.lang.Object r19) {
            /*
                Method dump skipped, instruction units count: 367
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.zijun.zrun.p266ui.device.contacts.C12446a.d.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((d) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.contacts.a$e */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.contacts.ContactsViewModel$syncContactsMaximumNum$1", m71961f = "ContactsViewModel.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class e extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f70217h;

        public e(InterfaceC2014e<? super e> interfaceC2014e) {
            super(1, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return new e(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f70217h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            BTCommandManager.getInstance().command_a2d_getTotalContacts();
            return C20221e0.f100007a;
        }

        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((e) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    public C12446a(C16545r c16545r) {
        c16545r.getClass();
        this.f70185s = c16545r;
        InterfaceC2058w<b> interfaceC2058wM8759a = C2045m0.m8759a(new b(0, 0, false, 7, null));
        this.f70186t = interfaceC2058wM8759a;
        this.f70187u = C2030f.m8696b(interfaceC2058wM8759a);
        InterfaceC2058w<Boolean> interfaceC2058wM8759a2 = C2045m0.m8759a(Boolean.FALSE);
        this.f70188v = interfaceC2058wM8759a2;
        this.f70189w = C2030f.m8696b(interfaceC2058wM8759a2);
        this.f70190x = C2030f.m8692F(C17762r.f90892k1.m86958a().m86802L1(), C1064x0.m5375a(this), InterfaceC2033g0.a.m8724b(InterfaceC2033g0.f9327a, 5000L, 0L, 2, null), 0);
    }

    /* JADX INFO: renamed from: U */
    public final void m67570U() {
        byte[] bArrM99161d = C21275b0.m99161d(C21275b0.f103086a, "function_bytes", null, 2, null);
        if (bArrM99161d.length >= 8) {
            BTCommandManager.getInstance().command_a2d_sendContacts(null, C21328y0.f103277a.m99412h(bArrM99161d, 48) == 1);
        }
    }

    /* JADX INFO: renamed from: V */
    public final int m67571V(int i10, int i11) {
        return Math.max(i10 - i11, 0);
    }

    /* JADX INFO: renamed from: W */
    public final void m67572W(C16510i c16510i) {
        c16510i.getClass();
        m8339P(new c(c16510i, null));
    }

    /* JADX INFO: renamed from: X */
    public final InterfaceC2026d<List<C16510i>> m67573X() {
        return this.f70185s.m83128c();
    }

    /* JADX INFO: renamed from: Y */
    public final InterfaceC2041k0<Integer> m67574Y() {
        return this.f70190x;
    }

    /* JADX INFO: renamed from: Z */
    public final InterfaceC2041k0<b> m67575Z() {
        return this.f70187u;
    }

    /* JADX INFO: renamed from: a0 */
    public final InterfaceC2041k0<Boolean> m67576a0() {
        return this.f70189w;
    }

    /* JADX INFO: renamed from: b0 */
    public final void m67577b0(List<C16510i> list) {
        list.getClass();
        m8339P(new d(list, null));
    }

    /* JADX INFO: renamed from: c0 */
    public final void m67578c0() {
        m8339P(new e(null));
    }

    /* JADX INFO: renamed from: d0 */
    public final a m67579d0(int i10) {
        int iIntValue = this.f70190x.getValue().intValue();
        if (iIntValue <= 0) {
            return a.b.f70193a;
        }
        return i10 > iIntValue ? new a.C21600a(i10, iIntValue) : a.c.f70194a;
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.contacts.a$a */
    public static abstract class a {

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.contacts.a$a$a, reason: collision with other inner class name */
        public static final class C21600a extends a {

            /* JADX INFO: renamed from: a */
            public final int f70191a;

            /* JADX INFO: renamed from: b */
            public final int f70192b;

            public C21600a(int i10, int i11) {
                super(null);
                this.f70191a = i10;
                this.f70192b = i11;
            }

            /* JADX INFO: renamed from: a */
            public final int m67580a() {
                return this.f70191a;
            }

            /* JADX INFO: renamed from: b */
            public final int m67581b() {
                return this.f70192b;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C21600a)) {
                    return false;
                }
                C21600a c21600a = (C21600a) obj;
                return this.f70191a == c21600a.f70191a && this.f70192b == c21600a.f70192b;
            }

            public int hashCode() {
                return (Integer.hashCode(this.f70191a) * 31) + Integer.hashCode(this.f70192b);
            }

            public String toString() {
                return "ExceedLimit(current=" + this.f70191a + ", max=" + this.f70192b + ")";
            }
        }

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.contacts.a$a$b */
        public static final class b extends a {

            /* JADX INFO: renamed from: a */
            public static final b f70193a = new b();

            public b() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.contacts.a$a$c */
        public static final class c extends a {

            /* JADX INFO: renamed from: a */
            public static final c f70194a = new c();

            public c() {
                super(null);
            }
        }

        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        public a() {
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.contacts.a$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final int f70195a;

        /* JADX INFO: renamed from: b */
        public final int f70196b;

        /* JADX INFO: renamed from: c */
        public final boolean f70197c;

        public /* synthetic */ b(int i10, int i11, boolean z10, int i12, C15509j c15509j) {
            this((i12 & 1) != 0 ? 0 : i10, (i12 & 2) != 0 ? 0 : i11, (i12 & 4) != 0 ? false : z10);
        }

        /* JADX INFO: renamed from: a */
        public final int m67582a() {
            return this.f70195a;
        }

        /* JADX INFO: renamed from: b */
        public final int m67583b() {
            int i10 = this.f70196b;
            if (i10 > 0) {
                return (this.f70195a * 100) / i10;
            }
            return 100;
        }

        /* JADX INFO: renamed from: c */
        public final int m67584c() {
            return this.f70196b;
        }

        /* JADX INFO: renamed from: d */
        public final boolean m67585d() {
            return this.f70197c;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f70195a == bVar.f70195a && this.f70196b == bVar.f70196b && this.f70197c == bVar.f70197c;
        }

        public int hashCode() {
            return (((Integer.hashCode(this.f70195a) * 31) + Integer.hashCode(this.f70196b)) * 31) + Boolean.hashCode(this.f70197c);
        }

        public String toString() {
            return "SyncProgress(current=" + this.f70195a + ", total=" + this.f70196b + ", isCompleted=" + this.f70197c + ")";
        }

        public b(int i10, int i11, boolean z10) {
            this.f70195a = i10;
            this.f70196b = i11;
            this.f70197c = z10;
        }

        public b() {
            this(0, 0, false, 7, null);
        }
    }
}
