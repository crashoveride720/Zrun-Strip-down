package org.bouncycastle.asn1;

import java.io.IOException;
import java.util.Enumeration;
import retrofit2.C18109a0;

/* JADX INFO: loaded from: classes5.dex */
class LazyConstructionEnumeration implements Enumeration {
    private ASN1InputStream aIn;
    private Object nextObj = readObject();

    public LazyConstructionEnumeration(byte[] bArr) {
        this.aIn = new ASN1InputStream(bArr, true);
    }

    private Object readObject() {
        try {
            return this.aIn.readObject();
        } catch (IOException e10) {
            C17055b.m84660a("malformed DER construction: ", e10);
            return null;
        }
    }

    @Override // java.util.Enumeration
    public boolean hasMoreElements() {
        return this.nextObj != null;
    }

    @Override // java.util.Enumeration
    public Object nextElement() {
        Object obj = this.nextObj;
        if (obj != null) {
            this.nextObj = readObject();
            return obj;
        }
        C18109a0.m88300a();
        return null;
    }
}
