package p001a0;

import android.util.Pair;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.InterfaceC0667d;
import java.util.concurrent.Executor;
import p022b0.C1434w2;
import p022b0.InterfaceC1389l1;
import p318f0.C13457c;
import p502o0.C16632k;
import p630t1.C18595i;
import p742y.C20350v1;

/* JADX INFO: renamed from: a0.f0 */
/* JADX INFO: loaded from: classes.dex */
public class C0020f0 implements InterfaceC1389l1 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC1389l1 f33a;

    /* JADX INFO: renamed from: b */
    public C0043q0 f34b;

    public C0020f0(InterfaceC1389l1 interfaceC1389l1) {
        this.f33a = interfaceC1389l1;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m50b(C0020f0 c0020f0, InterfaceC1389l1.a aVar, InterfaceC1389l1 interfaceC1389l1) {
        c0020f0.getClass();
        aVar.mo47a(c0020f0);
    }

    @Override // p022b0.InterfaceC1389l1
    /* JADX INFO: renamed from: a */
    public InterfaceC0667d mo51a() {
        return m59j(this.f33a.mo51a());
    }

    @Override // p022b0.InterfaceC1389l1
    /* JADX INFO: renamed from: c */
    public int mo52c() {
        return this.f33a.mo52c();
    }

    @Override // p022b0.InterfaceC1389l1
    public void close() {
        this.f33a.close();
    }

    @Override // p022b0.InterfaceC1389l1
    /* JADX INFO: renamed from: d */
    public void mo53d() {
        this.f33a.mo53d();
    }

    @Override // p022b0.InterfaceC1389l1
    /* JADX INFO: renamed from: e */
    public void mo54e(final InterfaceC1389l1.a aVar, Executor executor) {
        this.f33a.mo54e(new InterfaceC1389l1.a() { // from class: a0.e0
            @Override // p022b0.InterfaceC1389l1.a
            /* JADX INFO: renamed from: a */
            public final void mo47a(InterfaceC1389l1 interfaceC1389l1) {
                C0020f0.m50b(this.f27a, aVar, interfaceC1389l1);
            }
        }, executor);
    }

    @Override // p022b0.InterfaceC1389l1
    /* JADX INFO: renamed from: f */
    public int mo55f() {
        return this.f33a.mo55f();
    }

    @Override // p022b0.InterfaceC1389l1
    /* JADX INFO: renamed from: g */
    public InterfaceC0667d mo56g() {
        return m59j(this.f33a.mo56g());
    }

    @Override // p022b0.InterfaceC1389l1
    public int getHeight() {
        return this.f33a.getHeight();
    }

    @Override // p022b0.InterfaceC1389l1
    public Surface getSurface() {
        return this.f33a.getSurface();
    }

    @Override // p022b0.InterfaceC1389l1
    public int getWidth() {
        return this.f33a.getWidth();
    }

    /* JADX INFO: renamed from: h */
    public void m57h(C0043q0 c0043q0) {
        C18595i.m90010j(this.f34b == null, "Pending request should be null");
        this.f34b = c0043q0;
    }

    /* JADX INFO: renamed from: i */
    public void m58i() {
        this.f34b = null;
    }

    /* JADX INFO: renamed from: j */
    public final InterfaceC0667d m59j(InterfaceC0667d interfaceC0667d) {
        if (interfaceC0667d == null) {
            return null;
        }
        C1434w2 c1434w2M7618b = this.f34b == null ? C1434w2.m7618b() : C1434w2.m7617a(new Pair(this.f34b.m127i(), this.f34b.m126h().get(0)));
        this.f34b = null;
        return new C20350v1(interfaceC0667d, new Size(interfaceC0667d.getWidth(), interfaceC0667d.getHeight()), new C13457c(new C16632k(c1434w2M7618b, interfaceC0667d.mo160e1().getTimestamp())));
    }
}
