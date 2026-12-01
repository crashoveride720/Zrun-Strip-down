package com.artillery.wechat.model;

import java.util.List;
import jp.C15114a;
import kp.InterfaceC15559f;
import mp.C16285h2;
import mp.C16340s2;
import mp.InterfaceC16308m0;
import p389i8.C14528d0;
import p399ip.InterfaceC14674a;
import p399ip.InterfaceC14675b;
import p466lp.InterfaceC15832c;
import p466lp.InterfaceC15833d;
import p466lp.InterfaceC15834e;
import p466lp.InterfaceC15835f;
import p739xn.InterfaceC20227i;

/* JADX INFO: loaded from: classes.dex */
public /* synthetic */ class MessageSyncData$$serializer implements InterfaceC16308m0<MessageSyncData> {
    public static final MessageSyncData$$serializer INSTANCE;
    private static final InterfaceC15559f descriptor;

    static {
        MessageSyncData$$serializer messageSyncData$$serializer = new MessageSyncData$$serializer();
        INSTANCE = messageSyncData$$serializer;
        C16285h2 c16285h2 = new C16285h2("com.artillery.wechat.model.MessageSyncData", messageSyncData$$serializer, 1);
        c16285h2.m82291n("AddMsgs", true);
        descriptor = c16285h2;
    }

    private MessageSyncData$$serializer() {
    }

    @Override // mp.InterfaceC16308m0
    public final InterfaceC14675b<?>[] childSerializers() {
        return new InterfaceC14675b[]{C15114a.m78173t((InterfaceC14675b) MessageSyncData.$childSerializers[0].getValue())};
    }

    @Override // p399ip.InterfaceC14674a
    public final MessageSyncData deserialize(InterfaceC15834e interfaceC15834e) {
        List list;
        interfaceC15834e.getClass();
        InterfaceC15559f interfaceC15559f = descriptor;
        InterfaceC15832c interfaceC15832cMo80893c = interfaceC15834e.mo80893c(interfaceC15559f);
        InterfaceC20227i[] interfaceC20227iArr = MessageSyncData.$childSerializers;
        int i10 = 1;
        if (interfaceC15832cMo80893c.mo80902o()) {
            list = (List) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 0, (InterfaceC14674a) interfaceC20227iArr[0].getValue(), null);
        } else {
            boolean z10 = true;
            int i11 = 0;
            List list2 = null;
            while (z10) {
                int iMo80945g = interfaceC15832cMo80893c.mo80945g(interfaceC15559f);
                if (iMo80945g == -1) {
                    z10 = false;
                } else {
                    if (iMo80945g != 0) {
                        C14528d0.m75867a(iMo80945g);
                        return null;
                    }
                    list2 = (List) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 0, (InterfaceC14674a) interfaceC20227iArr[0].getValue(), list2);
                    i11 = 1;
                }
            }
            list = list2;
            i10 = i11;
        }
        interfaceC15832cMo80893c.mo80892a(interfaceC15559f);
        return new MessageSyncData(i10, list, (C16340s2) null);
    }

    @Override // p399ip.InterfaceC14675b, p399ip.InterfaceC14685l, p399ip.InterfaceC14674a
    public final InterfaceC15559f getDescriptor() {
        return descriptor;
    }

    @Override // p399ip.InterfaceC14685l
    public final void serialize(InterfaceC15835f interfaceC15835f, MessageSyncData messageSyncData) {
        interfaceC15835f.getClass();
        messageSyncData.getClass();
        InterfaceC15559f interfaceC15559f = descriptor;
        InterfaceC15833d interfaceC15833dMo80921c = interfaceC15835f.mo80921c(interfaceC15559f);
        MessageSyncData.write$Self$WeChat_release(messageSyncData, interfaceC15833dMo80921c, interfaceC15559f);
        interfaceC15833dMo80921c.mo80920a(interfaceC15559f);
    }

    @Override // mp.InterfaceC16308m0
    public /* bridge */ /* synthetic */ InterfaceC14675b[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
