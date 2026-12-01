package p031b9;

import android.util.Log;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;
import p302e9.InterfaceC13314e;
import p365h9.C14197l;

/* JADX INFO: renamed from: b9.q */
/* JADX INFO: loaded from: classes3.dex */
public class C1567q {

    /* JADX INFO: renamed from: a */
    public final Set<InterfaceC13314e> f7185a = Collections.newSetFromMap(new WeakHashMap());

    /* JADX INFO: renamed from: b */
    public final Set<InterfaceC13314e> f7186b = new HashSet();

    /* JADX INFO: renamed from: c */
    public boolean f7187c;

    /* JADX INFO: renamed from: a */
    public boolean m8190a(InterfaceC13314e interfaceC13314e) {
        boolean z10 = true;
        if (interfaceC13314e == null) {
            return true;
        }
        boolean zRemove = this.f7185a.remove(interfaceC13314e);
        if (!this.f7186b.remove(interfaceC13314e) && !zRemove) {
            z10 = false;
        }
        if (z10) {
            interfaceC13314e.clear();
        }
        return z10;
    }

    /* JADX INFO: renamed from: b */
    public void m8191b() {
        Iterator it = C14197l.m74668k(this.f7185a).iterator();
        while (it.hasNext()) {
            m8190a((InterfaceC13314e) it.next());
        }
        this.f7186b.clear();
    }

    /* JADX INFO: renamed from: c */
    public void m8192c() {
        this.f7187c = true;
        for (InterfaceC13314e interfaceC13314e : C14197l.m74668k(this.f7185a)) {
            if (interfaceC13314e.isRunning() || interfaceC13314e.mo71651h()) {
                interfaceC13314e.clear();
                this.f7186b.add(interfaceC13314e);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public void m8193d() {
        this.f7187c = true;
        for (InterfaceC13314e interfaceC13314e : C14197l.m74668k(this.f7185a)) {
            if (interfaceC13314e.isRunning()) {
                interfaceC13314e.pause();
                this.f7186b.add(interfaceC13314e);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public void m8194e() {
        for (InterfaceC13314e interfaceC13314e : C14197l.m74668k(this.f7185a)) {
            if (!interfaceC13314e.mo71651h() && !interfaceC13314e.mo71650g()) {
                interfaceC13314e.clear();
                if (this.f7187c) {
                    this.f7186b.add(interfaceC13314e);
                } else {
                    interfaceC13314e.begin();
                }
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public void m8195f() {
        this.f7187c = false;
        for (InterfaceC13314e interfaceC13314e : C14197l.m74668k(this.f7185a)) {
            if (!interfaceC13314e.mo71651h() && !interfaceC13314e.isRunning()) {
                interfaceC13314e.begin();
            }
        }
        this.f7186b.clear();
    }

    /* JADX INFO: renamed from: g */
    public void m8196g(InterfaceC13314e interfaceC13314e) {
        this.f7185a.add(interfaceC13314e);
        if (!this.f7187c) {
            interfaceC13314e.begin();
            return;
        }
        interfaceC13314e.clear();
        if (Log.isLoggable("RequestTracker", 2)) {
            Log.v("RequestTracker", "Paused, delaying request");
        }
        this.f7186b.add(interfaceC13314e);
    }

    public String toString() {
        return super.toString() + "{numRequests=" + this.f7185a.size() + ", isPaused=" + this.f7187c + "}";
    }
}
