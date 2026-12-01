package p781zd;

import ae.C0186f;
import android.content.Context;
import com.google.android.gms.internal.ads.AbstractC8971fk;
import com.google.android.gms.internal.ads.AbstractC9493tk;
import com.google.android.gms.internal.ads.C8785ak;
import com.google.android.gms.internal.ads.C8824bl;
import com.google.android.gms.internal.ads.C9047hl;
import com.google.android.gms.internal.ads.C9083ik;
import com.google.android.gms.internal.ads.C9306ok;
import com.google.android.gms.internal.ads.C9530uk;
import com.google.android.gms.internal.ads.b40;
import com.google.android.gms.internal.ads.wc0;
import com.google.android.gms.internal.ads.xl3;
import java.io.File;
import java.util.regex.Pattern;
import p680vd.C19327a0;
import p680vd.C19466x;

/* JADX INFO: renamed from: zd.z */
/* JADX INFO: loaded from: classes3.dex */
public final class C21221z extends C9530uk {

    /* JADX INFO: renamed from: c */
    public final Context f102952c;

    public C21221z(Context context, AbstractC9493tk abstractC9493tk) {
        super(abstractC9493tk);
        this.f102952c = context;
    }

    /* JADX INFO: renamed from: b */
    public static C9083ik m99030b(Context context) {
        C9083ik c9083ik = new C9083ik(new C8824bl(new File(xl3.m57895a().m58281b(context.getCacheDir(), "admob_volley")), 20971520), new C21221z(context, new C9047hl(null, null)), 4);
        c9083ik.m50745a();
        return c9083ik;
    }

    @Override // com.google.android.gms.internal.ads.C9530uk, com.google.android.gms.internal.ads.InterfaceC9641xj
    /* JADX INFO: renamed from: a */
    public final C8785ak mo56613a(AbstractC8971fk abstractC8971fk) throws C9306ok {
        if (abstractC8971fk.m49310k() == 0) {
            if (Pattern.matches((String) C19327a0.m93451c().m58502d(b40.f43458G5), abstractC8971fk.m49308g())) {
                Context context = this.f102952c;
                C19466x.m93622a();
                if (C0186f.m849D(context, 13400000)) {
                    C8785ak c8785akMo56613a = new wc0(context).mo56613a(abstractC8971fk);
                    if (c8785akMo56613a != null) {
                        C21183m1.m98902k("Got gmscore asset response: ".concat(String.valueOf(abstractC8971fk.m49308g())));
                        return c8785akMo56613a;
                    }
                    C21183m1.m98902k("Failed to get gmscore asset response: ".concat(String.valueOf(abstractC8971fk.m49308g())));
                }
            }
        }
        return super.mo56613a(abstractC8971fk);
    }
}
