package androidx.lifecycle;

import android.os.Bundle;
import java.util.Map;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import p430k5.C15239d;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: androidx.lifecycle.o0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1046o0 implements C15239d.c {

    /* JADX INFO: renamed from: a */
    public final C15239d f4559a;

    /* JADX INFO: renamed from: b */
    public boolean f4560b;

    /* JADX INFO: renamed from: c */
    public Bundle f4561c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC20227i f4562d;

    /* JADX INFO: renamed from: androidx.lifecycle.o0$a */
    public static final class a extends AbstractC15528u implements InterfaceC16556a<C1048p0> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC1018b1 f4563f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC1018b1 interfaceC1018b1) {
            super(0);
            this.f4563f = interfaceC1018b1;
        }

        @Override // no.InterfaceC16556a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final C1048p0 invoke() {
            return C1044n0.m5323e(this.f4563f);
        }
    }

    public C1046o0(C15239d c15239d, InterfaceC1018b1 interfaceC1018b1) {
        c15239d.getClass();
        interfaceC1018b1.getClass();
        this.f4559a = c15239d;
        this.f4562d = C20228j.m95603a(new a(interfaceC1018b1));
    }

    /* JADX INFO: renamed from: a */
    public final Bundle m5325a(String str) {
        str.getClass();
        m5327c();
        Bundle bundle = this.f4561c;
        Bundle bundle2 = bundle != null ? bundle.getBundle(str) : null;
        Bundle bundle3 = this.f4561c;
        if (bundle3 != null) {
            bundle3.remove(str);
        }
        Bundle bundle4 = this.f4561c;
        if (bundle4 != null && bundle4.isEmpty()) {
            this.f4561c = null;
        }
        return bundle2;
    }

    /* JADX INFO: renamed from: b */
    public final C1048p0 m5326b() {
        return (C1048p0) this.f4562d.getValue();
    }

    /* JADX INFO: renamed from: c */
    public final void m5327c() {
        if (this.f4560b) {
            return;
        }
        Bundle bundleM78875b = this.f4559a.m78875b("androidx.lifecycle.internal.SavedStateHandlesProvider");
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f4561c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        if (bundleM78875b != null) {
            bundle.putAll(bundleM78875b);
        }
        this.f4561c = bundle;
        this.f4560b = true;
        m5326b();
    }

    @Override // p430k5.C15239d.c
    /* JADX INFO: renamed from: e */
    public Bundle mo1958e() {
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f4561c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        for (Map.Entry<String, C1038k0> entry : m5326b().m5329O().entrySet()) {
            String key = entry.getKey();
            Bundle bundleMo1958e = entry.getValue().m5308c().mo1958e();
            if (!C15526s.m79938b(bundleMo1958e, Bundle.EMPTY)) {
                bundle.putBundle(key, bundleMo1958e);
            }
        }
        this.f4560b = false;
        return bundle;
    }
}
