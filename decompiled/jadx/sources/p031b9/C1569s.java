package p031b9;

import com.bumptech.glide.request.target.Target;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import p365h9.C14197l;

/* JADX INFO: renamed from: b9.s */
/* JADX INFO: loaded from: classes3.dex */
public final class C1569s implements InterfaceC1562l {

    /* JADX INFO: renamed from: a */
    public final Set<Target<?>> f7202a = Collections.newSetFromMap(new WeakHashMap());

    /* JADX INFO: renamed from: a */
    public void m8207a() {
        this.f7202a.clear();
    }

    /* JADX INFO: renamed from: b */
    public List<Target<?>> m8208b() {
        return C14197l.m74668k(this.f7202a);
    }

    /* JADX INFO: renamed from: c */
    public void m8209c(Target<?> target) {
        this.f7202a.add(target);
    }

    /* JADX INFO: renamed from: d */
    public void m8210d(Target<?> target) {
        this.f7202a.remove(target);
    }

    @Override // p031b9.InterfaceC1562l
    public void onDestroy() {
        Iterator it = C14197l.m74668k(this.f7202a).iterator();
        while (it.hasNext()) {
            ((Target) it.next()).onDestroy();
        }
    }

    @Override // p031b9.InterfaceC1562l
    public void onStart() {
        Iterator it = C14197l.m74668k(this.f7202a).iterator();
        while (it.hasNext()) {
            ((Target) it.next()).onStart();
        }
    }

    @Override // p031b9.InterfaceC1562l
    public void onStop() {
        Iterator it = C14197l.m74668k(this.f7202a).iterator();
        while (it.hasNext()) {
            ((Target) it.next()).onStop();
        }
    }
}
