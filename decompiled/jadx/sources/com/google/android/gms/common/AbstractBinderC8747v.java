package com.google.android.gms.common;

import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.internal.AbstractBinderC8677e1;
import com.google.android.gms.common.internal.C8690k;
import com.google.android.gms.common.internal.InterfaceC8680f1;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;
import org.bouncycastle.i18n.LocalizedMessage;
import p614rp.C18227h;
import p658ue.BinderC19072b;
import p658ue.InterfaceC19071a;

/* JADX INFO: renamed from: com.google.android.gms.common.v */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractBinderC8747v extends AbstractBinderC8677e1 {

    /* JADX INFO: renamed from: a */
    public final int f42391a;

    public AbstractBinderC8747v(byte[] bArr) {
        C8690k.m45789a(bArr.length == 25);
        this.f42391a = Arrays.hashCode(bArr);
    }

    /* JADX INFO: renamed from: n1 */
    public static byte[] m45861n1(String str) {
        try {
            return str.getBytes(LocalizedMessage.DEFAULT_ENCODING);
        } catch (UnsupportedEncodingException e10) {
            C18227h.m88594a(e10);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        InterfaceC19071a interfaceC19071aMo45765j;
        if (!(obj instanceof InterfaceC8680f1)) {
            return false;
        }
        try {
            InterfaceC8680f1 interfaceC8680f1 = (InterfaceC8680f1) obj;
            if (interfaceC8680f1.mo45764i() == this.f42391a && (interfaceC19071aMo45765j = interfaceC8680f1.mo45765j()) != null) {
                return Arrays.equals(mo45862z0(), (byte[]) BinderC19072b.m92463z0(interfaceC19071aMo45765j));
            }
            return false;
        } catch (RemoteException e10) {
            Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e10);
            return false;
        }
    }

    public final int hashCode() {
        return this.f42391a;
    }

    @Override // com.google.android.gms.common.internal.InterfaceC8680f1
    /* JADX INFO: renamed from: i */
    public final int mo45764i() {
        return this.f42391a;
    }

    @Override // com.google.android.gms.common.internal.InterfaceC8680f1
    /* JADX INFO: renamed from: j */
    public final InterfaceC19071a mo45765j() {
        return BinderC19072b.m92462n1(mo45862z0());
    }

    /* JADX INFO: renamed from: z0 */
    public abstract byte[] mo45862z0();
}
