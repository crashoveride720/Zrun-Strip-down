package p043c5;

import android.adservices.measurement.DeletionRequest;
import android.adservices.measurement.MeasurementManager;
import android.adservices.measurement.WebSourceRegistrationRequest;
import android.adservices.measurement.WebTriggerRegistrationRequest;
import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Uri;
import android.util.Log;
import android.view.InputEvent;
import bo.InterfaceC2014e;
import co.C2523b;
import co.C2524c;
import kotlin.jvm.internal.C15509j;
import p314eo.C13437h;
import p566q1.C17546p;
import p739xn.C20221e0;
import p747y4.C20532b;
import p766yo.C20876n;

/* JADX INFO: renamed from: c5.n */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2127n {

    /* JADX INFO: renamed from: a */
    public static final b f9755a = new b(null);

    /* JADX INFO: renamed from: a */
    public abstract Object mo9089a(InterfaceC2014e<? super Integer> interfaceC2014e);

    /* JADX INFO: renamed from: b */
    public abstract Object mo9090b(Uri uri, InputEvent inputEvent, InterfaceC2014e<? super C20221e0> interfaceC2014e);

    /* JADX INFO: renamed from: c */
    public abstract Object mo9091c(Uri uri, InterfaceC2014e<? super C20221e0> interfaceC2014e);

    /* JADX INFO: renamed from: c5.n$b */
    public static final class b {
        public /* synthetic */ b(C15509j c15509j) {
            this();
        }

        @SuppressLint({"NewApi", "ClassVerificationFailure"})
        /* JADX INFO: renamed from: a */
        public final AbstractC2127n m9102a(Context context) {
            context.getClass();
            StringBuilder sb2 = new StringBuilder("AdServicesInfo.version=");
            C20532b c20532b = C20532b.f101145a;
            sb2.append(c20532b.m96903a());
            Log.d("MeasurementManager", sb2.toString());
            if (c20532b.m96903a() >= 5) {
                return new a(context);
            }
            return null;
        }

        public b() {
        }
    }

    /* JADX INFO: renamed from: c5.n$a */
    @SuppressLint({"NewApi", "ClassVerificationFailure"})
    public static final class a extends AbstractC2127n {

        /* JADX INFO: renamed from: b */
        public final MeasurementManager f9756b;

        /* JADX WARN: Illegal instructions before constructor call */
        public a(Context context) {
            context.getClass();
            Object systemService = context.getSystemService((Class<Object>) C2119f.m9082a());
            systemService.getClass();
            this(C2120g.m9083a(systemService));
        }

        @Override // p043c5.AbstractC2127n
        /* JADX INFO: renamed from: a */
        public Object mo9089a(InterfaceC2014e<? super Integer> interfaceC2014e) {
            C20876n c20876n = new C20876n(C2523b.m10686c(interfaceC2014e), 1);
            c20876n.m97993G();
            this.f9756b.getMeasurementApiStatus(new ExecutorC2126m(), C17546p.m85596a(c20876n));
            Object objM97990A = c20876n.m97990A();
            if (objM97990A == C2524c.m10689f()) {
                C13437h.m71971c(interfaceC2014e);
            }
            return objM97990A;
        }

        @Override // p043c5.AbstractC2127n
        /* JADX INFO: renamed from: b */
        public Object mo9090b(Uri uri, InputEvent inputEvent, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            C20876n c20876n = new C20876n(C2523b.m10686c(interfaceC2014e), 1);
            c20876n.m97993G();
            this.f9756b.registerSource(uri, inputEvent, new ExecutorC2126m(), C17546p.m85596a(c20876n));
            Object objM97990A = c20876n.m97990A();
            if (objM97990A == C2524c.m10689f()) {
                C13437h.m71971c(interfaceC2014e);
            }
            return objM97990A == C2524c.m10689f() ? objM97990A : C20221e0.f100007a;
        }

        @Override // p043c5.AbstractC2127n
        /* JADX INFO: renamed from: c */
        public Object mo9091c(Uri uri, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            C20876n c20876n = new C20876n(C2523b.m10686c(interfaceC2014e), 1);
            c20876n.m97993G();
            this.f9756b.registerTrigger(uri, new ExecutorC2126m(), C17546p.m85596a(c20876n));
            Object objM97990A = c20876n.m97990A();
            if (objM97990A == C2524c.m10689f()) {
                C13437h.m71971c(interfaceC2014e);
            }
            return objM97990A == C2524c.m10689f() ? objM97990A : C20221e0.f100007a;
        }

        /* JADX INFO: renamed from: h */
        public final DeletionRequest m9096h(C2114a c2114a) {
            C2124k.m9087a();
            throw null;
        }

        /* JADX INFO: renamed from: i */
        public final WebSourceRegistrationRequest m9097i(C2128o c2128o) {
            C2125l.m9088a();
            throw null;
        }

        /* JADX INFO: renamed from: j */
        public final WebTriggerRegistrationRequest m9098j(C2129p c2129p) {
            C2116c.m9079a();
            throw null;
        }

        /* JADX INFO: renamed from: k */
        public Object m9099k(C2114a c2114a, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            C20876n c20876n = new C20876n(C2523b.m10686c(interfaceC2014e), 1);
            c20876n.m97993G();
            this.f9756b.deleteRegistrations(m9096h(c2114a), new ExecutorC2126m(), C17546p.m85596a(c20876n));
            Object objM97990A = c20876n.m97990A();
            if (objM97990A == C2524c.m10689f()) {
                C13437h.m71971c(interfaceC2014e);
            }
            return objM97990A == C2524c.m10689f() ? objM97990A : C20221e0.f100007a;
        }

        /* JADX INFO: renamed from: l */
        public Object m9100l(C2128o c2128o, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            C20876n c20876n = new C20876n(C2523b.m10686c(interfaceC2014e), 1);
            c20876n.m97993G();
            this.f9756b.registerWebSource(m9097i(c2128o), new ExecutorC2126m(), C17546p.m85596a(c20876n));
            Object objM97990A = c20876n.m97990A();
            if (objM97990A == C2524c.m10689f()) {
                C13437h.m71971c(interfaceC2014e);
            }
            return objM97990A == C2524c.m10689f() ? objM97990A : C20221e0.f100007a;
        }

        /* JADX INFO: renamed from: m */
        public Object m9101m(C2129p c2129p, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            C20876n c20876n = new C20876n(C2523b.m10686c(interfaceC2014e), 1);
            c20876n.m97993G();
            this.f9756b.registerWebTrigger(m9098j(c2129p), new ExecutorC2126m(), C17546p.m85596a(c20876n));
            Object objM97990A = c20876n.m97990A();
            if (objM97990A == C2524c.m10689f()) {
                C13437h.m71971c(interfaceC2014e);
            }
            return objM97990A == C2524c.m10689f() ? objM97990A : C20221e0.f100007a;
        }

        public a(MeasurementManager measurementManager) {
            measurementManager.getClass();
            this.f9756b = measurementManager;
        }
    }
}
