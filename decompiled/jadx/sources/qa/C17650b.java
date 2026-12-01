package qa;

import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.AbstractC1035j;
import androidx.lifecycle.InterfaceC1043n;
import androidx.lifecycle.LifecycleOwner;
import bo.InterfaceC2014e;
import java.io.Closeable;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import no.InterfaceC16571p;
import p020ap.InterfaceC1327w;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p614rp.C18237m;
import p739xn.C20221e0;
import p766yo.C20834e1;
import p766yo.C20852i;
import p766yo.C20881o0;
import p766yo.InterfaceC20877n0;

/* JADX INFO: renamed from: qa.b */
/* JADX INFO: loaded from: classes3.dex */
public class C17650b implements Serializable, Closeable {

    /* JADX INFO: renamed from: a */
    public long f90229a;

    /* JADX INFO: renamed from: b */
    public final long f90230b;

    /* JADX INFO: renamed from: c */
    public final TimeUnit f90231c;

    /* JADX INFO: renamed from: d */
    public final long f90232d;

    /* JADX INFO: renamed from: e */
    public final long f90233e;

    /* JADX INFO: renamed from: f */
    public final List<InterfaceC16571p<C17650b, Long, C20221e0>> f90234f;

    /* JADX INFO: renamed from: g */
    public final List<InterfaceC16571p<C17650b, Long, C20221e0>> f90235g;

    /* JADX INFO: renamed from: h */
    public long f90236h;

    /* JADX INFO: renamed from: i */
    public InterfaceC20877n0 f90237i;

    /* JADX INFO: renamed from: j */
    public InterfaceC1327w<C20221e0> f90238j;

    /* JADX INFO: renamed from: k */
    public long f90239k;

    /* JADX INFO: renamed from: l */
    public EnumC17651c f90240l;

    /* JADX INFO: renamed from: qa.b$a */
    @InterfaceC13435f(m71960c = "com.drake.net.time.Interval$launch$1", m71961f = "Interval.kt", m71962l = {269}, m71963m = "invokeSuspend")
    public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f90241h;

        /* JADX INFO: renamed from: i */
        public int f90242i;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ long f90244k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(long j10, InterfaceC2014e<? super a> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f90244k = j10;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17650b.this.new a(this.f90244k, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x0059 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:17:0x0062  */
        /* JADX WARN: Code duplicated, block: B:20:0x0079 A[LOOP:0: B:18:0x0073->B:20:0x0079, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:23:0x0097  */
        /* JADX WARN: Code duplicated, block: B:27:0x00af  */
        /* JADX WARN: Code duplicated, block: B:31:0x00cd A[LOOP:1: B:29:0x00c7->B:31:0x00cd, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:34:0x00e9  */
        /* JADX WARN: Code duplicated, block: B:38:0x0104  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0057 -> B:15:0x005a). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:17:0x0062
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // p314eo.AbstractC13430a
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            /*
                Method dump skipped, instruction units count: 283
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: qa.C17650b.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: qa.b$b */
    public static final class b extends AbstractC15528u implements InterfaceC16556a<C20221e0> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ LifecycleOwner f90245f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ AbstractC1035j.a f90246g;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ C17650b f90247h;

        /* JADX INFO: renamed from: qa.b$b$a */
        public static final class a implements InterfaceC1043n {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ AbstractC1035j.a f90248a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ C17650b f90249b;

            public a(AbstractC1035j.a aVar, C17650b c17650b) {
                this.f90248a = aVar;
                this.f90249b = c17650b;
            }

            @Override // androidx.lifecycle.InterfaceC1043n
            public void onStateChanged(LifecycleOwner lifecycleOwner, AbstractC1035j.a aVar) {
                lifecycleOwner.getClass();
                aVar.getClass();
                if (this.f90248a == aVar) {
                    this.f90249b.m86191P();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(LifecycleOwner lifecycleOwner, AbstractC1035j.a aVar, C17650b c17650b) {
            super(0);
            this.f90245f = lifecycleOwner;
            this.f90246g = aVar;
            this.f90247h = c17650b;
        }

        /* JADX INFO: renamed from: b */
        public final void m86201b() {
            this.f90245f.getLifecycle().mo5293a(new a(this.f90246g, this.f90247h));
        }

        @Override // no.InterfaceC16556a
        public /* bridge */ /* synthetic */ C20221e0 invoke() {
            m86201b();
            return C20221e0.f100007a;
        }
    }

    public C17650b(long j10, long j11, TimeUnit timeUnit, long j12, long j13) {
        timeUnit.getClass();
        this.f90229a = j10;
        this.f90230b = j11;
        this.f90231c = timeUnit;
        this.f90232d = j12;
        this.f90233e = j13;
        this.f90234f = new ArrayList();
        this.f90235g = new ArrayList();
        this.f90239k = j12;
        this.f90240l = EnumC17651c.STATE_IDLE;
    }

    /* JADX INFO: renamed from: c */
    public static void m86180c(InterfaceC16556a interfaceC16556a) {
        interfaceC16556a.getClass();
        interfaceC16556a.invoke();
    }

    /* JADX INFO: renamed from: e0 */
    public static /* synthetic */ void m86183e0(C17650b c17650b, long j10, int i10, Object obj) {
        if (obj != null) {
            C18237m.m88688a("Super calls with default arguments not supported in this target, function: launch");
            return;
        }
        if ((i10 & 1) != 0) {
            j10 = c17650b.f90231c.toMillis(c17650b.f90233e);
        }
        c17650b.m86195c0(j10);
    }

    /* JADX INFO: renamed from: h0 */
    public static /* synthetic */ C17650b m86185h0(C17650b c17650b, LifecycleOwner lifecycleOwner, AbstractC1035j.a aVar, int i10, Object obj) {
        if (obj != null) {
            C18237m.m88688a("Super calls with default arguments not supported in this target, function: life");
            return null;
        }
        if ((i10 & 2) != 0) {
            aVar = AbstractC1035j.a.ON_DESTROY;
        }
        return c17650b.m86196f0(lifecycleOwner, aVar);
    }

    /* JADX INFO: renamed from: P */
    public final void m86191P() {
        EnumC17651c enumC17651c = this.f90240l;
        EnumC17651c enumC17651c2 = EnumC17651c.STATE_IDLE;
        if (enumC17651c == enumC17651c2) {
            return;
        }
        InterfaceC20877n0 interfaceC20877n0 = this.f90237i;
        if (interfaceC20877n0 != null) {
            C20881o0.m98020d(interfaceC20877n0, null, 1, null);
        }
        this.f90240l = enumC17651c2;
    }

    /* JADX INFO: renamed from: W */
    public final C17650b m86192W(InterfaceC16571p<? super C17650b, ? super Long, C20221e0> interfaceC16571p) {
        interfaceC16571p.getClass();
        this.f90235g.add(interfaceC16571p);
        return this;
    }

    /* JADX INFO: renamed from: Z */
    public final long m86193Z() {
        return this.f90239k;
    }

    /* JADX INFO: renamed from: a0 */
    public final long m86194a0() {
        return this.f90229a;
    }

    /* JADX INFO: renamed from: c0 */
    public final void m86195c0(long j10) {
        InterfaceC20877n0 interfaceC20877n0M98017a = C20881o0.m98017a(C20834e1.m97805c());
        this.f90237i = interfaceC20877n0M98017a;
        if (interfaceC20877n0M98017a != null) {
            C20852i.m97865d(interfaceC20877n0M98017a, null, null, new a(j10, null), 3, null);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        m86191P();
    }

    /* JADX INFO: renamed from: f0 */
    public final C17650b m86196f0(LifecycleOwner lifecycleOwner, AbstractC1035j.a aVar) {
        lifecycleOwner.getClass();
        aVar.getClass();
        m86197i0(new b(lifecycleOwner, aVar, this));
        return this;
    }

    /* JADX INFO: renamed from: i0 */
    public final void m86197i0(final InterfaceC16556a<C20221e0> interfaceC16556a) {
        if (C15526s.m79938b(Looper.myLooper(), Looper.getMainLooper())) {
            interfaceC16556a.invoke();
        } else {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: qa.a
                @Override // java.lang.Runnable
                public final void run() {
                    C17650b.m86180c(interfaceC16556a);
                }
            });
        }
    }

    /* JADX INFO: renamed from: o0 */
    public final void m86198o0(long j10) {
        this.f90239k = j10;
    }

    /* JADX INFO: renamed from: p0 */
    public final C17650b m86199p0() {
        EnumC17651c enumC17651c = this.f90240l;
        EnumC17651c enumC17651c2 = EnumC17651c.STATE_ACTIVE;
        if (enumC17651c == enumC17651c2) {
            return this;
        }
        this.f90240l = enumC17651c2;
        this.f90239k = this.f90232d;
        m86183e0(this, 0L, 1, null);
        return this;
    }

    /* JADX INFO: renamed from: q0 */
    public final C17650b m86200q0(InterfaceC16571p<? super C17650b, ? super Long, C20221e0> interfaceC16571p) {
        interfaceC16571p.getClass();
        this.f90234f.add(interfaceC16571p);
        return this;
    }

    public /* synthetic */ C17650b(long j10, long j11, TimeUnit timeUnit, long j12, long j13, int i10, C15509j c15509j) {
        this(j10, j11, timeUnit, (i10 & 8) != 0 ? 0L : j12, (i10 & 16) != 0 ? 0L : j13);
    }
}
