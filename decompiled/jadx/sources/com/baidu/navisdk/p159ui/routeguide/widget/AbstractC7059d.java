package com.baidu.navisdk.p159ui.routeguide.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import com.baidu.navisdk.framework.interfaces.InterfaceC4673a0;
import com.baidu.navisdk.framework.interfaces.pronavi.p127hd.C4723c;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a;
import com.baidu.navisdk.p159ui.routeguide.utils.C7050b;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.pronavi.util.C6378a;
import com.baidu.navisdk.util.common.C7298x;
import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.AbstractCallableC7422g;
import com.baidu.navisdk.util.worker.C7418c;
import com.baidu.navisdk.util.worker.C7420e;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.widget.d */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7059d implements InterfaceC4673a0 {

    /* JADX INFO: renamed from: a */
    protected Context f34374a;

    /* JADX INFO: renamed from: b */
    protected ViewGroup f34375b;

    /* JADX INFO: renamed from: c */
    protected InterfaceC7030a f34376c;

    /* JADX INFO: renamed from: f */
    protected int f34379f;

    /* JADX INFO: renamed from: d */
    private boolean f34377d = false;

    /* JADX INFO: renamed from: e */
    protected boolean f34378e = true;

    /* JADX INFO: renamed from: g */
    protected boolean f34380g = false;

    /* JADX INFO: renamed from: h */
    private final AbstractC7421f<String, String> f34381h = new a("BNBaseView-autoHideTask", null);

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.widget.d$a */
    public class a extends AbstractC7421f<String, String> {
        public a(String str, String str2) {
            super(str, str2);
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            AbstractC7059d.this.mo23839M();
            return null;
        }
    }

    public AbstractC7059d(Context context, ViewGroup viewGroup) {
        m37698a(context, viewGroup, null);
    }

    /* JADX INFO: renamed from: a */
    private void m37698a(Context context, ViewGroup viewGroup, InterfaceC7030a interfaceC7030a) {
        this.f34374a = context;
        this.f34375b = viewGroup;
        this.f34376c = interfaceC7030a;
        this.f34378e = C7080b.m37800b();
        this.f34379f = C6828x.m34987a().m35147B();
        C7298x.m38321a(this);
    }

    /* JADX INFO: renamed from: G */
    public void mo23837G() {
    }

    /* JADX INFO: renamed from: K */
    public void mo30386K() {
        C7418c.m39119a().mo18733a((AbstractCallableC7422g) this.f34381h, false);
    }

    /* JADX INFO: renamed from: L */
    public C4723c m37699L() {
        return C7050b.m37602j();
    }

    /* JADX INFO: renamed from: M */
    public void mo23839M() {
    }

    /* JADX INFO: renamed from: N */
    public boolean m37700N() {
        return this.f34379f != 2;
    }

    /* JADX INFO: renamed from: O */
    public boolean m37701O() {
        return C6378a.f29433a.m31110k();
    }

    /* JADX INFO: renamed from: P */
    public boolean m37702P() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    /* JADX INFO: renamed from: Q */
    public void mo23840Q() {
    }

    /* JADX INFO: renamed from: b */
    public void mo23860b() {
        this.f34376c = null;
        this.f34374a = null;
    }

    /* JADX INFO: renamed from: c */
    public Drawable m37704c(int i10) {
        return C7080b.m37802c(i10, this.f34378e);
    }

    /* JADX INFO: renamed from: d */
    public void m37705d(int i10) {
        C7418c.m39119a().mo18733a((AbstractCallableC7422g) this.f34381h, false);
        C7418c.m39119a().mo39124a(this.f34381h, new C7420e(2, 0), i10);
    }

    /* JADX INFO: renamed from: e */
    public void mo29970e() {
    }

    /* JADX INFO: renamed from: f */
    public boolean mo23778f() {
        return this.f34377d;
    }

    /* JADX INFO: renamed from: g */
    public boolean mo23955g() {
        return mo23858a((Bundle) null);
    }

    /* JADX INFO: renamed from: h */
    public void mo23869h() {
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4673a0
    /* JADX INFO: renamed from: k */
    public View[] mo21135k() {
        return null;
    }

    public void onPause() {
    }

    public void onResume() {
    }

    /* JADX INFO: renamed from: b */
    public void mo24431b(Bundle bundle) {
    }

    public AbstractC7059d(Context context, ViewGroup viewGroup, InterfaceC7030a interfaceC7030a) {
        m37698a(context, viewGroup, interfaceC7030a);
    }

    /* JADX INFO: renamed from: a */
    public boolean mo23858a(Bundle bundle) {
        this.f34377d = true;
        return true;
    }

    /* JADX INFO: renamed from: a */
    public void mo23851a() {
        mo24555d((Bundle) null);
    }

    /* JADX INFO: renamed from: d */
    public void mo24555d(Bundle bundle) {
        this.f34377d = false;
    }

    /* JADX INFO: renamed from: a */
    public void mo24535a(InterfaceC7030a interfaceC7030a) {
        this.f34376c = interfaceC7030a;
    }

    /* JADX INFO: renamed from: a */
    public void mo23857a(boolean z10) {
        this.f34378e = z10;
    }

    /* JADX INFO: renamed from: a */
    public void mo23854a(ViewGroup viewGroup, int i10) {
        this.f34375b = viewGroup;
        this.f34379f = i10;
    }

    public AbstractC7059d(Context context, ViewGroup viewGroup, InterfaceC7030a interfaceC7030a, int i10) {
        m37698a(context, viewGroup, interfaceC7030a);
    }

    /* JADX INFO: renamed from: a */
    public void m37703a(boolean z10, View view) {
        C6828x.m34987a().m35258b(true, !z10, view);
    }
}
