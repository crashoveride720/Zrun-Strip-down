package p528op;

import np.AbstractC16581b;

/* JADX INFO: renamed from: op.k */
/* JADX INFO: loaded from: classes5.dex */
public final class C17024k extends C17018h {

    /* JADX INFO: renamed from: c */
    public final AbstractC16581b f87645c;

    /* JADX INFO: renamed from: d */
    public int f87646d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C17024k(InterfaceC17032o interfaceC17032o, AbstractC16581b abstractC16581b) {
        super(interfaceC17032o);
        interfaceC17032o.getClass();
        abstractC16581b.getClass();
        this.f87645c = abstractC16581b;
    }

    @Override // p528op.C17018h
    /* JADX INFO: renamed from: b */
    public void mo84569b() {
        m84582o(true);
        this.f87646d++;
    }

    @Override // p528op.C17018h
    /* JADX INFO: renamed from: c */
    public void mo84570c() {
        m84582o(false);
        m84578k("\n");
        int i10 = this.f87646d;
        for (int i11 = 0; i11 < i10; i11++) {
            m84578k(this.f87645c.m83165c().m83212n());
        }
    }

    @Override // p528op.C17018h
    /* JADX INFO: renamed from: d */
    public void mo84571d() {
        if (m84568a()) {
            m84582o(false);
        } else {
            mo84570c();
        }
    }

    @Override // p528op.C17018h
    /* JADX INFO: renamed from: p */
    public void mo84583p() {
        m84573f(' ');
    }

    @Override // p528op.C17018h
    /* JADX INFO: renamed from: q */
    public void mo84584q() {
        this.f87646d--;
    }
}
