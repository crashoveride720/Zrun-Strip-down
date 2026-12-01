package p370he;

import ae.C0195o;
import android.net.Uri;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.b40;
import com.google.android.gms.internal.ads.ff4;
import com.google.android.gms.internal.ads.sk0;
import java.util.List;
import java.util.Objects;
import p680vd.C19327a0;
import p781zd.C21183m1;

/* JADX INFO: renamed from: he.c */
/* JADX INFO: loaded from: classes3.dex */
public final class C14258c implements ff4 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ sk0 f78796a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f78797b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ BinderC14297r f78798c;

    public C14258c(BinderC14297r binderC14297r, sk0 sk0Var, boolean z10) {
        this.f78796a = sk0Var;
        this.f78797b = z10;
        Objects.requireNonNull(binderC14297r);
        this.f78798c = binderC14297r;
    }

    @Override // com.google.android.gms.internal.ads.ff4
    /* JADX INFO: renamed from: a */
    public final void mo46076a(Throwable th2) {
        try {
            sk0 sk0Var = this.f78796a;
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
        List<Uri> list = (List) obj;
        try {
            BinderC14297r binderC14297r = this.f78798c;
            binderC14297r.m75027M6(list);
            this.f78796a.mo54720l3(list);
            if (!binderC14297r.m75032d6() && !this.f78797b) {
                return;
            }
            for (Uri uri : list) {
                if (binderC14297r.m75017C6(uri)) {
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
