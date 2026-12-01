package p730xe;

import android.content.Context;
import com.google.android.gms.common.C8648d;
import com.google.android.gms.common.api.C8624b;
import ne.C16465c;
import ne.InterfaceC16464b;
import p306ef.AbstractC13350i;
import p306ef.C13353l;
import p306ef.InterfaceC13340b;

/* JADX INFO: renamed from: xe.r */
/* JADX INFO: loaded from: classes4.dex */
public final class C20153r implements InterfaceC16464b {

    /* JADX INFO: renamed from: a */
    public final InterfaceC16464b f99771a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC16464b f99772b;

    public C20153r(Context context) {
        this.f99771a = new C20151p(context, C8648d.m45663f());
        this.f99772b = C20147l.m95346d(context);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ AbstractC13350i m95352a(C20153r c20153r, AbstractC13350i abstractC13350i) {
        if (!abstractC13350i.mo71765m() && !abstractC13350i.mo71763k()) {
            Exception excMo71761i = abstractC13350i.mo71761i();
            if (excMo71761i instanceof C8624b) {
                int iM45617b = ((C8624b) excMo71761i).m45617b();
                if (iM45617b == 43001 || iM45617b == 43002 || iM45617b == 43003 || iM45617b == 17) {
                    return c20153r.f99772b.mo82765b();
                }
                if (iM45617b == 43000) {
                    return C13353l.m71782b(new Exception("Failed to get app set ID due to an internal error. Please try again later."));
                }
                if (iM45617b == 15) {
                    return C13353l.m71782b(new Exception("The operation to get app set ID timed out. Please try again later."));
                }
            }
        }
        return abstractC13350i;
    }

    @Override // ne.InterfaceC16464b
    /* JADX INFO: renamed from: b */
    public final AbstractC13350i<C16465c> mo82765b() {
        return this.f99771a.mo82765b().mo71759g(new InterfaceC13340b() { // from class: xe.q
            @Override // p306ef.InterfaceC13340b
            /* JADX INFO: renamed from: a */
            public final Object mo54717a(AbstractC13350i abstractC13350i) {
                return C20153r.m95352a(this.f99770a, abstractC13350i);
            }
        });
    }
}
