package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class st0 {

    /* JADX INFO: renamed from: a */
    public final m94 f56587a;

    /* JADX INFO: renamed from: b */
    public final List f56588b = new ArrayList();

    /* JADX INFO: renamed from: c */
    public ByteBuffer[] f56589c = new ByteBuffer[0];

    /* JADX INFO: renamed from: d */
    public boolean f56590d;

    public st0(m94 m94Var) {
        this.f56587a = m94Var;
        tu0 tu0Var = tu0.f57386e;
        this.f56590d = false;
    }

    /* JADX INFO: renamed from: a */
    public final tu0 m55826a(tu0 tu0Var) throws wx0 {
        tu0 tu0Var2 = tu0.f57386e;
        if (tu0Var.equals(tu0Var2)) {
            throw new wx0("Unhandled input format:", tu0Var);
        }
        int i10 = 0;
        while (true) {
            m94 m94Var = this.f56587a;
            if (i10 >= m94Var.size()) {
                return tu0Var;
            }
            xy0 xy0Var = (xy0) m94Var.get(i10);
            tu0 tu0VarMo48074d = xy0Var.mo48074d(tu0Var);
            if (xy0Var.zzc()) {
                g64.m49637h(!tu0VarMo48074d.equals(tu0Var2));
                tu0Var = tu0VarMo48074d;
            }
            i10++;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m55827b(vw0 vw0Var) {
        List list = this.f56588b;
        list.clear();
        this.f56590d = false;
        int i10 = 0;
        while (true) {
            m94 m94Var = this.f56587a;
            if (i10 >= m94Var.size()) {
                break;
            }
            xy0 xy0Var = (xy0) m94Var.get(i10);
            xy0Var.mo48073c(vw0Var);
            if (xy0Var.zzc()) {
                uv0 uv0Var = new uv0(vw0Var, null);
                uv0Var.m56723a(xy0Var.mo48071a(vw0Var.f58788a));
                vw0Var = uv0Var.m56726d();
                list.add(xy0Var);
            }
            i10++;
        }
        this.f56589c = new ByteBuffer[list.size()];
        for (int i11 = 0; i11 <= m55835j(); i11++) {
            this.f56589c[i11] = ((xy0) list.get(i11)).mo48069G0();
        }
    }

    /* JADX INFO: renamed from: c */
    public final boolean m55828c() {
        return !this.f56588b.isEmpty();
    }

    /* JADX INFO: renamed from: d */
    public final void m55829d(ByteBuffer byteBuffer) {
        if (!m55828c() || this.f56590d) {
            return;
        }
        m55834i(byteBuffer);
    }

    /* JADX INFO: renamed from: e */
    public final ByteBuffer m55830e() {
        if (!m55828c()) {
            return xy0.f59964a;
        }
        ByteBuffer byteBuffer = this.f56589c[m55835j()];
        if (byteBuffer.hasRemaining()) {
            return byteBuffer;
        }
        m55834i(xy0.f59964a);
        return this.f56589c[m55835j()];
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof st0)) {
            return false;
        }
        m94 m94Var = this.f56587a;
        int size = m94Var.size();
        m94 m94Var2 = ((st0) obj).f56587a;
        if (size != m94Var2.size()) {
            return false;
        }
        for (int i10 = 0; i10 < m94Var.size(); i10++) {
            if (m94Var.get(i10) != m94Var2.get(i10)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public final void m55831f() {
        if (!m55828c() || this.f56590d) {
            return;
        }
        this.f56590d = true;
        ((xy0) this.f56588b.get(0)).mo48079i();
    }

    /* JADX INFO: renamed from: g */
    public final boolean m55832g() {
        return this.f56590d && ((xy0) this.f56588b.get(m55835j())).mo48075e() && !this.f56589c[m55835j()].hasRemaining();
    }

    /* JADX INFO: renamed from: h */
    public final void m55833h() {
        int i10 = 0;
        while (true) {
            m94 m94Var = this.f56587a;
            if (i10 >= m94Var.size()) {
                this.f56588b.clear();
                this.f56589c = new ByteBuffer[0];
                tu0 tu0Var = tu0.f57386e;
                this.f56590d = false;
                return;
            }
            xy0 xy0Var = (xy0) m94Var.get(i10);
            xy0Var.mo48073c(vw0.f58787d);
            xy0Var.mo48070I0();
            i10++;
        }
    }

    public final int hashCode() {
        return this.f56587a.hashCode();
    }

    /* JADX INFO: renamed from: i */
    public final void m55834i(ByteBuffer byteBuffer) {
        boolean z10;
        do {
            z10 = false;
            for (int i10 = 0; i10 <= m55835j(); i10++) {
                if (!this.f56589c[i10].hasRemaining()) {
                    List list = this.f56588b;
                    xy0 xy0Var = (xy0) list.get(i10);
                    if (!xy0Var.mo48075e()) {
                        ByteBuffer byteBuffer2 = i10 > 0 ? this.f56589c[i10 - 1] : byteBuffer.hasRemaining() ? byteBuffer : xy0.f59964a;
                        long jRemaining = byteBuffer2.remaining();
                        xy0Var.mo48072b(byteBuffer2);
                        this.f56589c[i10] = xy0Var.mo48069G0();
                        boolean z11 = true;
                        if (jRemaining - ((long) byteBuffer2.remaining()) <= 0 && !this.f56589c[i10].hasRemaining()) {
                            z11 = false;
                        }
                        z10 |= z11;
                    } else if (!this.f56589c[i10].hasRemaining() && i10 < m55835j()) {
                        ((xy0) list.get(i10 + 1)).mo48079i();
                    }
                }
            }
        } while (z10);
    }

    /* JADX INFO: renamed from: j */
    public final int m55835j() {
        return this.f56589c.length - 1;
    }
}
