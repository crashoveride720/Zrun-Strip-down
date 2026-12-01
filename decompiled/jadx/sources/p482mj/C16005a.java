package p482mj;

import android.graphics.PointF;
import android.view.View;
import p461lj.InterfaceC15748g;
import p497nj.InterpolatorC16493b;

/* JADX INFO: renamed from: mj.a */
/* JADX INFO: loaded from: classes3.dex */
public class C16005a implements InterfaceC15748g {

    /* JADX INFO: renamed from: a */
    public PointF f84736a;

    /* JADX INFO: renamed from: b */
    public InterfaceC15748g f84737b;

    /* JADX INFO: renamed from: c */
    public boolean f84738c = true;

    @Override // p461lj.InterfaceC15748g
    /* JADX INFO: renamed from: a */
    public boolean mo80876a(View view) {
        InterfaceC15748g interfaceC15748g = this.f84737b;
        return interfaceC15748g != null ? interfaceC15748g.mo80876a(view) : InterpolatorC16493b.m82866b(view, this.f84736a);
    }

    @Override // p461lj.InterfaceC15748g
    /* JADX INFO: renamed from: b */
    public boolean mo80877b(View view) {
        InterfaceC15748g interfaceC15748g = this.f84737b;
        return interfaceC15748g != null ? interfaceC15748g.mo80877b(view) : InterpolatorC16493b.m82865a(view, this.f84736a, this.f84738c);
    }
}
