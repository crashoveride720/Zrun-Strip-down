package com.baidu.navisdk.ugc.quickinput.sugs;

import com.baidu.navisdk.ugc.report.data.datarepository.C6567i;
import com.baidu.navisdk.ugc.report.data.datarepository.C6568j;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.quickinput.sugs.d */
/* JADX INFO: loaded from: classes2.dex */
class C6541d implements C6540c.c {

    /* JADX INFO: renamed from: a */
    private InterfaceC6539b f30743a;

    /* JADX INFO: renamed from: c */
    private int f30745c = 0;

    /* JADX INFO: renamed from: b */
    private C6540c f30744b = new C6540c(this);

    public C6541d(InterfaceC6539b interfaceC6539b) {
        this.f30743a = interfaceC6539b;
    }

    /* JADX INFO: renamed from: a */
    public void m32600a(int i10) {
        if (this.f30743a != null) {
            if (C6567i.m32802c().m32803a()) {
                this.f30743a.mo32583a(null, C6567i.m32802c().m32806b());
                return;
            }
            String[] strArrM32805a = C6567i.m32802c().m32805a(i10);
            if (strArrM32805a == null) {
                this.f30743a.mo32583a(null, C6567i.m32802c().m32806b());
                return;
            }
            C6568j c6568j = new C6568j();
            c6568j.m32817a(strArrM32805a);
            this.f30743a.mo32583a(c6568j, C6567i.m32802c().m32806b());
        }
    }

    /* JADX INFO: renamed from: b */
    public void m32602b() {
        this.f30743a = null;
        C6540c c6540c = this.f30744b;
        if (c6540c != null) {
            c6540c.m32596a();
            this.f30744b = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m32599a() {
        this.f30745c = -1;
    }

    /* JADX INFO: renamed from: a */
    public void m32601a(String str, int i10) {
        C6540c c6540c = this.f30744b;
        if (c6540c != null) {
            int i11 = this.f30745c + 1;
            this.f30745c = i11;
            c6540c.m32597a(str, i11, i10);
        }
    }

    @Override // com.baidu.navisdk.ugc.quickinput.sugs.C6540c.c
    /* JADX INFO: renamed from: a */
    public void mo32598a(C6568j c6568j) {
        if (this.f30743a != null) {
            if (c6568j != null && c6568j.m32818b() == this.f30745c) {
                this.f30743a.mo32582a(c6568j);
            } else {
                this.f30743a.mo32582a(null);
            }
        }
    }
}
