package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.j75;
import com.google.android.gms.internal.ads.k75;
import java.io.IOException;
import java.io.OutputStream;
import java.util.List;
import p278d8.C13026c;

/* JADX INFO: loaded from: classes4.dex */
public abstract class k75<MessageType extends k75<MessageType, BuilderType>, BuilderType extends j75<MessageType, BuilderType>> implements ra5 {
    protected transient int zzq = 0;

    /* JADX INFO: renamed from: n */
    public static <T> void m51684n(Iterable<T> iterable, List<? super T> list) {
        j75.m51126m(iterable, list);
    }

    @Override // com.google.android.gms.internal.ads.ra5
    /* JADX INFO: renamed from: c */
    public void mo51685c(OutputStream outputStream) throws IOException {
        n85 n85Var = new n85(outputStream, o85.m53759b(mo52207g()));
        mo52158f(n85Var);
        n85Var.mo51735z();
    }

    @Override // com.google.android.gms.internal.ads.ra5
    /* JADX INFO: renamed from: d */
    public c85 mo51686d() {
        try {
            int iMo52207g = mo52207g();
            c85 c85Var = c85.f45180b;
            byte[] bArr = new byte[iMo52207g];
            k85 k85Var = new k85(bArr, 0, iMo52207g, null);
            mo52158f(k85Var);
            return y75.m58155a(k85Var, bArr);
        } catch (IOException e10) {
            C13026c.m70180a(m51692o("ByteString"), e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public byte[] m51687e() {
        try {
            int iMo52207g = mo52207g();
            byte[] bArr = new byte[iMo52207g];
            k85 k85Var = new k85(bArr, 0, iMo52207g, null);
            mo52158f(k85Var);
            k85Var.m53761d();
            return bArr;
        } catch (IOException e10) {
            C13026c.m70180a(m51692o("byte array"), e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: j */
    public int mo51688j() {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: k */
    public void mo51689k(int i10) {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: l */
    public int mo51690l(hb5 hb5Var) {
        return mo51688j();
    }

    /* JADX INFO: renamed from: m */
    public sb5 m51691m() {
        return new sb5(this);
    }

    /* JADX INFO: renamed from: o */
    public final String m51692o(String str) {
        String name = getClass().getName();
        StringBuilder sb2 = new StringBuilder(name.length() + 18 + String.valueOf(str).length() + 44);
        sb2.append("Serializing ");
        sb2.append(name);
        sb2.append(" to a ");
        sb2.append(str);
        sb2.append(" threw an IOException (should never happen).");
        return sb2.toString();
    }
}
