package p430k5;

import android.os.Bundle;
import androidx.lifecycle.AbstractC1035j;
import kotlin.jvm.internal.C15509j;
import okhttp3.C16878b;
import p614rp.C18248r0;

/* JADX INFO: renamed from: k5.e */
/* JADX INFO: loaded from: classes.dex */
public final class C15240e {

    /* JADX INFO: renamed from: d */
    public static final a f82378d = new a(null);

    /* JADX INFO: renamed from: a */
    public final InterfaceC15241f f82379a;

    /* JADX INFO: renamed from: b */
    public final C15239d f82380b;

    /* JADX INFO: renamed from: c */
    public boolean f82381c;

    public C15240e(InterfaceC15241f interfaceC15241f) {
        this.f82379a = interfaceC15241f;
        this.f82380b = new C15239d();
    }

    /* JADX INFO: renamed from: a */
    public static final C15240e m78882a(InterfaceC15241f interfaceC15241f) {
        return f82378d.m78887a(interfaceC15241f);
    }

    /* JADX INFO: renamed from: b */
    public final C15239d m78883b() {
        return this.f82380b;
    }

    /* JADX INFO: renamed from: c */
    public final void m78884c() {
        AbstractC1035j lifecycle = this.f82379a.getLifecycle();
        if (lifecycle.mo5294b() != AbstractC1035j.b.INITIALIZED) {
            C18248r0.m88772a("Restarter must be created only during owner's initialization stage");
            return;
        }
        lifecycle.mo5293a(new C15237b(this.f82379a));
        this.f82380b.m78877d(lifecycle);
        this.f82381c = true;
    }

    /* JADX INFO: renamed from: d */
    public final void m78885d(Bundle bundle) {
        if (!this.f82381c) {
            m78884c();
        }
        AbstractC1035j lifecycle = this.f82379a.getLifecycle();
        if (lifecycle.mo5294b().m5305b(AbstractC1035j.b.STARTED)) {
            C16878b.m84288a("performRestore cannot be called when owner is ", lifecycle.mo5294b());
        } else {
            this.f82380b.m78878e(bundle);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m78886e(Bundle bundle) {
        bundle.getClass();
        this.f82380b.m78879f(bundle);
    }

    /* JADX INFO: renamed from: k5.e$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C15240e m78887a(InterfaceC15241f interfaceC15241f) {
            interfaceC15241f.getClass();
            return new C15240e(interfaceC15241f, null);
        }

        public a() {
        }
    }

    public /* synthetic */ C15240e(InterfaceC15241f interfaceC15241f, C15509j c15509j) {
        this(interfaceC15241f);
    }
}
