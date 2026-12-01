package p777z8;

import p510o8.InterfaceC16719r;
import p724x8.AbstractC20101g;

/* JADX INFO: renamed from: z8.e */
/* JADX INFO: loaded from: classes3.dex */
public class C21107e extends AbstractC20101g<C21105c> implements InterfaceC16719r {
    public C21107e(C21105c c21105c) {
        super(c21105c);
    }

    @Override // p510o8.InterfaceC16723v
    /* JADX INFO: renamed from: a */
    public void mo83702a() {
        ((C21105c) this.f99712a).stop();
        ((C21105c) this.f99712a).m98594k();
    }

    @Override // p724x8.AbstractC20101g, p510o8.InterfaceC16719r
    /* JADX INFO: renamed from: b */
    public void mo83720b() {
        ((C21105c) this.f99712a).m98588e().prepareToDraw();
    }

    @Override // p510o8.InterfaceC16723v
    /* JADX INFO: renamed from: c */
    public Class<C21105c> mo83704c() {
        return C21105c.class;
    }

    @Override // p510o8.InterfaceC16723v
    public int getSize() {
        return ((C21105c) this.f99712a).m98592i();
    }
}
