package p635t6;

import android.graphics.Bitmap;
import java.util.List;
import kotlin.jvm.internal.C15512k0;
import p029b7.C1530k;
import p029b7.C1536q;
import p045c7.EnumC2138c;
import p300e7.AbstractC13292c;
import p348g7.C13873b;
import p348g7.C13884g0;
import p348g7.C13885h;
import p348g7.InterfaceC13897t;
import p490n6.C16397a;
import p490n6.C16427u;
import p490n6.InterfaceC16420n;
import p765yn.C20796n;

/* JADX INFO: renamed from: t6.c */
/* JADX INFO: loaded from: classes.dex */
public final class C18696c {
    /* JADX INFO: renamed from: a */
    public static final Bitmap m90775a(InterfaceC16420n interfaceC16420n, C1536q c1536q, List<? extends AbstractC13292c> list, InterfaceC13897t interfaceC13897t) {
        if (interfaceC16420n instanceof C16397a) {
            Bitmap bitmapM82559c = ((C16397a) interfaceC16420n).m82559c();
            Bitmap.Config configM73615c = C13873b.m73615c(bitmapM82559c);
            if (C20796n.m97661C(C13884g0.m73654f(), configM73615c)) {
                return bitmapM82559c;
            }
            if (interfaceC13897t != null) {
                InterfaceC13897t.a aVar = InterfaceC13897t.a.Info;
                if (interfaceC13897t.m73681a().compareTo(aVar) <= 0) {
                    interfaceC13897t.m73682b("EngineInterceptor", aVar, "Converting bitmap with config " + configM73615c + " to apply transformations: " + list + '.', null);
                }
            }
        } else if (interfaceC13897t != null) {
            InterfaceC13897t.a aVar2 = InterfaceC13897t.a.Info;
            if (interfaceC13897t.m73681a().compareTo(aVar2) <= 0) {
                interfaceC13897t.m73682b("EngineInterceptor", aVar2, "Converting image of type " + C15512k0.m79893b(interfaceC16420n.getClass()).mo79883g() + " to apply transformations: " + list + '.', null);
            }
        }
        return C13885h.f77197a.m73660a(C16427u.m82654a(interfaceC16420n, c1536q.m8121c().getResources()), C1530k.m8106j(c1536q), c1536q.m8129k(), c1536q.m8128j(), c1536q.m8127i() == EnumC2138c.INEXACT);
    }
}
