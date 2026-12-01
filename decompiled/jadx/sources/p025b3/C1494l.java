package p025b3;

import android.net.Uri;
import java.util.Map;
import kg.AbstractC15379l1;
import ng.C16475f;
import p384i3.InterfaceC14472j;
import p567q2.C17590w;
import p631t2.C18598a;
import p671v2.C19191o;
import p671v2.InterfaceC19182f;

/* JADX INFO: renamed from: b3.l */
/* JADX INFO: loaded from: classes.dex */
public final class C1494l implements InterfaceC1510w {

    /* JADX INFO: renamed from: a */
    public final Object f6951a = new Object();

    /* JADX INFO: renamed from: b */
    public C17590w.f f6952b;

    /* JADX INFO: renamed from: c */
    public InterfaceC1508u f6953c;

    /* JADX INFO: renamed from: d */
    public InterfaceC19182f.a f6954d;

    /* JADX INFO: renamed from: e */
    public String f6955e;

    /* JADX INFO: renamed from: f */
    public InterfaceC14472j f6956f;

    @Override // p025b3.InterfaceC1510w
    /* JADX INFO: renamed from: a */
    public InterfaceC1508u mo7946a(C17590w c17590w) {
        InterfaceC1508u interfaceC1508u;
        C18598a.m90016e(c17590w.f89736b);
        C17590w.f fVar = c17590w.f89736b.f89833c;
        if (fVar == null) {
            return InterfaceC1508u.f6982a;
        }
        synchronized (this.f6951a) {
            try {
                if (!fVar.equals(this.f6952b)) {
                    this.f6952b = fVar;
                    this.f6953c = m7947b(fVar);
                }
                interfaceC1508u = (InterfaceC1508u) C18598a.m90016e(this.f6953c);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return interfaceC1508u;
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC1508u m7947b(C17590w.f fVar) {
        InterfaceC19182f.a aVarM92722f = this.f6954d;
        if (aVarM92722f == null) {
            aVarM92722f = new C19191o.b().m92722f(this.f6955e);
        }
        Uri uri = fVar.f89790c;
        C1493k0 c1493k0 = new C1493k0(uri == null ? null : uri.toString(), fVar.f89795h, aVarM92722f);
        AbstractC15379l1<Map.Entry<String, String>> it = fVar.f89792e.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, String> next = it.next();
            c1493k0.m7945c(next.getKey(), next.getValue());
        }
        C1486h.b bVarM7916e = new C1486h.b().m7917f(fVar.f89788a, C1491j0.f6942d).m7914c(fVar.f89793f).m7915d(fVar.f89794g).m7916e(C16475f.m82791n(fVar.f89797j));
        InterfaceC14472j interfaceC14472j = this.f6956f;
        if (interfaceC14472j != null) {
            bVarM7916e.m7913b(interfaceC14472j);
        }
        C1486h c1486hM7912a = bVarM7916e.m7912a(c1493k0);
        c1486hM7912a.m7899F(0, fVar.m85870c());
        return c1486hM7912a;
    }
}
