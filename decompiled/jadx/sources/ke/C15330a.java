package ke;

import ae.C0182b;
import android.content.Context;
import com.google.android.gms.internal.ads.b40;
import com.google.android.gms.internal.ads.c60;
import com.google.android.gms.internal.ads.uk0;
import p515od.C16754g;
import p515od.EnumC16748c;
import p680vd.C19327a0;
import p680vd.C19356e3;
import p680vd.C19434r3;

/* JADX INFO: renamed from: ke.a */
/* JADX INFO: loaded from: classes3.dex */
public class C15330a {

    /* JADX INFO: renamed from: a */
    public final C19434r3 f82890a;

    public C15330a(C19434r3 c19434r3) {
        this.f82890a = c19434r3;
    }

    /* JADX INFO: renamed from: a */
    public static void m79277a(Context context, EnumC16748c enumC16748c, C16754g c16754g, AbstractC15331b abstractC15331b) {
        m79278c(context, enumC16748c, c16754g, null, abstractC15331b);
    }

    /* JADX INFO: renamed from: c */
    public static void m79278c(final Context context, final EnumC16748c enumC16748c, final C16754g c16754g, final String str, final AbstractC15331b abstractC15331b) {
        b40.m46816a(context);
        if (((Boolean) c60.f45151j.m53280e()).booleanValue()) {
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43788Zc)).booleanValue()) {
                C0182b.f758b.execute(new Runnable() { // from class: ke.c
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        C16754g c16754g2 = c16754g;
                        C19356e3 c19356e3M83884a = c16754g2 == null ? null : c16754g2.m83884a();
                        new uk0(context, enumC16748c, c19356e3M83884a, str).m56615b(abstractC15331b);
                    }
                });
                return;
            }
        }
        new uk0(context, enumC16748c, c16754g == null ? null : c16754g.m83884a(), str).m56615b(abstractC15331b);
    }

    /* JADX INFO: renamed from: b */
    public String m79279b() {
        return this.f82890a.m93581a();
    }
}
