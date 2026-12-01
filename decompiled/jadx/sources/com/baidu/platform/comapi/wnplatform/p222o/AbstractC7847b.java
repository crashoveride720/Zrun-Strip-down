package com.baidu.platform.comapi.wnplatform.p222o;

import android.content.Context;
import android.os.Handler;
import android.view.View;
import com.baidu.mapapi.map.MapView;
import com.baidu.platform.comapi.walknavi.AbstractC7698a;
import com.baidu.platform.comapi.walknavi.p199k.p202f.InterfaceC7765a;
import com.baidu.platform.comapi.wnplatform.p208c.InterfaceC7795a;
import com.baidu.platform.comapi.wnplatform.p215i.InterfaceC7811a;
import com.baidu.platform.comapi.wnplatform.p215i.InterfaceC7813c;
import com.baidu.platform.comapi.wnplatform.p216j.InterfaceC7822f;

/* JADX INFO: renamed from: com.baidu.platform.comapi.wnplatform.o.b */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7847b extends AbstractC7698a implements InterfaceC7811a, InterfaceC7813c, InterfaceC7795a, InterfaceC7822f {
    /* JADX INFO: renamed from: a */
    public void mo40255a(Context context, View view, int i10, int i11, int i12, int i13) {
        if (view == null || !(view instanceof MapView)) {
            return;
        }
        ((MapView) view).getMap().setViewPadding(m42306a(context, i10), m42306a(context, i11), m42306a(context, i12), m42306a(context, i13));
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo40258a(InterfaceC7765a interfaceC7765a);

    /* JADX INFO: renamed from: a */
    public abstract void mo40259a(String str);

    /* JADX INFO: renamed from: a */
    public abstract void mo40260a(boolean z10);

    /* JADX INFO: renamed from: b */
    public abstract void mo40262b();

    /* JADX INFO: renamed from: c */
    public abstract void mo40265c();

    /* JADX INFO: renamed from: c */
    public abstract void mo40266c(int i10);

    /* JADX INFO: renamed from: d */
    public abstract void mo40268d(int i10);

    /* JADX INFO: renamed from: d */
    public abstract boolean mo40270d();

    /* JADX INFO: renamed from: e */
    public abstract void mo40271e();

    /* JADX INFO: renamed from: f */
    public abstract int mo40273f();

    /* JADX INFO: renamed from: g */
    public abstract int mo40274g();

    /* JADX INFO: renamed from: h */
    public abstract View mo40275h();

    /* JADX INFO: renamed from: i */
    public abstract float mo40276i();

    /* JADX INFO: renamed from: j */
    public abstract int mo40277j();

    /* JADX INFO: renamed from: k */
    public abstract int mo40278k();

    /* JADX INFO: renamed from: l */
    public abstract Handler mo40279l();

    /* JADX INFO: renamed from: m */
    public abstract int mo40280m();

    /* JADX INFO: renamed from: n */
    public abstract void mo40281n();

    /* JADX INFO: renamed from: o */
    public abstract void mo40282o();

    /* JADX INFO: renamed from: p */
    public abstract void mo40283p();

    /* JADX INFO: renamed from: q */
    public abstract void mo40284q();

    /* JADX INFO: renamed from: r */
    public abstract void mo40285r();

    /* JADX INFO: renamed from: a */
    private int m42306a(Context context, int i10) {
        return (int) ((context.getResources().getDisplayMetrics().density * i10) + 0.5f);
    }
}
