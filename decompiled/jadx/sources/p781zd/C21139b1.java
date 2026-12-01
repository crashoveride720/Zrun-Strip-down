package p781zd;

import ae.C0192l;
import ae.C0195o;
import android.content.Context;
import com.google.android.gms.common.C8657e;
import java.io.IOException;
import sd.C18458a;

/* JADX INFO: renamed from: zd.b1 */
/* JADX INFO: loaded from: classes3.dex */
public final class C21139b1 extends AbstractC21138b0 {

    /* JADX INFO: renamed from: c */
    public final Context f102774c;

    public C21139b1(Context context) {
        this.f102774c = context;
    }

    @Override // p781zd.AbstractC21138b0
    /* JADX INFO: renamed from: a */
    public final void mo54001a() {
        boolean zM89604b;
        try {
            zM89604b = C18458a.m89604b(this.f102774c);
        } catch (C8657e | IOException | IllegalStateException e10) {
            int i10 = C21183m1.f102850b;
            C0195o.m905d("Fail to get isAdIdFakeForDebugLogging", e10);
            zM89604b = false;
        }
        C0192l.m878h(zM89604b);
        StringBuilder sb2 = new StringBuilder(String.valueOf(zM89604b).length() + 38);
        sb2.append("Update ad debug logging enablement as ");
        sb2.append(zM89604b);
        String string = sb2.toString();
        int i11 = C21183m1.f102850b;
        C0195o.m907f(string);
    }
}
