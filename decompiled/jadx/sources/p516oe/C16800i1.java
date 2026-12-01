package p516oe;

import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import p743y0.C20363a;
import p782ze.HandlerC21239p;

/* JADX INFO: renamed from: oe.i1 */
/* JADX INFO: loaded from: classes3.dex */
public final class C16800i1 {

    /* JADX INFO: renamed from: a */
    public final Map f87145a = Collections.synchronizedMap(new C20363a());

    /* JADX INFO: renamed from: b */
    public int f87146b = 0;

    /* JADX INFO: renamed from: c */
    public Bundle f87147c;

    /* JADX INFO: renamed from: a */
    public final C16792g m84085a(String str, Class cls) {
        return (C16792g) cls.cast(this.f87145a.get(str));
    }

    /* JADX INFO: renamed from: b */
    public final void m84086b(String str, C16792g c16792g) {
        Map map = this.f87145a;
        if (map.containsKey(str)) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 59);
            sb2.append("LifecycleCallback with tag ");
            sb2.append(str);
            sb2.append(" already added to this fragment.");
            throw new IllegalArgumentException(sb2.toString());
        }
        map.put(str, c16792g);
        if (this.f87146b > 0) {
            new HandlerC21239p(Looper.getMainLooper()).post(new RunnableC16797h1(this, c16792g, str));
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m84087c(Bundle bundle) {
        this.f87146b = 1;
        this.f87147c = bundle;
        for (Map.Entry entry : this.f87145a.entrySet()) {
            ((C16792g) entry.getValue()).mo84019f(bundle != null ? bundle.getBundle((String) entry.getKey()) : null);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m84088d() {
        this.f87146b = 2;
        Iterator it = this.f87145a.values().iterator();
        while (it.hasNext()) {
            ((C16792g) it.next()).mo84021j();
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m84089e() {
        this.f87146b = 3;
        Iterator it = this.f87145a.values().iterator();
        while (it.hasNext()) {
            ((C16792g) it.next()).mo84076h();
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m84090f(int i10, int i11, Intent intent) {
        Iterator it = this.f87145a.values().iterator();
        while (it.hasNext()) {
            ((C16792g) it.next()).mo84018e(i10, i11, intent);
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m84091g(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        for (Map.Entry entry : this.f87145a.entrySet()) {
            Bundle bundle2 = new Bundle();
            ((C16792g) entry.getValue()).mo84020i(bundle2);
            bundle.putBundle((String) entry.getKey(), bundle2);
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m84092h() {
        this.f87146b = 4;
        Iterator it = this.f87145a.values().iterator();
        while (it.hasNext()) {
            ((C16792g) it.next()).mo84022k();
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m84093i() {
        this.f87146b = 5;
        Iterator it = this.f87145a.values().iterator();
        while (it.hasNext()) {
            ((C16792g) it.next()).m84075g();
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m84094j(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        Iterator it = this.f87145a.values().iterator();
        while (it.hasNext()) {
            ((C16792g) it.next()).m84073a(str, fileDescriptor, printWriter, strArr);
        }
    }

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ int m84095k() {
        return this.f87146b;
    }

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Bundle m84096l() {
        return this.f87147c;
    }
}
