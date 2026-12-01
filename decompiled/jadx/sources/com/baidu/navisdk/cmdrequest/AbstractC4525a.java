package com.baidu.navisdk.cmdrequest;

import com.baidu.navisdk.util.common.LogUtil;

/* JADX INFO: renamed from: com.baidu.navisdk.cmdrequest.a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4525a {

    /* JADX INFO: renamed from: a */
    protected C4535f f21705a = new C4535f();

    /* JADX INFO: renamed from: b */
    protected C4538i f21706b;

    /* JADX INFO: renamed from: a */
    public abstract C4535f mo20040a();

    /* JADX INFO: renamed from: a */
    public C4535f m20053a(C4538i c4538i) {
        this.f21706b = c4538i;
        mo20055b(c4538i);
        C4535f c4535fMo20040a = mo20040a();
        this.f21705a = c4535fMo20040a;
        if (c4535fMo20040a == null) {
            LogUtil.m37974e("CommandBase", "warning: the command result is null.");
            this.f21705a = new C4535f(-9998);
        }
        C4535f c4535f = this.f21705a;
        if (c4535f == null || !c4535f.m20093a()) {
            mo20054b();
        } else {
            mo20041c();
        }
        return this.f21705a;
    }

    /* JADX INFO: renamed from: b */
    public void mo20054b() {
        if (this.f21706b == null || this.f21705a == null) {
            return;
        }
        LogUtil.m37974e("", "------------------------------\nhandler:" + this.f21706b.f21748e + "    \nError=" + this.f21705a.f21740a + "    \nstrdebug:" + this.f21705a.f21741b + "    \nstruser:" + this.f21705a.f21742c);
    }

    /* JADX INFO: renamed from: b */
    public abstract void mo20055b(C4538i c4538i);

    /* JADX INFO: renamed from: c */
    public void mo20041c() {
    }
}
