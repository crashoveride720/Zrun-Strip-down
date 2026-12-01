package com.baidu.navisdk.pronavi.logic.driving;

import com.baidu.navisdk.listeners.InterfaceC4856a;
import com.baidu.navisdk.model.datastruct.C4871a;
import com.baidu.navisdk.module.driving.C5052a;
import com.baidu.navisdk.pronavi.logic.service.AbstractC5793a;
import com.baidu.navisdk.util.common.C7283p0;
import com.baidu.navisdk.util.common.EnumC7268i;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.driving.b */
/* JADX INFO: loaded from: classes2.dex */
public class C5762b extends AbstractC5793a {

    /* JADX INFO: renamed from: c */
    private InterfaceC4856a f27694c;

    /* JADX INFO: renamed from: d */
    private C5763c f27695d;

    /* JADX INFO: renamed from: b */
    private C5052a f27693b = new C5052a();

    /* JADX INFO: renamed from: e */
    private C5761a f27696e = new C5761a();

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.driving.b$a */
    public class a implements InterfaceC4856a {
        public a() {
        }

        @Override // com.baidu.navisdk.listeners.InterfaceC4856a
        /* JADX INFO: renamed from: a */
        public void mo21942a(C4871a c4871a) {
            C5762b.this.m28089a(c4871a);
            if (C5762b.this.f27695d != null) {
                C5762b.this.f27695d.m28099a(C5762b.this.f27696e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m28089a(C4871a c4871a) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f27795a, "handlerLatestData: " + c4871a);
        }
        if (c4871a == null || !c4871a.m22033a()) {
            if (enumC7268i.m38117c()) {
                enumC7268i.m38116c(this.f27795a, "handlerLatestData data not valid");
                return;
            }
            return;
        }
        int i10 = c4871a.f23038a;
        C5761a c5761a = this.f27696e;
        if (i10 <= 0) {
            c5761a.f27691b = "--米";
        } else {
            c5761a.f27691b = C7283p0.m38225c(i10);
        }
        long j10 = c4871a.f23039b;
        C5761a c5761a2 = this.f27696e;
        if (j10 <= 0) {
            c5761a2.f27692c = "--分钟";
        } else {
            c5761a2.f27692c = C7283p0.m38224b(j10);
        }
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f27795a, "handlerLatestData: " + this.f27696e);
        }
    }

    /* JADX INFO: renamed from: d */
    private void m28092d() {
        if (this.f27694c == null) {
            this.f27694c = new a();
        }
    }

    /* JADX INFO: renamed from: b */
    public void m28096b() {
        C5052a c5052a = this.f27693b;
        if (c5052a != null) {
            c5052a.m23283b(this.f27694c);
            this.f27693b.m23284c();
        }
    }

    /* JADX INFO: renamed from: c */
    public void m28097c() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f27795a, "updateLatestData: ");
        }
        C5052a c5052a = this.f27693b;
        if (c5052a != null) {
            m28089a(c5052a.m23282b());
            C5763c c5763c = this.f27695d;
            if (c5763c != null) {
                c5763c.m28099a(this.f27696e);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m28095a(C5763c c5763c) {
        this.f27695d = c5763c;
    }

    /* JADX INFO: renamed from: a */
    public void m28094a(long j10) {
        if (this.f27693b != null) {
            m28097c();
            m28092d();
            this.f27693b.m23281a(this.f27694c);
            this.f27693b.m23280a(j10);
        }
    }

    @Override // com.baidu.navisdk.pronavi.logic.service.AbstractC5793a
    /* JADX INFO: renamed from: a */
    public void mo28093a() {
        super.mo28093a();
        C5052a c5052a = this.f27693b;
        if (c5052a != null) {
            c5052a.m23279a();
            this.f27693b.m23281a((InterfaceC4856a) null);
        }
        this.f27694c = null;
        this.f27695d = null;
    }
}
