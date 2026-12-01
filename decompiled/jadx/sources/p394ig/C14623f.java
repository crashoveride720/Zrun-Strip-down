package p394ig;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.RecentlyNonNull;
import com.google.android.gms.internal.consent_sdk.AbstractC9732a;
import com.google.android.gms.internal.consent_sdk.C10199x1;
import com.google.android.gms.internal.consent_sdk.C9998n0;
import java.util.Objects;
import p394ig.C14622e;
import p394ig.InterfaceC14619b;

/* JADX INFO: renamed from: ig.f */
/* JADX INFO: loaded from: classes4.dex */
public final class C14623f {

    /* JADX INFO: renamed from: ig.f$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo58970a(@RecentlyNonNull C14622e c14622e);
    }

    /* JADX INFO: renamed from: ig.f$b */
    public interface b {
        /* JADX INFO: renamed from: b */
        void mo58971b(@RecentlyNonNull InterfaceC14619b interfaceC14619b);
    }

    @RecentlyNonNull
    /* JADX INFO: renamed from: a */
    public static InterfaceC14620c m76146a(@RecentlyNonNull Context context) {
        return AbstractC9732a.m58855a(context).mo58856b();
    }

    /* JADX INFO: renamed from: b */
    public static void m76147b(@RecentlyNonNull final Activity activity, @RecentlyNonNull final InterfaceC14619b.a aVar) {
        AbstractC9732a abstractC9732aM58855a = AbstractC9732a.m58855a(activity);
        if (abstractC9732aM58855a.mo58856b().mo58931c()) {
            aVar.mo71953a(null);
            return;
        }
        abstractC9732aM58855a.mo58858d().m59235c();
        C9998n0 c9998n0Mo58857c = abstractC9732aM58855a.mo58857c();
        C10199x1.m59448a();
        b bVar = new b() { // from class: com.google.android.gms.internal.consent_sdk.l0
            @Override // p394ig.C14623f.b
            /* JADX INFO: renamed from: b */
            public final void mo58971b(InterfaceC14619b interfaceC14619b) {
                interfaceC14619b.mo59043a(activity, aVar);
            }
        };
        Objects.requireNonNull(aVar);
        c9998n0Mo58857c.m59209b(bVar, new a() { // from class: com.google.android.gms.internal.consent_sdk.m0
            @Override // p394ig.C14623f.a
            /* JADX INFO: renamed from: a */
            public final void mo58970a(C14622e c14622e) {
                aVar.mo71953a(c14622e);
            }
        }, true);
    }
}
