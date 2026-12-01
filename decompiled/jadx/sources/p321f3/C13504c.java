package p321f3;

import android.net.Uri;
import java.io.EOFException;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import kg.AbstractC15407z;
import kg.C15378l0;
import p322f4.C13567f;
import p416jg.C14885h;
import p416jg.InterfaceC14884g;
import p472m3.C15876i0;
import p472m3.C15877j;
import p472m3.InterfaceC15889p;
import p472m3.InterfaceC15891q;
import p472m3.InterfaceC15893r;
import p472m3.InterfaceC15898u;
import p567q2.InterfaceC17566j;
import p631t2.C18598a;

/* JADX INFO: renamed from: f3.c */
/* JADX INFO: loaded from: classes.dex */
public final class C13504c implements InterfaceC13539o0 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC15898u f75573a;

    /* JADX INFO: renamed from: b */
    public InterfaceC15889p f75574b;

    /* JADX INFO: renamed from: c */
    public InterfaceC15891q f75575c;

    public C13504c(InterfaceC15898u interfaceC15898u) {
        this.f75573a = interfaceC15898u;
    }

    @Override // p321f3.InterfaceC13539o0
    /* JADX INFO: renamed from: a */
    public void mo72275a(long j10, long j11) {
        ((InterfaceC15889p) C18598a.m90016e(this.f75574b)).mo71439a(j10, j11);
    }

    @Override // p321f3.InterfaceC13539o0
    /* JADX INFO: renamed from: b */
    public void mo72276b() {
        InterfaceC15889p interfaceC15889p = this.f75574b;
        if (interfaceC15889p == null) {
            return;
        }
        InterfaceC15889p interfaceC15889pM81269j = interfaceC15889p.m81269j();
        if (interfaceC15889pM81269j instanceof C13567f) {
            ((C13567f) interfaceC15889pM81269j).m72644h();
        }
    }

    @Override // p321f3.InterfaceC13539o0
    /* JADX INFO: renamed from: c */
    public long mo72277c() {
        InterfaceC15891q interfaceC15891q = this.f75575c;
        if (interfaceC15891q != null) {
            return interfaceC15891q.getPosition();
        }
        return -1L;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0053  */
    @Override // p321f3.InterfaceC13539o0
    /* JADX INFO: renamed from: d */
    public void mo72278d(InterfaceC17566j interfaceC17566j, Uri uri, Map<String, List<String>> map, long j10, long j11, InterfaceC15893r interfaceC15893r) throws IOException {
        C15877j c15877j = new C15877j(interfaceC17566j, j10, j11);
        this.f75575c = c15877j;
        if (this.f75574b != null) {
            return;
        }
        InterfaceC15889p[] interfaceC15889pArrMo81241a = this.f75573a.mo81241a(uri, map);
        AbstractC15407z.a aVarM79732t = AbstractC15407z.m79732t(interfaceC15889pArrMo81241a.length);
        if (interfaceC15889pArrMo81241a.length == 1) {
            this.f75574b = interfaceC15889pArrMo81241a[0];
        } else {
            for (InterfaceC15889p interfaceC15889p : interfaceC15889pArrMo81241a) {
                try {
                    if (interfaceC15889p.mo71443i(c15877j)) {
                        this.f75574b = interfaceC15889p;
                        C18598a.m90018g(true);
                        c15877j.mo81219d();
                        break;
                    } else {
                        aVarM79732t.m79745k(interfaceC15889p.mo73443k());
                        boolean z10 = this.f75574b != null || c15877j.getPosition() == j10;
                        C18598a.m90018g(z10);
                        c15877j.mo81219d();
                    }
                } catch (EOFException unused) {
                    if (this.f75574b != null || c15877j.getPosition() == j10) {
                    }
                } catch (Throwable th2) {
                    C18598a.m90018g(this.f75574b != null || c15877j.getPosition() == j10);
                    c15877j.mo81219d();
                    throw th2;
                }
                C18598a.m90018g(z10);
                c15877j.mo81219d();
            }
            if (this.f75574b == null) {
                throw new C13530k1("None of the available extractors (" + C14885h.m77261g(", ").m77265d(C15378l0.m79565h(AbstractC15407z.m79737y(interfaceC15889pArrMo81241a), new InterfaceC14884g() { // from class: f3.b
                    @Override // p416jg.InterfaceC14884g
                    public final Object apply(Object obj) {
                        return ((InterfaceC15889p) obj).m81269j().getClass().getSimpleName();
                    }
                })) + ") could read the stream.", (Uri) C18598a.m90016e(uri), aVarM79732t.m79747m());
            }
        }
        this.f75574b.mo71441g(interfaceC15893r);
    }

    @Override // p321f3.InterfaceC13539o0
    /* JADX INFO: renamed from: e */
    public int mo72279e(C15876i0 c15876i0) throws IOException {
        return ((InterfaceC15889p) C18598a.m90016e(this.f75574b)).mo71444l((InterfaceC15891q) C18598a.m90016e(this.f75575c), c15876i0);
    }

    @Override // p321f3.InterfaceC13539o0
    public void release() {
        InterfaceC15889p interfaceC15889p = this.f75574b;
        if (interfaceC15889p != null) {
            interfaceC15889p.release();
            this.f75574b = null;
        }
        this.f75575c = null;
    }
}
