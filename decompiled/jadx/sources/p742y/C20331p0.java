package p742y;

import androidx.camera.core.InterfaceC0667d;
import p022b0.InterfaceC1389l1;
import p270d0.C12936a;
import p293e0.C13238n;
import p293e0.InterfaceC13227c;

/* JADX INFO: renamed from: y.p0 */
/* JADX INFO: loaded from: classes.dex */
public final class C20331p0 extends AbstractC20328o0 {

    /* JADX INFO: renamed from: y.p0$a */
    public class a implements InterfaceC13227c<Void> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC0667d f100285a;

        public a(InterfaceC0667d interfaceC0667d) {
            this.f100285a = interfaceC0667d;
        }

        @Override // p293e0.InterfaceC13227c
        /* JADX INFO: renamed from: a */
        public void mo190a(Throwable th2) {
            this.f100285a.close();
        }

        @Override // p293e0.InterfaceC13227c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r10) {
        }
    }

    @Override // p742y.AbstractC20328o0
    /* JADX INFO: renamed from: d */
    public InterfaceC0667d mo3092d(InterfaceC1389l1 interfaceC1389l1) {
        return interfaceC1389l1.mo56g();
    }

    @Override // p742y.AbstractC20328o0
    /* JADX INFO: renamed from: g */
    public void mo3093g() {
    }

    @Override // p742y.AbstractC20328o0
    /* JADX INFO: renamed from: m */
    public void mo3094m(InterfaceC0667d interfaceC0667d) {
        C13238n.m71003j(m95925e(interfaceC0667d), new a(interfaceC0667d), C12936a.m69824a());
    }
}
