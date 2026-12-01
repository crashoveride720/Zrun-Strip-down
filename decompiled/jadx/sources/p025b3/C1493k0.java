package p025b3;

import android.net.Uri;
import android.text.TextUtils;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import kg.AbstractC15348b0;
import p567q2.C17562h;
import p631t2.C18598a;
import p631t2.C18643w0;
import p671v2.C19189m;
import p671v2.InterfaceC19182f;

/* JADX INFO: renamed from: b3.k0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1493k0 implements InterfaceC1497m0 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC19182f.a f6947a;

    /* JADX INFO: renamed from: b */
    public final String f6948b;

    /* JADX INFO: renamed from: c */
    public final boolean f6949c;

    /* JADX INFO: renamed from: d */
    public final Map<String, String> f6950d;

    public C1493k0(String str, boolean z10, InterfaceC19182f.a aVar) {
        C18598a.m90012a((z10 && TextUtils.isEmpty(str)) ? false : true);
        this.f6947a = aVar;
        this.f6948b = str;
        this.f6949c = z10;
        this.f6950d = new HashMap();
    }

    @Override // p025b3.InterfaceC1497m0
    /* JADX INFO: renamed from: a */
    public byte[] mo7943a(UUID uuid, InterfaceC1473a0.d dVar) throws C1499n0 {
        return C1511x.m7973a(this.f6947a.mo92679a(), dVar.m7833b() + "&signedRequest=" + C18643w0.m90360F(dVar.m7832a()), null, Collections.EMPTY_MAP);
    }

    @Override // p025b3.InterfaceC1497m0
    /* JADX INFO: renamed from: b */
    public byte[] mo7944b(UUID uuid, InterfaceC1473a0.a aVar) throws C1499n0 {
        String str;
        String strM7829b = aVar.m7829b();
        if (this.f6949c || TextUtils.isEmpty(strM7829b)) {
            strM7829b = this.f6948b;
        }
        if (TextUtils.isEmpty(strM7829b)) {
            C19189m.b bVar = new C19189m.b();
            Uri uri = Uri.EMPTY;
            throw new C1499n0(bVar.m92698h(uri).m92691a(), uri, AbstractC15348b0.m79337p(), 0L, new IllegalStateException("No license URL"));
        }
        HashMap map = new HashMap();
        UUID uuid2 = C17562h.f89475e;
        if (uuid2.equals(uuid)) {
            str = "text/xml";
        } else {
            str = C17562h.f89473c.equals(uuid) ? "application/json" : "application/octet-stream";
        }
        map.put("Content-Type", str);
        if (uuid2.equals(uuid)) {
            map.put("SOAPAction", "http://schemas.microsoft.com/DRM/2007/03/protocols/AcquireLicense");
        }
        synchronized (this.f6950d) {
            map.putAll(this.f6950d);
        }
        return C1511x.m7973a(this.f6947a.mo92679a(), strM7829b, aVar.m7828a(), map);
    }

    /* JADX INFO: renamed from: c */
    public void m7945c(String str, String str2) {
        C18598a.m90016e(str);
        C18598a.m90016e(str2);
        synchronized (this.f6950d) {
            this.f6950d.put(str, str2);
        }
    }
}
