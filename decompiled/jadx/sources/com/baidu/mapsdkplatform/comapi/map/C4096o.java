package com.baidu.mapsdkplatform.comapi.map;

import android.os.Message;

/* JADX INFO: renamed from: com.baidu.mapsdkplatform.comapi.map.o */
/* JADX INFO: loaded from: classes2.dex */
class C4096o {

    /* JADX INFO: renamed from: a */
    private InterfaceC4095n f20479a;

    /* JADX INFO: renamed from: a */
    public void m17767a(Message message) {
        if (message.what != 65289) {
            return;
        }
        int i10 = message.arg1;
        if (i10 != 12 && i10 != 101 && i10 != 102) {
            switch (i10) {
            }
        }
        InterfaceC4095n interfaceC4095n = this.f20479a;
        if (interfaceC4095n != null) {
            interfaceC4095n.mo16965a(i10, message.arg2);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m17769b(InterfaceC4095n interfaceC4095n) {
        this.f20479a = null;
    }

    /* JADX INFO: renamed from: a */
    public void m17768a(InterfaceC4095n interfaceC4095n) {
        this.f20479a = interfaceC4095n;
    }
}
