package com.artillery.wechat.helper;

import com.artillery.wechat.helper.C2788k0;
import com.artillery.wechat.model.ProxyResult;
import kotlin.jvm.internal.C15509j;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: com.artillery.wechat.helper.k0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2788k0 {

    /* JADX INFO: renamed from: b */
    public static final a f13403b = new a(null);

    /* JADX INFO: renamed from: c */
    public static final InterfaceC20227i f13404c = C20228j.m95603a(new InterfaceC16556a() { // from class: i8.x
        @Override // no.InterfaceC16556a
        public final Object invoke() {
            return C2788k0.m12297b();
        }
    });

    /* JADX INFO: renamed from: a */
    public volatile ProxyResult f13405a;

    /* JADX INFO: renamed from: com.artillery.wechat.helper.k0$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public static final b f13406a = new b();

        /* JADX INFO: renamed from: b */
        public static final C2788k0 f13407b = new C2788k0(null);

        /* JADX INFO: renamed from: a */
        public final C2788k0 m12303a() {
            return f13407b;
        }
    }

    public /* synthetic */ C2788k0(C15509j c15509j) {
        this();
    }

    /* JADX INFO: renamed from: b */
    public static final C2788k0 m12297b() {
        return b.f13406a.m12303a();
    }

    /* JADX INFO: renamed from: a */
    public final void m12298a(ProxyResult proxyResult) {
        proxyResult.getClass();
        this.f13405a = proxyResult;
        m12299c();
    }

    /* JADX INFO: renamed from: c */
    public final void m12299c() {
        ProxyResult proxyResult = this.f13405a;
        if (proxyResult != null) {
            AbstractC2799q.m12373a(proxyResult);
        }
    }

    /* JADX INFO: renamed from: d */
    public final ProxyResult m12300d() {
        return this.f13405a == null ? AbstractC2799q.m12390g() : this.f13405a;
    }

    /* JADX INFO: renamed from: com.artillery.wechat.helper.k0$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C2788k0 m12301a() {
            return m12302b();
        }

        /* JADX INFO: renamed from: b */
        public final C2788k0 m12302b() {
            return (C2788k0) C2788k0.f13404c.getValue();
        }

        public a() {
        }
    }

    public C2788k0() {
    }
}
