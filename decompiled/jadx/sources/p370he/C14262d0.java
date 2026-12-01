package p370he;

import android.util.JsonReader;
import com.google.android.gms.internal.ads.j82;
import com.google.android.gms.internal.ads.jf4;
import com.google.android.gms.internal.ads.pe4;
import com.google.android.gms.internal.ads.z92;
import com.google.android.gms.internal.ads.zzcch;
import java.io.InputStreamReader;
import java.util.concurrent.Executor;
import org.json.JSONException;
import p518og.InterfaceFutureC16850n;
import p680vd.C19466x;

/* JADX INFO: renamed from: he.d0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C14262d0 implements pe4 {

    /* JADX INFO: renamed from: a */
    public final Executor f78805a;

    /* JADX INFO: renamed from: b */
    public final j82 f78806b;

    public C14262d0(Executor executor, j82 j82Var) {
        this.f78805a = executor;
        this.f78806b = j82Var;
    }

    @Override // com.google.android.gms.internal.ads.pe4
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ InterfaceFutureC16850n mo46697a(Object obj) throws Exception {
        final zzcch zzcchVar = (zzcch) obj;
        return jf4.m51327j(this.f78806b.m51132a(zzcchVar), new pe4() { // from class: he.b0
            @Override // com.google.android.gms.internal.ads.pe4
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceFutureC16850n mo46697a(Object obj2) {
                z92 z92Var = (z92) obj2;
                C14268f0 c14268f0 = new C14268f0(new JsonReader(new InputStreamReader(z92Var.m58563a())), z92Var.m58564b());
                try {
                    c14268f0.f78817b = C19466x.m93622a().m874x(zzcchVar.zza).toString();
                } catch (JSONException unused) {
                    c14268f0.f78817b = "{}";
                }
                return jf4.m51318a(c14268f0);
            }
        }, this.f78805a);
    }
}
