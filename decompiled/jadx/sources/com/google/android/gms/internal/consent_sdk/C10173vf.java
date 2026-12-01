package com.google.android.gms.internal.consent_sdk;

import com.google.android.gms.internal.consent_sdk.AbstractC10233yf;
import com.google.android.gms.internal.consent_sdk.C10173vf;
import p490n6.C16412h0;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.vf */
/* JADX INFO: loaded from: classes4.dex */
public class C10173vf<MessageType extends AbstractC10233yf<MessageType, BuilderType>, BuilderType extends C10173vf<MessageType, BuilderType>> extends AbstractC9893he<MessageType, BuilderType> {

    /* JADX INFO: renamed from: a */
    public final AbstractC10233yf f62151a;

    /* JADX INFO: renamed from: b */
    public AbstractC10233yf f62152b;

    public C10173vf(MessageType messagetype) {
        this.f62151a = messagetype;
        if (messagetype.m59481f()) {
            C16412h0.m82600a("Default instance must be immutable.");
            throw null;
        }
        this.f62152b = messagetype.m59485n();
    }

    @Override // com.google.android.gms.internal.consent_sdk.InterfaceC9813dh
    /* JADX INFO: renamed from: P0 */
    public final boolean mo58959P0() {
        return AbstractC10233yf.m59473i(this.f62152b, false);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final C10173vf clone() {
        C10173vf c10173vf = (C10173vf) this.f62151a.mo58869h(5, null, null);
        c10173vf.f62152b = mo58922J0();
        return c10173vf;
    }

    /* JADX INFO: renamed from: c */
    public final MessageType m59402c() {
        MessageType messagetype = (MessageType) mo58922J0();
        if (messagetype.mo58959P0()) {
            return messagetype;
        }
        throw new C9772bi(messagetype);
    }

    @Override // com.google.android.gms.internal.consent_sdk.InterfaceC9771bh
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public MessageType mo58922J0() {
        boolean zM59481f = this.f62152b.m59481f();
        MessageType messagetype = (MessageType) this.f62152b;
        if (!zM59481f) {
            return messagetype;
        }
        messagetype.m59486s();
        return (MessageType) this.f62152b;
    }

    /* JADX INFO: renamed from: f */
    public final void m59404f() {
        if (this.f62152b.m59481f()) {
            return;
        }
        m59405g();
    }

    /* JADX INFO: renamed from: g */
    public void m59405g() {
        AbstractC10233yf abstractC10233yfM59485n = this.f62151a.m59485n();
        C9935jh.m59134a().m59135b(abstractC10233yfM59485n.getClass()).mo59022c(abstractC10233yfM59485n, this.f62152b);
        this.f62152b = abstractC10233yfM59485n;
    }
}
