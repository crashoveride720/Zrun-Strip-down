package com.google.android.gms.internal.ads;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class rx5 implements f06 {

    /* JADX INFO: renamed from: a */
    public final m94 f55901a;

    /* JADX INFO: renamed from: b */
    public long f55902b;

    public rx5(List list, List list2) {
        dc4 dc4Var = m94.f52503b;
        i94 i94Var = new i94();
        g64.m49630a(list.size() == list2.size());
        for (int i10 = 0; i10 < list.size(); i10++) {
            i94Var.m50653g(new qx5((f06) list.get(i10), (List) list2.get(i10)));
        }
        this.f55901a = i94Var.m50656j();
        this.f55902b = -9223372036854775807L;
    }

    @Override // com.google.android.gms.internal.ads.f06
    /* JADX INFO: renamed from: a */
    public final void mo46704a(long j10) {
        int i10 = 0;
        while (true) {
            m94 m94Var = this.f55901a;
            if (i10 >= m94Var.size()) {
                return;
            }
            ((qx5) m94Var.get(i10)).mo46704a(j10);
            i10++;
        }
    }

    @Override // com.google.android.gms.internal.ads.f06
    /* JADX INFO: renamed from: c */
    public final boolean mo46706c(hm5 hm5Var) {
        boolean zMo46706c;
        boolean z10 = false;
        do {
            long jZzc = zzc();
            if (jZzc == Long.MIN_VALUE) {
                break;
            }
            int i10 = 0;
            zMo46706c = false;
            while (true) {
                m94 m94Var = this.f55901a;
                if (i10 >= m94Var.size()) {
                    break;
                }
                long jZzc2 = ((qx5) m94Var.get(i10)).zzc();
                boolean z11 = jZzc2 != Long.MIN_VALUE && jZzc2 <= hm5Var.f49353a;
                if (jZzc2 == jZzc || z11) {
                    zMo46706c |= ((qx5) m94Var.get(i10)).mo46706c(hm5Var);
                }
                i10++;
            }
            z10 |= zMo46706c;
        } while (zMo46706c);
        return z10;
    }

    @Override // com.google.android.gms.internal.ads.f06
    /* JADX INFO: renamed from: i */
    public final boolean mo46712i() {
        int i10 = 0;
        while (true) {
            m94 m94Var = this.f55901a;
            if (i10 >= m94Var.size()) {
                return false;
            }
            if (((qx5) m94Var.get(i10)).mo46712i()) {
                return true;
            }
            i10++;
        }
    }

    @Override // com.google.android.gms.internal.ads.f06
    /* JADX INFO: renamed from: p */
    public final long mo46719p() {
        int i10 = 0;
        long jMin = Long.MAX_VALUE;
        long jMin2 = Long.MAX_VALUE;
        while (true) {
            m94 m94Var = this.f55901a;
            if (i10 >= m94Var.size()) {
                break;
            }
            qx5 qx5Var = (qx5) m94Var.get(i10);
            long jMo46719p = qx5Var.mo46719p();
            if ((qx5Var.m54885e().contains(1) || qx5Var.m54885e().contains(2) || qx5Var.m54885e().contains(4)) && jMo46719p != Long.MIN_VALUE) {
                jMin = Math.min(jMin, jMo46719p);
            }
            if (jMo46719p != Long.MIN_VALUE) {
                jMin2 = Math.min(jMin2, jMo46719p);
            }
            i10++;
        }
        if (jMin != Long.MAX_VALUE) {
            this.f55902b = jMin;
            return jMin;
        }
        if (jMin2 == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        long j10 = this.f55902b;
        return j10 != -9223372036854775807L ? j10 : jMin2;
    }

    @Override // com.google.android.gms.internal.ads.f06
    public final long zzc() {
        int i10 = 0;
        long jMin = Long.MAX_VALUE;
        while (true) {
            m94 m94Var = this.f55901a;
            if (i10 >= m94Var.size()) {
                break;
            }
            long jZzc = ((qx5) m94Var.get(i10)).zzc();
            if (jZzc != Long.MIN_VALUE) {
                jMin = Math.min(jMin, jZzc);
            }
            i10++;
        }
        if (jMin == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return jMin;
    }
}
