package androidx.recyclerview.widget;

/* JADX INFO: renamed from: androidx.recyclerview.widget.e */
/* JADX INFO: loaded from: classes.dex */
public class C1159e implements InterfaceC1173r {

    /* JADX INFO: renamed from: a */
    public final InterfaceC1173r f5258a;

    /* JADX INFO: renamed from: b */
    public int f5259b = 0;

    /* JADX INFO: renamed from: c */
    public int f5260c = -1;

    /* JADX INFO: renamed from: d */
    public int f5261d = -1;

    /* JADX INFO: renamed from: e */
    public Object f5262e = null;

    public C1159e(InterfaceC1173r interfaceC1173r) {
        this.f5258a = interfaceC1173r;
    }

    @Override // androidx.recyclerview.widget.InterfaceC1173r
    /* JADX INFO: renamed from: a */
    public void mo6143a(int i10, int i11) {
        int i12;
        if (this.f5259b == 1 && i10 >= (i12 = this.f5260c)) {
            int i13 = this.f5261d;
            if (i10 <= i12 + i13) {
                this.f5261d = i13 + i11;
                this.f5260c = Math.min(i10, i12);
                return;
            }
        }
        m6195e();
        this.f5260c = i10;
        this.f5261d = i11;
        this.f5259b = 1;
    }

    @Override // androidx.recyclerview.widget.InterfaceC1173r
    /* JADX INFO: renamed from: b */
    public void mo6144b(int i10, int i11) {
        int i12;
        if (this.f5259b == 2 && (i12 = this.f5260c) >= i10 && i12 <= i10 + i11) {
            this.f5261d += i11;
            this.f5260c = i10;
        } else {
            m6195e();
            this.f5260c = i10;
            this.f5261d = i11;
            this.f5259b = 2;
        }
    }

    @Override // androidx.recyclerview.widget.InterfaceC1173r
    /* JADX INFO: renamed from: c */
    public void mo6145c(int i10, int i11, Object obj) {
        int i12;
        if (this.f5259b == 3) {
            int i13 = this.f5260c;
            int i14 = this.f5261d;
            if (i10 <= i13 + i14 && (i12 = i10 + i11) >= i13 && this.f5262e == obj) {
                this.f5260c = Math.min(i10, i13);
                this.f5261d = Math.max(i14 + i13, i12) - this.f5260c;
                return;
            }
        }
        m6195e();
        this.f5260c = i10;
        this.f5261d = i11;
        this.f5262e = obj;
        this.f5259b = 3;
    }

    @Override // androidx.recyclerview.widget.InterfaceC1173r
    /* JADX INFO: renamed from: d */
    public void mo6146d(int i10, int i11) {
        m6195e();
        this.f5258a.mo6146d(i10, i11);
    }

    /* JADX INFO: renamed from: e */
    public void m6195e() {
        int i10 = this.f5259b;
        if (i10 == 0) {
            return;
        }
        if (i10 == 1) {
            this.f5258a.mo6143a(this.f5260c, this.f5261d);
        } else if (i10 == 2) {
            this.f5258a.mo6144b(this.f5260c, this.f5261d);
        } else if (i10 == 3) {
            this.f5258a.mo6145c(this.f5260c, this.f5261d, this.f5262e);
        }
        this.f5262e = null;
        this.f5259b = 0;
    }
}
