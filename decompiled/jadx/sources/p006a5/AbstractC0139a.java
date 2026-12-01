package p006a5;

import android.content.Context;
import android.net.Uri;
import android.view.InputEvent;
import bo.InterfaceC2014e;
import co.C2524c;
import kotlin.jvm.internal.C15509j;
import no.InterfaceC16571p;
import p043c5.AbstractC2127n;
import p043c5.C2114a;
import p043c5.C2128o;
import p043c5.C2129p;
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

/* JADX INFO: renamed from: a5.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0139a {

    /* JADX INFO: renamed from: a */
    public static final b f554a = new b(null);

    /* JADX INFO: renamed from: a5.a$a */
    public static final class a extends AbstractC0139a {

        /* JADX INFO: renamed from: b */
        public final AbstractC2127n f555b;

        /* JADX INFO: renamed from: a5.a$a$a, reason: collision with other inner class name */
        @InterfaceC13435f(m71960c = "androidx.privacysandbox.ads.adservices.java.measurement.MeasurementManagerFutures$Api33Ext5JavaImpl$getMeasurementApiStatusAsync$1", m71961f = "MeasurementManagerFutures.kt", m71962l = {169}, m71963m = "invokeSuspend")
        public static final class C21382a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super Integer>, Object> {

            /* JADX INFO: renamed from: h */
            public int f556h;

            public C21382a(InterfaceC2014e<? super C21382a> interfaceC2014e) {
                super(2, interfaceC2014e);
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return a.this.new C21382a(interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super Integer> interfaceC2014e) {
                return ((C21382a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f556h;
                if (i10 != 0) {
                    if (i10 == 1) {
                        C20234p.m95621b(obj);
                        return obj;
                    }
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                AbstractC2127n abstractC2127n = a.this.f555b;
                this.f556h = 1;
                Object objMo9089a = abstractC2127n.mo9089a(this);
                return objMo9089a == objM10689f ? objM10689f : objMo9089a;
            }
        }

        /* JADX INFO: renamed from: a5.a$a$b */
        @InterfaceC13435f(m71960c = "androidx.privacysandbox.ads.adservices.java.measurement.MeasurementManagerFutures$Api33Ext5JavaImpl$registerSourceAsync$1", m71961f = "MeasurementManagerFutures.kt", m71962l = {133}, m71963m = "invokeSuspend")
        public static final class b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f558h;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Uri f560j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ InputEvent f561k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(Uri uri, InputEvent inputEvent, InterfaceC2014e<? super b> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f560j = uri;
                this.f561k = inputEvent;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return a.this.new b(this.f560j, this.f561k, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f558h;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    AbstractC2127n abstractC2127n = a.this.f555b;
                    Uri uri = this.f560j;
                    InputEvent inputEvent = this.f561k;
                    this.f558h = 1;
                    if (abstractC2127n.mo9090b(uri, inputEvent, this) == objM10689f) {
                        return objM10689f;
                    }
                } else {
                    if (i10 != 1) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                }
                return C20221e0.f100007a;
            }
        }

        /* JADX INFO: renamed from: a5.a$a$c */
        @InterfaceC13435f(m71960c = "androidx.privacysandbox.ads.adservices.java.measurement.MeasurementManagerFutures$Api33Ext5JavaImpl$registerTriggerAsync$1", m71961f = "MeasurementManagerFutures.kt", m71962l = {141}, m71963m = "invokeSuspend")
        public static final class c extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f562h;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Uri f564j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(Uri uri, InterfaceC2014e<? super c> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f564j = uri;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return a.this.new c(this.f564j, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((c) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f562h;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    AbstractC2127n abstractC2127n = a.this.f555b;
                    Uri uri = this.f564j;
                    this.f562h = 1;
                    if (abstractC2127n.mo9091c(uri, this) == objM10689f) {
                        return objM10689f;
                    }
                } else {
                    if (i10 != 1) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                }
                return C20221e0.f100007a;
            }
        }

        public a(AbstractC2127n abstractC2127n) {
            abstractC2127n.getClass();
            this.f555b = abstractC2127n;
        }

        @Override // p006a5.AbstractC0139a
        /* JADX INFO: renamed from: b */
        public InterfaceFutureC16850n<Integer> mo695b() {
            return C21072b.m98425c(C20852i.m97863b(C20881o0.m98017a(C20834e1.m97803a()), null, null, new C21382a(null), 3, null), null, 1, null);
        }

        @Override // p006a5.AbstractC0139a
        /* JADX INFO: renamed from: c */
        public InterfaceFutureC16850n<C20221e0> mo696c(Uri uri, InputEvent inputEvent) {
            uri.getClass();
            return C21072b.m98425c(C20852i.m97863b(C20881o0.m98017a(C20834e1.m97803a()), null, null, new b(uri, inputEvent, null), 3, null), null, 1, null);
        }

        /* JADX INFO: renamed from: e */
        public InterfaceFutureC16850n<C20221e0> m698e(C2114a c2114a) {
            throw null;
        }

        /* JADX INFO: renamed from: f */
        public InterfaceFutureC16850n<C20221e0> m699f(Uri uri) {
            uri.getClass();
            return C21072b.m98425c(C20852i.m97863b(C20881o0.m98017a(C20834e1.m97803a()), null, null, new c(uri, null), 3, null), null, 1, null);
        }

        /* JADX INFO: renamed from: g */
        public InterfaceFutureC16850n<C20221e0> m700g(C2128o c2128o) {
            throw null;
        }

        /* JADX INFO: renamed from: h */
        public InterfaceFutureC16850n<C20221e0> m701h(C2129p c2129p) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final AbstractC0139a m694a(Context context) {
        return f554a.m702a(context);
    }

    /* JADX INFO: renamed from: b */
    public abstract InterfaceFutureC16850n<Integer> mo695b();

    /* JADX INFO: renamed from: c */
    public abstract InterfaceFutureC16850n<C20221e0> mo696c(Uri uri, InputEvent inputEvent);

    /* JADX INFO: renamed from: a5.a$b */
    public static final class b {
        public /* synthetic */ b(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final AbstractC0139a m702a(Context context) {
            context.getClass();
            AbstractC2127n abstractC2127nM9102a = AbstractC2127n.f9755a.m9102a(context);
            if (abstractC2127nM9102a != null) {
                return new a(abstractC2127nM9102a);
            }
            return null;
        }

        public b() {
        }
    }
}
