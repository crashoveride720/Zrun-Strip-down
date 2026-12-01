package p292e;

import android.content.Context;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: renamed from: e.a */
/* JADX INFO: loaded from: classes.dex */
public final class C13223a {

    /* JADX INFO: renamed from: a */
    public final Set<InterfaceC13224b> f74352a = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: b */
    public volatile Context f74353b;

    /* JADX INFO: renamed from: a */
    public final void m70981a(InterfaceC13224b interfaceC13224b) {
        interfaceC13224b.getClass();
        Context context = this.f74353b;
        if (context != null) {
            interfaceC13224b.mo1959a(context);
        }
        this.f74352a.add(interfaceC13224b);
    }

    /* JADX INFO: renamed from: b */
    public final void m70982b() {
        this.f74353b = null;
    }

    /* JADX INFO: renamed from: c */
    public final void m70983c(Context context) {
        context.getClass();
        this.f74353b = context;
        Iterator<InterfaceC13224b> it = this.f74352a.iterator();
        while (it.hasNext()) {
            it.next().mo1959a(context);
        }
    }

    /* JADX INFO: renamed from: d */
    public final Context m70984d() {
        return this.f74353b;
    }

    /* JADX INFO: renamed from: e */
    public final void m70985e(InterfaceC13224b interfaceC13224b) {
        interfaceC13224b.getClass();
        this.f74352a.remove(interfaceC13224b);
    }
}
