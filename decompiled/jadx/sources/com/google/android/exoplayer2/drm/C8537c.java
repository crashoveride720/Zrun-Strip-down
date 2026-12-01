package com.google.android.exoplayer2.drm;

import android.net.Uri;
import java.util.Map;
import kg.AbstractC15379l1;
import ng.C16475f;
import p438kd.C15326w;
import p438kd.InterfaceC15295b0;
import p456ld.C15678a;
import p456ld.C15703m0;
import p640tb.C18863x1;
import p727xb.InterfaceC20124q;

/* JADX INFO: renamed from: com.google.android.exoplayer2.drm.c */
/* JADX INFO: loaded from: classes3.dex */
public final class C8537c implements InterfaceC20124q {

    /* JADX INFO: renamed from: a */
    public final Object f41837a = new Object();

    /* JADX INFO: renamed from: b */
    public C18863x1.f f41838b;

    /* JADX INFO: renamed from: c */
    public InterfaceC8540f f41839c;

    /* JADX INFO: renamed from: d */
    public InterfaceC15295b0.b f41840d;

    /* JADX INFO: renamed from: e */
    public String f41841e;

    @Override // p727xb.InterfaceC20124q
    /* JADX INFO: renamed from: a */
    public InterfaceC8540f mo45155a(C18863x1 c18863x1) {
        InterfaceC8540f interfaceC8540f;
        C15678a.m80393e(c18863x1.f95803b);
        C18863x1.f fVar = c18863x1.f95803b.f95866c;
        if (fVar == null || C15703m0.f83822a < 18) {
            return InterfaceC8540f.f41848a;
        }
        synchronized (this.f41837a) {
            try {
                if (!C15703m0.m80620c(fVar, this.f41838b)) {
                    this.f41838b = fVar;
                    this.f41839c = m45156b(fVar);
                }
                interfaceC8540f = (InterfaceC8540f) C15678a.m80393e(this.f41839c);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return interfaceC8540f;
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC8540f m45156b(C18863x1.f fVar) {
        InterfaceC15295b0.b bVarM79271c = this.f41840d;
        if (bVarM79271c == null) {
            bVarM79271c = new C15326w.b().m79271c(this.f41841e);
        }
        Uri uri = fVar.f95835c;
        C8546l c8546l = new C8546l(uri == null ? null : uri.toString(), fVar.f95840h, bVarM79271c);
        AbstractC15379l1<Map.Entry<String, String>> it = fVar.f95837e.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, String> next = it.next();
            c8546l.m45224e(next.getKey(), next.getValue());
        }
        C8536b c8536bM45144a = new C8536b.b().m45148e(fVar.f95833a, C8545k.f41857d).m45145b(fVar.f95838f).m45146c(fVar.f95839g).m45147d(C16475f.m82791n(fVar.f95842j)).m45144a(c8546l);
        c8536bM45144a.m45132F(0, fVar.m91635c());
        return c8536bM45144a;
    }
}
