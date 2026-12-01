package com.baidu.navisdk.asr.p123i;

import com.baidu.navisdk.asr.EnumC4341h;
import com.baidu.navisdk.asr.model.C4354a;
import com.baidu.navisdk.framework.interfaces.asr.C4675a;
import com.baidu.navisdk.model.asr.C4866b;

/* JADX INFO: renamed from: com.baidu.navisdk.asr.i.g */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4349g {

    /* JADX INFO: renamed from: a */
    protected boolean f21340a = false;

    /* JADX INFO: renamed from: b */
    private C4866b f21341b = null;

    /* JADX INFO: renamed from: a */
    public abstract C4354a mo19308a(InterfaceC4353k interfaceC4353k);

    /* JADX INFO: renamed from: a */
    public abstract void mo19310a(EnumC4341h enumC4341h);

    /* JADX INFO: renamed from: a */
    public void m19312a(C4866b c4866b) {
        this.f21341b = c4866b;
    }

    /* JADX INFO: renamed from: b */
    public boolean m19313b() {
        return this.f21340a;
    }

    /* JADX INFO: renamed from: a */
    public void mo19311a(C4675a c4675a) {
    }

    /* JADX INFO: renamed from: a */
    public C4866b m19309a() {
        return this.f21341b;
    }
}
