package androidx.lifecycle;

import android.content.Context;
import java.util.List;
import p570q5.C17596a;
import p570q5.InterfaceC17597b;
import p614rp.C18248r0;
import p765yn.C20803r;

/* JADX INFO: loaded from: classes.dex */
public final class ProcessLifecycleInitializer implements InterfaceC17597b<LifecycleOwner> {
    @Override // p570q5.InterfaceC17597b
    /* JADX INFO: renamed from: a */
    public List<Class<? extends InterfaceC17597b<?>>> mo4647a() {
        return C20803r.m97725l();
    }

    @Override // p570q5.InterfaceC17597b
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public LifecycleOwner mo4648b(Context context) {
        context.getClass();
        C17596a c17596aM85993e = C17596a.m85993e(context);
        c17596aM85993e.getClass();
        if (!c17596aM85993e.m85999g(ProcessLifecycleInitializer.class)) {
            C18248r0.m88772a("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml");
            return null;
        }
        C1041m.m5315a(context);
        C1026e0.b bVar = C1026e0.f4478i;
        bVar.m5275b(context);
        return bVar.m5274a();
    }
}
