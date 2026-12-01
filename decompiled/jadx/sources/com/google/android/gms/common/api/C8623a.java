package com.google.android.gms.common.api;

import android.accounts.Account;
import android.content.Context;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.C8623a.d;
import com.google.android.gms.common.internal.AbstractC8669c;
import com.google.android.gms.common.internal.C8672d;
import com.google.android.gms.common.internal.C8690k;
import com.google.android.gms.common.internal.InterfaceC8681g;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.Set;
import p516oe.InterfaceC16783d;
import p516oe.InterfaceC16804k;

/* JADX INFO: renamed from: com.google.android.gms.common.api.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C8623a<O extends d> {

    /* JADX INFO: renamed from: a */
    public final a<?, O> f42204a;

    /* JADX INFO: renamed from: b */
    public final g<?> f42205b;

    /* JADX INFO: renamed from: c */
    public final String f42206c;

    /* JADX INFO: renamed from: com.google.android.gms.common.api.a$a */
    @VisibleForTesting
    public static abstract class a<T extends f, O> extends e<T, O> {
        @Deprecated
        /* JADX INFO: renamed from: a */
        public T mo45603a(Context context, Looper looper, C8672d c8672d, O o10, AbstractC8628f.a aVar, AbstractC8628f.b bVar) {
            return (T) mo45604b(context, looper, c8672d, o10, aVar, bVar);
        }

        /* JADX INFO: renamed from: b */
        public T mo45604b(Context context, Looper looper, C8672d c8672d, O o10, InterfaceC16783d interfaceC16783d, InterfaceC16804k interfaceC16804k) {
            throw new UnsupportedOperationException("buildClient must be implemented");
        }
    }

    /* JADX INFO: renamed from: com.google.android.gms.common.api.a$b */
    public interface b {
    }

    /* JADX INFO: renamed from: com.google.android.gms.common.api.a$c */
    public static class c<C extends b> {
    }

    /* JADX INFO: renamed from: com.google.android.gms.common.api.a$e */
    @VisibleForTesting
    public static abstract class e<T extends b, O> {
    }

    /* JADX INFO: renamed from: com.google.android.gms.common.api.a$f */
    public interface f extends b {
        /* JADX INFO: renamed from: a */
        String m45606a();

        /* JADX INFO: renamed from: b */
        void m45607b(AbstractC8669c.c cVar);

        /* JADX INFO: renamed from: c */
        boolean m45608c();

        /* JADX INFO: renamed from: d */
        boolean mo45609d();

        void disconnect();

        void disconnect(String str);

        /* JADX INFO: renamed from: e */
        Set<Scope> mo45610e();

        /* JADX INFO: renamed from: f */
        void m45611f(InterfaceC8681g interfaceC8681g, Set<Scope> set);

        /* JADX INFO: renamed from: g */
        void m45612g(AbstractC8669c.e eVar);

        /* JADX INFO: renamed from: i */
        int m45613i();

        boolean isConnected();

        boolean isConnecting();

        /* JADX INFO: renamed from: j */
        Feature[] m45614j();

        /* JADX INFO: renamed from: k */
        String m45615k();
    }

    /* JADX INFO: renamed from: com.google.android.gms.common.api.a$g */
    @VisibleForTesting
    public static final class g<C extends f> extends c<C> {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <C extends f> C8623a(String str, a<C, O> aVar, g<C> gVar) {
        C8690k.m45798j(aVar, "Cannot construct an Api with a null ClientBuilder");
        C8690k.m45798j(gVar, "Cannot construct an Api with a null ClientKey");
        this.f42206c = str;
        this.f42204a = aVar;
        this.f42205b = gVar;
    }

    /* JADX INFO: renamed from: a */
    public final a<?, O> m45601a() {
        return this.f42204a;
    }

    /* JADX INFO: renamed from: b */
    public final String m45602b() {
        return this.f42206c;
    }

    /* JADX INFO: renamed from: com.google.android.gms.common.api.a$d */
    public interface d {

        /* JADX INFO: renamed from: k1 */
        public static final c f42207k1 = new c(null);

        /* JADX INFO: renamed from: com.google.android.gms.common.api.a$d$a */
        public interface a extends d {
            Account getAccount();
        }

        /* JADX INFO: renamed from: com.google.android.gms.common.api.a$d$b */
        public interface b extends d {
            /* JADX INFO: renamed from: g */
            GoogleSignInAccount m45605g();
        }

        /* JADX INFO: renamed from: com.google.android.gms.common.api.a$d$c */
        public static final class c implements d {
            public c() {
            }

            public /* synthetic */ c(C8637n c8637n) {
            }
        }
    }
}
