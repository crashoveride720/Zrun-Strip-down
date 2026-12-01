package com.baidu.navisdk.p159ui.routeguide.navicenter;

import android.util.SparseArray;
import com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4720h;
import com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4726k;
import com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4728m;
import com.baidu.navisdk.framework.interfaces.pronavi.multinavi.InterfaceC4730b;
import com.baidu.navisdk.module.newguide.controllers.C5127a;
import com.baidu.navisdk.module.newguide.recommendvoice.C5132b;
import com.baidu.navisdk.module.pronavi.abs.InterfaceC5233a;
import com.baidu.navisdk.p159ui.routeguide.control.C6804e;
import com.baidu.navisdk.p159ui.routeguide.control.C6808i;
import com.baidu.navisdk.p159ui.routeguide.control.C6814j;
import com.baidu.navisdk.p159ui.routeguide.control.C6816l;
import com.baidu.navisdk.p159ui.routeguide.control.C6817m;
import com.baidu.navisdk.p159ui.routeguide.control.C6824t;
import com.baidu.navisdk.p159ui.routeguide.control.C6826v;
import com.baidu.navisdk.p159ui.routeguide.control.C6827w;
import com.baidu.navisdk.p159ui.routeguide.p163ar.C6732a;
import com.baidu.navisdk.pronavi.carlogooffset.C5432a;
import com.baidu.navisdk.pronavi.carlogooffset.p137i.InterfaceC5434b;
import com.baidu.navisdk.pronavi.mapshow.C5883a;
import com.baidu.navisdk.pronavi.mapshow.p148i.InterfaceC5885b;
import com.baidu.navisdk.pronavi.style.C5949b;
import com.baidu.navisdk.pronavi.style.p152i.InterfaceC5954b;
import com.baidu.navisdk.util.common.LogUtil;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.navicenter.c */
/* JADX INFO: loaded from: classes3.dex */
public class C7008c {

    /* JADX INFO: renamed from: b */
    private static final Object f34112b = new Object();

    /* JADX INFO: renamed from: a */
    private final SparseArray<InterfaceC5233a> f34113a = new SparseArray<>(32);

    /* JADX INFO: renamed from: a */
    private <T extends InterfaceC5233a> T m37241a(int i10, Class<T> cls, boolean z10) {
        T t10;
        T t11 = (T) this.f34113a.get(i10);
        if (t11 != null && cls.isInstance(t11)) {
            return t11;
        }
        synchronized (f34112b) {
            try {
                t10 = (T) this.f34113a.get(i10);
                if (t10 == null && z10) {
                    try {
                        T tNewInstance = cls.newInstance();
                        try {
                            this.f34113a.put(i10, tNewInstance);
                            t10 = tNewInstance;
                        } catch (Throwable th2) {
                            th = th2;
                            t10 = tNewInstance;
                            if (LogUtil.LOGGABLE) {
                                th.printStackTrace();
                                LogUtil.printException("obtainController-controllerTag:" + i10, th);
                            }
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return t10;
    }

    /* JADX INFO: renamed from: b */
    public InterfaceC5954b m37244b(boolean z10) {
        return (InterfaceC5954b) m37241a(15, C5949b.class, z10);
    }

    /* JADX INFO: renamed from: c */
    public C6814j m37247c() {
        return (C6814j) m37240a(13, C6814j.class);
    }

    /* JADX INFO: renamed from: d */
    public InterfaceC5434b m37248d() {
        return (InterfaceC5434b) m37240a(17, C5432a.class);
    }

    /* JADX INFO: renamed from: e */
    public InterfaceC4720h m37249e() {
        return (InterfaceC4720h) m37240a(4, C6816l.class);
    }

    /* JADX INFO: renamed from: f */
    public C5127a m37250f() {
        return (C5127a) m37240a(7, C5127a.class);
    }

    /* JADX INFO: renamed from: g */
    public C6817m m37251g() {
        return (C6817m) m37240a(11, C6817m.class);
    }

    /* JADX INFO: renamed from: h */
    public InterfaceC5885b m37252h() {
        return (InterfaceC5885b) m37240a(16, C5883a.class);
    }

    /* JADX INFO: renamed from: i */
    public C6824t m37253i() {
        return (C6824t) m37240a(9, C6824t.class);
    }

    /* JADX INFO: renamed from: j */
    public C5132b m37254j() {
        return (C5132b) m37240a(12, C5132b.class);
    }

    /* JADX INFO: renamed from: k */
    public InterfaceC4726k m37255k() {
        return (InterfaceC4726k) m37240a(8, C6826v.class);
    }

    /* JADX INFO: renamed from: l */
    public InterfaceC4728m m37256l() {
        return (InterfaceC4728m) m37240a(6, C6827w.class);
    }

    /* JADX INFO: renamed from: m */
    public void m37257m() {
        if (this.f34113a.size() > 0) {
            for (int i10 = 0; i10 < this.f34113a.size(); i10++) {
                this.f34113a.valueAt(i10).release();
            }
        }
        synchronized (f34112b) {
            this.f34113a.clear();
        }
    }

    /* JADX INFO: renamed from: b */
    public C6808i m37245b() {
        return (C6808i) m37240a(2, C6808i.class);
    }

    /* JADX INFO: renamed from: c */
    public InterfaceC4730b m37246c(boolean z10) {
        return null;
    }

    /* JADX INFO: renamed from: a */
    public C6732a m37242a(boolean z10) {
        return (C6732a) m37241a(14, C6732a.class, z10);
    }

    /* JADX INFO: renamed from: a */
    private <T extends InterfaceC5233a> T m37240a(int i10, Class<T> cls) {
        return (T) m37241a(i10, cls, true);
    }

    /* JADX INFO: renamed from: a */
    public C6804e m37243a() {
        return (C6804e) m37240a(3, C6804e.class);
    }
}
