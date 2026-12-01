package com.google.android.exoplayer2.drm;

import android.net.Uri;
import android.text.TextUtils;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kg.AbstractC15348b0;
import p438kd.C15311j0;
import p438kd.C15319p;
import p438kd.C15321r;
import p438kd.InterfaceC15295b0;
import p456ld.C15678a;
import p456ld.C15703m0;
import p640tb.C18795j;
import p727xb.C20130w;

/* JADX INFO: renamed from: com.google.android.exoplayer2.drm.l */
/* JADX INFO: loaded from: classes3.dex */
public final class C8546l implements InterfaceC8547m {

    /* JADX INFO: renamed from: a */
    public final InterfaceC15295b0.b f41861a;

    /* JADX INFO: renamed from: b */
    public final String f41862b;

    /* JADX INFO: renamed from: c */
    public final boolean f41863c;

    /* JADX INFO: renamed from: d */
    public final Map<String, String> f41864d;

    public C8546l(String str, boolean z10, InterfaceC15295b0.b bVar) {
        C15678a.m80389a((z10 && TextUtils.isEmpty(str)) ? false : true);
        this.f41861a = bVar;
        this.f41862b = str;
        this.f41863c = z10;
        this.f41864d = new HashMap();
    }

    /* JADX INFO: renamed from: c */
    public static byte[] m45220c(InterfaceC15295b0.b bVar, String str, byte[] bArr, Map<String, String> map) throws C20130w {
        C15311j0 c15311j0 = new C15311j0(bVar.mo79147a());
        C15321r c15321rM79228a = new C15321r.b().m79236i(str).m79232e(map).m79231d(2).m79230c(bArr).m79229b(1).m79228a();
        int i10 = 0;
        C15321r c15321rM79228a2 = c15321rM79228a;
        while (true) {
            try {
                C15319p c15319p = new C15319p(c15311j0, c15321rM79228a2);
                try {
                    try {
                        byte[] bArrM80594J0 = C15703m0.m80594J0(c15319p);
                        C15703m0.m80640m(c15319p);
                        return bArrM80594J0;
                    } catch (InterfaceC15295b0.e e10) {
                        String strM45221d = m45221d(e10, i10);
                        if (strM45221d == null) {
                            throw e10;
                        }
                        i10++;
                        c15321rM79228a2 = c15321rM79228a2.m79225a().m79236i(strM45221d).m79228a();
                        C15703m0.m80640m(c15319p);
                    }
                } catch (Throwable th2) {
                    C15703m0.m80640m(c15319p);
                    throw th2;
                }
            } catch (Exception e11) {
                throw new C20130w(c15321rM79228a, (Uri) C15678a.m80393e(c15311j0.m79214o()), c15311j0.mo79212c(), c15311j0.m79213n(), e11);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static String m45221d(InterfaceC15295b0.e eVar, int i10) {
        Map<String, List<String>> map;
        List<String> list;
        int i11 = eVar.f82697d;
        if ((i11 != 307 && i11 != 308) || i10 >= 5 || (map = eVar.f82699f) == null || (list = map.get("Location")) == null || list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    @Override // com.google.android.exoplayer2.drm.InterfaceC8547m
    /* JADX INFO: renamed from: a */
    public byte[] mo45222a(UUID uuid, InterfaceC8544j.d dVar) throws C20130w {
        String strM45204b = dVar.m45204b();
        String strM80575A = C15703m0.m80575A(dVar.m45203a());
        StringBuilder sb2 = new StringBuilder(String.valueOf(strM45204b).length() + 15 + String.valueOf(strM80575A).length());
        sb2.append(strM45204b);
        sb2.append("&signedRequest=");
        sb2.append(strM80575A);
        return m45220c(this.f41861a, sb2.toString(), null, Collections.EMPTY_MAP);
    }

    @Override // com.google.android.exoplayer2.drm.InterfaceC8547m
    /* JADX INFO: renamed from: b */
    public byte[] mo45223b(UUID uuid, InterfaceC8544j.a aVar) throws C20130w {
        String str;
        String strM45201b = aVar.m45201b();
        if (this.f41863c || TextUtils.isEmpty(strM45201b)) {
            strM45201b = this.f41862b;
        }
        if (TextUtils.isEmpty(strM45201b)) {
            C15321r.b bVar = new C15321r.b();
            Uri uri = Uri.EMPTY;
            throw new C20130w(bVar.m79235h(uri).m79228a(), uri, AbstractC15348b0.m79337p(), 0L, new IllegalStateException("No license URL"));
        }
        HashMap map = new HashMap();
        UUID uuid2 = C18795j.f95413e;
        if (uuid2.equals(uuid)) {
            str = "text/xml";
        } else {
            str = C18795j.f95411c.equals(uuid) ? "application/json" : "application/octet-stream";
        }
        map.put("Content-Type", str);
        if (uuid2.equals(uuid)) {
            map.put("SOAPAction", "http://schemas.microsoft.com/DRM/2007/03/protocols/AcquireLicense");
        }
        synchronized (this.f41864d) {
            map.putAll(this.f41864d);
        }
        return m45220c(this.f41861a, strM45201b, aVar.m45200a(), map);
    }

    /* JADX INFO: renamed from: e */
    public void m45224e(String str, String str2) {
        C15678a.m80393e(str);
        C15678a.m80393e(str2);
        synchronized (this.f41864d) {
            this.f41864d.put(str, str2);
        }
    }
}
