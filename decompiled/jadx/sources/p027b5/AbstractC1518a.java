package p027b5;

import android.content.Context;
import bo.InterfaceC2014e;
import co.C2524c;
import kotlin.jvm.internal.C15509j;
import no.InterfaceC16571p;
import p275d5.AbstractC12999d;
import p275d5.C12996a;
import p275d5.C12997b;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p518og.InterfaceFutureC16850n;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p766yo.C20834e1;
import p766yo.C20852i;
import p766yo.C20881o0;
import p766yo.InterfaceC20877n0;
import p773z4.C21072b;

/* JADX INFO: renamed from: b5.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1518a {

    /* JADX INFO: renamed from: a */
    public static final b f6997a = new b(null);

    /* JADX INFO: renamed from: b5.a$a */
    public static final class a extends AbstractC1518a {

        /* JADX INFO: renamed from: b */
        public final AbstractC12999d f6998b;

        /* JADX INFO: renamed from: b5.a$a$a, reason: collision with other inner class name */
        @InterfaceC13435f(m71960c = "androidx.privacysandbox.ads.adservices.java.topics.TopicsManagerFutures$Api33Ext4JavaImpl$getTopicsAsync$1", m71961f = "TopicsManagerFutures.kt", m71962l = {56}, m71963m = "invokeSuspend")
        public static final class C21437a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C12997b>, Object> {

            /* JADX INFO: renamed from: h */
            public int f6999h;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ C12996a f7001j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C21437a(C12996a c12996a, InterfaceC2014e<? super C21437a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f7001j = c12996a;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return a.this.new C21437a(this.f7001j, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C12997b> interfaceC2014e) {
                return ((C21437a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f6999h;
                if (i10 != 0) {
                    if (i10 == 1) {
                        C20234p.m95621b(obj);
                        return obj;
                    }
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                AbstractC12999d abstractC12999d = a.this.f6998b;
                C12996a c12996a = this.f7001j;
                this.f6999h = 1;
                Object objMo70135a = abstractC12999d.mo70135a(c12996a, this);
                return objMo70135a == objM10689f ? objM10689f : objMo70135a;
            }
        }

        public a(AbstractC12999d abstractC12999d) {
            abstractC12999d.getClass();
            this.f6998b = abstractC12999d;
        }

        @Override // p027b5.AbstractC1518a
        /* JADX INFO: renamed from: b */
        public InterfaceFutureC16850n<C12997b> mo7982b(C12996a c12996a) {
            c12996a.getClass();
            return C21072b.m98425c(C20852i.m97863b(C20881o0.m98017a(C20834e1.m97805c()), null, null, new C21437a(c12996a, null), 3, null), null, 1, null);
        }
    }

    /* JADX INFO: renamed from: a */
    public static final AbstractC1518a m7981a(Context context) {
        return f6997a.m7984a(context);
    }

    /* JADX INFO: renamed from: b */
    public abstract InterfaceFutureC16850n<C12997b> mo7982b(C12996a c12996a);

    /* JADX INFO: renamed from: b5.a$b */
    public static final class b {
        public /* synthetic */ b(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final AbstractC1518a m7984a(Context context) {
            context.getClass();
            AbstractC12999d abstractC12999dM70136a = AbstractC12999d.f73476a.m70136a(context);
            if (abstractC12999dM70136a != null) {
                return new a(abstractC12999dM70136a);
            }
            return null;
        }

        public b() {
        }
    }
}
