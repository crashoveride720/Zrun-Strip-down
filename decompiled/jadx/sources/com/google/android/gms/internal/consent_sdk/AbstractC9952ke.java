package com.google.android.gms.internal.consent_sdk;

import com.google.android.gms.internal.consent_sdk.AbstractC9893he;
import com.google.android.gms.internal.consent_sdk.AbstractC9952ke;
import java.io.IOException;
import java.io.OutputStream;
import java.util.logging.Logger;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.ke */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC9952ke<MessageType extends AbstractC9952ke<MessageType, BuilderType>, BuilderType extends AbstractC9893he<MessageType, BuilderType>> implements InterfaceC9792ch {
    protected int zza = 0;

    @Override // com.google.android.gms.internal.consent_sdk.InterfaceC9792ch
    /* JADX INFO: renamed from: J0 */
    public final AbstractC10192we mo58937J0() {
        try {
            int iMo58938O0 = mo58938O0();
            AbstractC10192we abstractC10192we = AbstractC10192we.f62167b;
            byte[] bArr = new byte[iMo58938O0];
            Logger logger = AbstractC9853ff.f61763b;
            C9769bf c9769bf = new C9769bf(bArr, 0, iMo58938O0);
            mo58939a(c9769bf);
            if (c9769bf.mo58878l() == 0) {
                return new C10152ue(bArr);
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e10) {
            throw new RuntimeException("Serializing " + getClass().getName() + " to a ByteString threw an IOException (should never happen).", e10);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m59174b(OutputStream outputStream) throws IOException {
        int iMo58938O0 = mo58938O0();
        Logger logger = AbstractC9853ff.f61763b;
        if (iMo58938O0 > 4096) {
            iMo58938O0 = 4096;
        }
        C9811df c9811df = new C9811df(outputStream, iMo58938O0);
        mo58939a(c9811df);
        c9811df.mo58904h();
    }

    /* JADX INFO: renamed from: c */
    public int mo59175c(InterfaceC10015nh interfaceC10015nh) {
        throw null;
    }
}
