package p370he;

import ae.C0195o;
import android.net.Uri;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.b40;
import com.google.android.gms.internal.ads.ff4;
import com.google.android.gms.internal.ads.sk0;
import java.util.ArrayList;
import java.util.Objects;
import p680vd.C19327a0;
import p781zd.C21183m1;

/* JADX INFO: renamed from: he.k1 */
/* JADX INFO: loaded from: classes3.dex */
public final class C14284k1 implements ff4 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ sk0 f78847a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f78848b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ BinderC14297r f78849c;

    public C14284k1(BinderC14297r binderC14297r, sk0 sk0Var, boolean z10) {
        this.f78847a = sk0Var;
        this.f78848b = z10;
        Objects.requireNonNull(binderC14297r);
        this.f78849c = binderC14297r;
    }

    @Override // com.google.android.gms.internal.ads.ff4
    /* JADX INFO: renamed from: a */
    public final void mo46076a(Throwable th2) {
        try {
            sk0 sk0Var = this.f78847a;
            String message = th2.getMessage();
            StringBuilder sb2 = new StringBuilder(String.valueOf(message).length() + 16);
            sb2.append("Internal error: ");
            sb2.append(message);
            sk0Var.mo54721n(sb2.toString());
        } catch (RemoteException e10) {
            int i10 = C21183m1.f102850b;
            C0195o.m905d("", e10);
        }
    }

    @Override // com.google.android.gms.internal.ads.ff4
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ void mo46077b(Object obj) {
        ArrayList<Uri> arrayList = (ArrayList) obj;
        try {
            this.f78847a.mo54720l3(arrayList);
            BinderC14297r binderC14297r = this.f78849c;
            if (!binderC14297r.m75031c6() && !this.f78848b) {
                return;
            }
            for (Uri uri : arrayList) {
                if (binderC14297r.m75016B6(uri)) {
                    binderC14297r.m75030b6().m53395b(BinderC14297r.m75015z6(uri, binderC14297r.m75041m6(), "1").toString(), null, null, null);
                } else {
                    if (((Boolean) C19327a0.m93451c().m58502d(b40.f43512J8)).booleanValue()) {
                        binderC14297r.m75030b6().m53395b(uri.toString(), null, null, null);
                    }
                }
            }
        } catch (RemoteException e10) {
            int i10 = C21183m1.f102850b;
            C0195o.m905d("", e10);
        }
    }
}
