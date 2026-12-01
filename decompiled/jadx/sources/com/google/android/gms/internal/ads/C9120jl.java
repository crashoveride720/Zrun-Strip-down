package com.google.android.gms.internal.ads;

import java.io.UnsupportedEncodingException;
import java.util.Map;
import org.bouncycastle.i18n.LocalizedMessage;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.jl */
/* JADX INFO: loaded from: classes4.dex */
public class C9120jl extends AbstractC8971fk {

    /* JADX INFO: renamed from: m */
    public final Object f50878m;

    /* JADX INFO: renamed from: n */
    public final InterfaceC9156kk f50879n;

    public C9120jl(int i10, String str, InterfaceC9156kk interfaceC9156kk, InterfaceC9119jk interfaceC9119jk) {
        super(i10, str, interfaceC9119jk);
        this.f50878m = new Object();
        this.f50879n = interfaceC9156kk;
    }

    /* JADX INFO: renamed from: C */
    public void mo51387C(String str) {
        InterfaceC9156kk interfaceC9156kk;
        synchronized (this.f50878m) {
            interfaceC9156kk = this.f50879n;
        }
        interfaceC9156kk.mo51852a(str);
    }

    @Override // com.google.android.gms.internal.ads.AbstractC8971fk
    /* JADX INFO: renamed from: u */
    public final C9194lk mo49319u(C8785ak c8785ak) {
        String str;
        String str2;
        try {
            byte[] bArr = c8785ak.f42807b;
            Map map = c8785ak.f42808c;
            String str3 = LocalizedMessage.DEFAULT_ENCODING;
            if (map != null && (str2 = (String) map.get("Content-Type")) != null) {
                String[] strArrSplit = str2.split(";", 0);
                for (int i10 = 1; i10 < strArrSplit.length; i10++) {
                    String[] strArrSplit2 = strArrSplit[i10].trim().split("=", 0);
                    if (strArrSplit2.length == 2 && strArrSplit2[0].equals("charset")) {
                        str3 = strArrSplit2[1];
                        break;
                    }
                }
            }
            str = new String(bArr, str3);
        } catch (UnsupportedEncodingException unused) {
            str = new String(c8785ak.f42807b);
        }
        return C9194lk.m52325a(str, C8860cl.m47823a(c8785ak));
    }
}
