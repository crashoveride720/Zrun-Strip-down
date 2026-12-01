package p657ud;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.gms.internal.ads.ho0;
import com.google.android.gms.internal.ads.zzcbo;
import java.util.Collections;
import java.util.List;
import p781zd.C21148d2;

/* JADX INFO: renamed from: ud.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C19053b {

    /* JADX INFO: renamed from: a */
    public final Context f96651a;

    /* JADX INFO: renamed from: b */
    public boolean f96652b;

    /* JADX INFO: renamed from: c */
    public final ho0 f96653c;

    /* JADX INFO: renamed from: d */
    public final zzcbo f96654d = new zzcbo(false, Collections.EMPTY_LIST);

    public C19053b(Context context, ho0 ho0Var, zzcbo zzcboVar) {
        this.f96651a = context;
        this.f96653c = ho0Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m92396a() {
        this.f96652b = true;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m92397b() {
        return !m92399d() || this.f96652b;
    }

    /* JADX INFO: renamed from: c */
    public final void m92398c(String str) {
        List<String> list;
        if (m92399d()) {
            if (str == null) {
                str = "";
            }
            ho0 ho0Var = this.f96653c;
            if (ho0Var != null) {
                ho0Var.mo48293a(str, null, 3);
                return;
            }
            zzcbo zzcboVar = this.f96654d;
            if (!zzcboVar.zza || (list = zzcboVar.zzb) == null) {
                return;
            }
            for (String str2 : list) {
                if (!TextUtils.isEmpty(str2)) {
                    String strReplace = str2.replace("{NAVIGATION_URL}", Uri.encode(str));
                    Context context = this.f96651a;
                    C19070s.m92441g();
                    C21148d2.m98837o(context, "", strReplace);
                }
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final boolean m92399d() {
        ho0 ho0Var = this.f96653c;
        return (ho0Var != null && ho0Var.mo48297k().zzf) || this.f96654d.zza;
    }
}
