package p781zd;

import ae.C0192l;
import ae.C0195o;
import android.content.Context;
import com.google.android.gms.internal.ads.C9083ik;
import com.google.android.gms.internal.ads.C9195ll;
import com.google.android.gms.internal.ads.C9230mj;
import com.google.android.gms.internal.ads.b40;
import com.google.android.gms.internal.ads.qq0;
import java.util.Map;
import p518og.InterfaceFutureC16850n;
import p680vd.C19327a0;
import se.C18465d;

/* JADX INFO: renamed from: zd.m0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C21182m0 {

    /* JADX INFO: renamed from: a */
    public static C9083ik f102848a;

    /* JADX INFO: renamed from: b */
    public static final Object f102849b = new Object();

    /* JADX WARN: Code duplicated, block: B:16:0x0036 A[Catch: all -> 0x0034, TryCatch #0 {all -> 0x0034, blocks: (B:7:0x0010, B:9:0x0014, B:11:0x001d, B:13:0x002f, B:17:0x003b, B:16:0x0036, B:18:0x003d), top: B:22:0x0010 }] */
    public C21182m0(Context context) {
        C9083ik c9083ikM52345a;
        context = context.getApplicationContext() != null ? context.getApplicationContext() : context;
        synchronized (f102849b) {
            try {
                if (f102848a == null) {
                    b40.m46816a(context);
                    if (C18465d.m89626a()) {
                        c9083ikM52345a = C9195ll.m52345a(context, null);
                    } else {
                        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43441F5)).booleanValue()) {
                            c9083ikM52345a = C21221z.m99030b(context);
                        } else {
                            c9083ikM52345a = C9195ll.m52345a(context, null);
                        }
                    }
                    f102848a = c9083ikM52345a;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceFutureC16850n m98900a(String str) {
        qq0 qq0Var = new qq0();
        f102848a.m50746b(new C21178l0(str, null, qq0Var));
        return qq0Var;
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceFutureC16850n m98901b(int i10, String str, Map map, byte[] bArr) {
        C21170j0 c21170j0 = new C21170j0(null);
        C21162h0 c21162h0 = new C21162h0(this, str, c21170j0);
        C0192l c0192l = new C0192l(null);
        C21166i0 c21166i0 = new C21166i0(this, i10, str, c21170j0, c21162h0, bArr, map, c0192l);
        if (C0192l.m880j()) {
            try {
                c0192l.m886b(str, "GET", c21166i0.mo49314o(), c21166i0.mo49315q());
            } catch (C9230mj e10) {
                String message = e10.getMessage();
                int i11 = C21183m1.f102850b;
                C0195o.m907f(message);
            }
        }
        f102848a.m50746b(c21166i0);
        return c21170j0;
    }
}
