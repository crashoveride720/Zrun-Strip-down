package com.baidu.navisdk.pronavi.p154ui.buttoncollect.btnlogic;

import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.buttoncollect.btnlogic.p156i.InterfaceC6074a;
import com.baidu.navisdk.pronavi.p154ui.buttoncollect.btnlogic.p156i.InterfaceC6075b;
import com.baidu.navisdk.pronavi.p154ui.buttoncollect.data.C6083a;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.buttoncollect.btnlogic.a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6065a implements InterfaceC6074a, InterfaceC6075b {

    /* JADX INFO: renamed from: a */
    private C6083a f28463a;

    /* JADX INFO: renamed from: a */
    public final C6083a m29532a() {
        return this.f28463a;
    }

    /* JADX INFO: renamed from: b */
    public final String m29534b() {
        String strM29605i;
        C6083a c6083a = this.f28463a;
        return (c6083a == null || (strM29605i = c6083a.m29605i()) == null) ? "" : strM29605i;
    }

    /* JADX INFO: renamed from: c */
    public boolean mo29536c() {
        return false;
    }

    /* JADX INFO: renamed from: d */
    public boolean mo29537d() {
        return false;
    }

    /* JADX INFO: renamed from: e */
    public boolean mo29538e() {
        return false;
    }

    /* JADX INFO: renamed from: f */
    public void mo29539f() {
    }

    /* JADX INFO: renamed from: a */
    public final void m29533a(C6083a c6083a) {
        this.f28463a = c6083a;
    }

    /* JADX INFO: renamed from: b */
    public final void m29535b(C5978b c5978b) {
        c5978b.getClass();
        c5978b.m26210z().mo37336f();
    }
}
