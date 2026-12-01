package p490n6;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import kotlin.jvm.internal.C15512k0;
import kotlin.jvm.internal.C15526s;
import p029b7.C1525f;
import p029b7.C1535p;
import p029b7.C1544y;
import p029b7.InterfaceC1523d;
import p029b7.InterfaceC1531l;
import p277d7.InterfaceC13023d;
import p378hp.C14415l;
import p378hp.InterfaceC14411h;
import p508o6.C16656c;
import p508o6.C16663f0;
import p508o6.InterfaceC16682p;
import p571q6.C17599a;
import p571q6.C17600b;
import p571q6.C17606h;
import p571q6.C17608j;
import p571q6.C17614p;
import p651u6.C18965a;
import p675v6.C19210a;
import p675v6.C19214e;
import p766yo.InterfaceC20905u0;

/* JADX INFO: renamed from: n6.z */
/* JADX INFO: loaded from: classes.dex */
public final class C16432z {
    /* JADX INFO: renamed from: a */
    public static final C16411h.a m82677a(C16411h.a aVar, C16428v.a aVar2) {
        aVar.m82594i(new C19210a(), C15512k0.m79893b(Uri.class));
        aVar.m82594i(new C19214e(), C15512k0.m79893b(Integer.class));
        aVar.m82593h(new C18965a(), C15512k0.m79893b(C16410g0.class));
        aVar.m82591f(new C17599a.a(), C15512k0.m79893b(C16410g0.class));
        aVar.m82591f(new C17606h.a(), C15512k0.m79893b(C16410g0.class));
        aVar.m82591f(new C17614p.a(), C15512k0.m79893b(C16410g0.class));
        aVar.m82591f(new C17608j.a(), C15512k0.m79893b(Drawable.class));
        aVar.m82591f(new C17600b.a(), C15512k0.m79893b(Bitmap.class));
        InterfaceC14411h interfaceC14411hM75314b = C14415l.m75314b(C16426t.m82652b(aVar2), 0, 2, null);
        if (m82678b(aVar2)) {
            aVar.m82590e(new C16663f0.a(interfaceC14411hM75314b));
        }
        aVar.m82590e(new C16656c.c(interfaceC14411hM75314b, C16426t.m82651a(aVar2)));
        return aVar;
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m82678b(C16428v.a aVar) {
        return Build.VERSION.SDK_INT >= 29 && C16426t.m82653c(aVar) && C15526s.m79938b(C16426t.m82651a(aVar), InterfaceC16682p.f86617c);
    }

    /* JADX INFO: renamed from: c */
    public static final InterfaceC1523d m82679c(C1525f c1525f, InterfaceC20905u0<? extends InterfaceC1531l> interfaceC20905u0) {
        return c1525f.m8037y() instanceof InterfaceC13023d ? C1544y.m8141a(((InterfaceC13023d) c1525f.m8037y()).getView()).m8139b(interfaceC20905u0) : new C1535p(interfaceC20905u0);
    }
}
