package com.baidu.navisdk.p159ui.baseview.p161ui;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.baidu.navisdk.p159ui.baseview.interfaces.InterfaceC6646a;
import com.baidu.navisdk.p159ui.baseview.model.C6647a;
import com.baidu.navisdk.p159ui.widget.IVisibility;
import com.baidu.navisdk.util.common.C7298x;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.worker.loop.HandlerC7426a;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.baseview.ui.a */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6648a<T extends C6647a> implements InterfaceC6646a<T> {

    /* JADX INFO: renamed from: a */
    protected Context f31408a;

    /* JADX INFO: renamed from: b */
    protected T f31409b;

    /* JADX INFO: renamed from: c */
    protected ViewGroup f31410c;

    /* JADX INFO: renamed from: d */
    protected ViewGroup f31411d;

    /* JADX INFO: renamed from: e */
    private boolean f31412e;

    /* JADX INFO: renamed from: f */
    protected View f31413f;

    /* JADX INFO: renamed from: j */
    private int f31417j;

    /* JADX INFO: renamed from: k */
    private Message f31418k;

    /* JADX INFO: renamed from: l */
    private Message f31419l;

    /* JADX INFO: renamed from: m */
    private Message f31420m;

    /* JADX INFO: renamed from: n */
    protected InterfaceC6646a.b f31421n;

    /* JADX INFO: renamed from: g */
    private volatile boolean f31414g = false;

    /* JADX INFO: renamed from: h */
    private volatile boolean f31415h = false;

    /* JADX INFO: renamed from: i */
    private volatile boolean f31416i = false;

    /* JADX INFO: renamed from: o */
    private final Handler f31422o = new a("BaseView", this);

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.baseview.ui.a$a */
    public static final class a extends HandlerC7426a {

        /* JADX INFO: renamed from: a */
        private final WeakReference<InterfaceC6646a> f31423a;

        public a(String str, InterfaceC6646a interfaceC6646a) {
            super(str);
            this.f31423a = new WeakReference<>(interfaceC6646a);
        }

        @Override // com.baidu.navisdk.util.worker.loop.HandlerC7426a
        public void onMessage(Message message) {
            int i10 = message.what;
            if (i10 == 1) {
                ((InterfaceC6646a.e) message.obj).m33397a(this.f31423a.get());
                return;
            }
            if (i10 == 2) {
                ((InterfaceC6646a.d) message.obj).m33396a(this.f31423a.get());
            } else if (i10 == 3) {
                ((InterfaceC6646a.c) message.obj).m33395a(this.f31423a.get());
            } else {
                if (i10 != 4) {
                    return;
                }
                ((InterfaceC6646a.a) message.obj).m33393a(this.f31423a.get());
            }
        }
    }

    public AbstractC6648a(Context context, T t10) {
        this.f31408a = context;
        this.f31409b = t10;
        m33415a(t10);
        C7298x.m38321a(this);
    }

    /* JADX INFO: renamed from: d */
    private void m33417d(int i10) {
    }

    /* JADX INFO: renamed from: l */
    private int m33418l() {
        Context context = this.f31408a;
        int i10 = context != null ? context.getResources().getConfiguration().orientation : 0;
        LogUtil.m37974e("BaseView", "getPreloadOrientation = " + i10);
        return i10;
    }

    /* JADX INFO: renamed from: m */
    private void m33419m() {
        Message message = this.f31420m;
        if (message != null) {
            Message.obtain(message).sendToTarget();
        }
    }

    /* JADX INFO: renamed from: n */
    private void m33420n() {
        Message message = this.f31419l;
        if (message != null) {
            Message.obtain(message).sendToTarget();
        }
    }

    /* JADX INFO: renamed from: o */
    private void m33421o() {
        Message message = this.f31418k;
        if (message != null) {
            Message.obtain(message).sendToTarget();
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m33425a(boolean z10, Bundle bundle) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BaseView", "show --> isHasAnimation = " + z10);
            LogUtil.m37974e("BaseView", "show --> mShowing = " + this.f31415h + ", mCreated = " + this.f31414g + ", mCanceled = " + this.f31416i);
        }
        if (this.f31415h) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BaseView", "show --> mContainerView = " + this.f31411d + ", mMainView = " + this.f31413f);
            }
            if (this.f31411d != null && this.f31413f != null) {
                boolean zM33433f = m33433f();
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("BaseView", "show --> isOnResumeSuccess = " + zM33433f);
                }
                ViewGroup viewGroup = this.f31411d;
                if (!zM33433f) {
                    m33409a(viewGroup, 8);
                    return false;
                }
                m33409a(viewGroup, 0);
                m33421o();
                return true;
            }
        }
        this.f31416i = false;
        if (!this.f31414g) {
            m33416b(bundle);
        }
        boolean zM33434h = m33434h();
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BaseView", "show --> isStartSuccess = " + zM33434h);
        }
        if (!zM33434h) {
            return false;
        }
        if (!this.f31416i) {
            boolean zM33423a = m33423a();
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BaseView", "show --> isAddViewSuccess = " + zM33423a);
            }
            if (!zM33423a) {
                return false;
            }
            boolean zM33433f2 = m33433f();
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BaseView", "show --> isOnResumeSuccess = " + zM33433f2);
            }
            if (!zM33433f2) {
                return false;
            }
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BaseView", "show --> mContainerView = " + this.f31411d + ", mMainView = " + this.f31413f + ", mCanceled = " + this.f31416i);
        }
        if (this.f31411d == null || this.f31413f == null || this.f31416i) {
            return false;
        }
        if (z10 && this.f31412e) {
            mo24762k();
        } else {
            m33409a(this.f31411d, 0);
        }
        this.f31415h = true;
        mo24724g();
        m33421o();
        return true;
    }

    /* JADX INFO: renamed from: b */
    public final void m33428b(boolean z10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BaseView", "hide --> isHasAnimation = " + z10 + ", mShowing = " + this.f31415h);
        }
        if (this.f31411d == null || this.f31413f == null) {
            return;
        }
        if (!this.f31415h) {
            m33409a(this.f31411d, 8);
            return;
        }
        if (z10 && this.f31412e) {
            mo24761j();
        } else {
            m33409a(this.f31411d, 8);
        }
        this.f31415h = false;
        mo24723e();
        m33420n();
    }

    /* JADX INFO: renamed from: c */
    public void m33429c(int i10) {
        this.f31413f = JarUtils.inflate(this.f31408a, i10, null);
    }

    /* JADX INFO: renamed from: d */
    public void mo33432d() {
    }

    /* JADX INFO: renamed from: e */
    public void mo24723e() {
    }

    /* JADX INFO: renamed from: f */
    public boolean m33433f() {
        return true;
    }

    /* JADX INFO: renamed from: g */
    public void mo24724g() {
    }

    /* JADX INFO: renamed from: h */
    public boolean m33434h() {
        return true;
    }

    /* JADX INFO: renamed from: i */
    public void mo33435i() {
    }

    /* JADX INFO: renamed from: j */
    public void mo24761j() {
    }

    /* JADX INFO: renamed from: k */
    public void mo24762k() {
    }

    /* JADX INFO: renamed from: c */
    public boolean m33430c() {
        return this.f31415h;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m33431c(boolean z10) {
        return m33425a(z10, (Bundle) null);
    }

    /* JADX INFO: renamed from: b */
    private void m33416b(Bundle bundle) {
        if (this.f31414g) {
            return;
        }
        int iM33418l = m33418l();
        this.f31417j = iM33418l;
        m33417d(iM33418l);
        mo24721a(bundle);
        this.f31414g = true;
        mo33432d();
    }

    /* JADX INFO: renamed from: b */
    public final void m33427b() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BaseView", "create --> mCreated = " + this.f31414g);
        }
        if (this.f31414g) {
            return;
        }
        m33416b((Bundle) null);
    }

    /* JADX INFO: renamed from: b */
    public <K extends View> K m33426b(int i10) {
        View view = this.f31413f;
        if (view == null) {
            if (!LogUtil.LOGGABLE) {
                return null;
            }
            LogUtil.m37974e("BaseView", "findViewById --> mMainView is null!!!");
            return null;
        }
        return (K) view.findViewById(i10);
    }

    /* JADX INFO: renamed from: a */
    private void m33415a(T t10) {
        if (t10 != null) {
            this.f31410c = t10.m33407g();
            this.f31411d = t10.m33398a();
            this.f31412e = t10.m33408h();
            m33414a(t10.m33406f());
            m33413a(t10.m33404d());
            m33412a(t10.m33403c());
            m33410a(t10.m33401b());
            m33411a(t10.m33405e());
        }
    }

    /* JADX INFO: renamed from: a */
    public void mo24721a(Bundle bundle) {
    }

    /* JADX INFO: renamed from: a */
    public final void m33422a(boolean z10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BaseView", "dismiss --> isHasAnimation = " + z10 + " mShowing = " + this.f31415h);
        }
        if (this.f31413f == null || this.f31411d == null) {
            return;
        }
        mo33435i();
        if (!this.f31415h) {
            if (this.f31413f.getParent() != null) {
                ((ViewGroup) this.f31413f.getParent()).removeAllViews();
            }
            this.f31411d.removeAllViews();
            this.f31413f = null;
            this.f31414g = false;
            return;
        }
        if (z10 && this.f31412e) {
            mo24761j();
        } else {
            if (this.f31413f.getParent() != null) {
                ((ViewGroup) this.f31413f.getParent()).removeAllViews();
            }
            m33409a(this.f31411d, 8);
            this.f31411d.removeAllViews();
            this.f31413f = null;
        }
        this.f31414g = false;
        this.f31415h = false;
        m33419m();
    }

    /* JADX INFO: renamed from: a */
    public boolean m33423a() {
        return m33424a(this.f31411d);
    }

    /* JADX INFO: renamed from: a */
    public boolean m33424a(ViewGroup viewGroup) {
        View view;
        this.f31411d = viewGroup;
        View view2 = this.f31413f;
        if (view2 != null && viewGroup != null) {
            ViewParent parent = view2.getParent();
            ViewGroup viewGroup2 = this.f31411d;
            if (parent == viewGroup2 || this.f31413f == viewGroup2) {
                return true;
            }
        }
        if (this.f31411d == null || (view = this.f31413f) == null) {
            return false;
        }
        if (view.getParent() != null) {
            ((ViewGroup) this.f31413f.getParent()).removeAllViews();
        }
        m33409a(this.f31411d, 8);
        this.f31411d.removeAllViews();
        this.f31411d.addView(this.f31413f, new ViewGroup.LayoutParams(-1, -2));
        return true;
    }

    /* JADX INFO: renamed from: a */
    private void m33414a(InterfaceC6646a.e eVar) {
        if (eVar != null) {
            this.f31418k = this.f31422o.obtainMessage(1, eVar);
        } else {
            this.f31418k = null;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m33413a(InterfaceC6646a.d dVar) {
        if (dVar != null) {
            this.f31419l = this.f31422o.obtainMessage(2, dVar);
        } else {
            this.f31419l = null;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m33410a(InterfaceC6646a.a aVar) {
        if (aVar != null) {
            this.f31422o.obtainMessage(4, aVar);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m33412a(InterfaceC6646a.c cVar) {
        if (cVar != null) {
            this.f31420m = this.f31422o.obtainMessage(3, cVar);
        } else {
            this.f31420m = null;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m33411a(InterfaceC6646a.b bVar) {
        if (bVar != null) {
            this.f31421n = bVar;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    private void m33409a(View view, int i10) {
        EnumC7268i enumC7268i = EnumC7268i.COMMON_UI;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BaseView", "setVisibility --> view = " + view + " visibility = " + i10);
        }
        if (view instanceof IVisibility) {
            ((IVisibility) view).setVisible(i10 == 0);
        } else if (view != 0) {
            view.setVisibility(i10);
        }
    }
}
