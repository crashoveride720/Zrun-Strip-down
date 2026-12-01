package ug;

import p732xg.C20164a;

/* JADX INFO: renamed from: ug.b */
/* JADX INFO: loaded from: classes4.dex */
public final class C19077b extends AbstractC19082g {

    /* JADX INFO: renamed from: c */
    public final short f96738c;

    /* JADX INFO: renamed from: d */
    public final short f96739d;

    public C19077b(AbstractC19082g abstractC19082g, int i10, int i11) {
        super(abstractC19082g);
        this.f96738c = (short) i10;
        this.f96739d = (short) i11;
    }

    @Override // ug.AbstractC19082g
    /* JADX INFO: renamed from: c */
    public void mo92475c(C20164a c20164a, byte[] bArr) {
        int i10 = 0;
        while (true) {
            short s10 = this.f96739d;
            if (i10 >= s10) {
                return;
            }
            if (i10 == 0 || (i10 == 31 && s10 <= 62)) {
                c20164a.m95397c(31, 5);
                short s11 = this.f96739d;
                if (s11 > 62) {
                    c20164a.m95397c(s11 - 31, 16);
                } else if (i10 == 0) {
                    c20164a.m95397c(Math.min((int) s11, 31), 5);
                } else {
                    c20164a.m95397c(s11 - 31, 5);
                }
            }
            c20164a.m95397c(bArr[this.f96738c + i10], 8);
            i10++;
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("<");
        sb2.append((int) this.f96738c);
        sb2.append("::");
        sb2.append((this.f96738c + this.f96739d) - 1);
        sb2.append('>');
        return sb2.toString();
    }
}
