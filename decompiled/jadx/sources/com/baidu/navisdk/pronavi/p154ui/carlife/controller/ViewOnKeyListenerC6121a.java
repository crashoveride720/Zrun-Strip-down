package com.baidu.navisdk.pronavi.p154ui.carlife.controller;

import android.view.KeyEvent;
import android.view.View;
import com.baidu.navisdk.module.cloudconfig.C5032a;
import com.baidu.navisdk.pronavi.util.C6378a;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.carlife.controller.a */
/* JADX INFO: loaded from: classes2.dex */
public class ViewOnKeyListenerC6121a implements View.OnKeyListener {

    /* JADX INFO: renamed from: a */
    private final ArrayList<C6122b> f28606a = new ArrayList<>();

    /* JADX INFO: renamed from: b */
    private boolean f28607b = false;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.carlife.controller.a$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        static final ViewOnKeyListenerC6121a f28608a = new ViewOnKeyListenerC6121a();
    }

    /* JADX INFO: renamed from: e */
    private C6122b m29846e() {
        if (this.f28606a.size() == 0) {
            this.f28606a.add(new C6122b());
        }
        ArrayList<C6122b> arrayList = this.f28606a;
        return arrayList.get(arrayList.size() - 1);
    }

    /* JADX INFO: renamed from: f */
    public static ViewOnKeyListenerC6121a m29847f() {
        return a.f28608a;
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m29850a(C6122b c6122b, InterfaceC6123c interfaceC6123c) {
        try {
            this.f28606a.add(c6122b);
            List<View> listMo29869b = interfaceC6123c.mo29869b();
            if (listMo29869b != null && listMo29869b.size() != 0) {
                int iMo29868a = interfaceC6123c.mo29868a();
                int size = listMo29869b.size();
                for (int i10 = 0; i10 < size; i10++) {
                    if (i10 == iMo29868a) {
                        m29849a(listMo29869b.get(i10));
                    } else {
                        m29851b(listMo29869b.get(i10));
                    }
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m29852b() {
        return C6378a.f29433a.m31107h() && C5032a.m23099b().m23105a("carlife_focus", true);
    }

    /* JADX INFO: renamed from: c */
    public void m29853c() {
        for (C6122b c6122b : this.f28606a) {
            c6122b.m29857a();
            c6122b.m29863d().clear();
        }
        this.f28606a.clear();
    }

    /* JADX INFO: renamed from: d */
    public void m29854d() {
        if (this.f28607b) {
            m29846e().m29865f();
        }
    }

    @Override // android.view.View.OnKeyListener
    public synchronized boolean onKey(View view, int i10, KeyEvent keyEvent) {
        try {
            if (i10 == 19) {
                return m29846e().m29867h();
            }
            if (i10 == 20) {
                return m29846e().m29862c();
            }
            if (i10 != 23) {
                return false;
            }
            return m29846e().m29861b();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m29851b(View view) {
        if (m29852b()) {
            m29846e().m29860b(new WeakReference<>(view));
        }
    }

    /* JADX INFO: renamed from: a */
    public void m29849a(View view) {
        if (m29852b()) {
            m29846e().m29858a(new WeakReference<>(view));
            if (m29846e().m29864e()) {
                m29846e().m29866g();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m29848a() {
        C6122b c6122bM29846e = m29846e();
        if (c6122bM29846e != null) {
            c6122bM29846e.m29857a();
            c6122bM29846e.m29863d().clear();
            this.f28606a.remove(c6122bM29846e);
        }
        if (m29846e() != null) {
            m29854d();
        }
    }
}
