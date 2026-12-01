package p720x4;

import android.util.SparseLongArray;
import p567q2.C17559f0;
import p631t2.C18643w0;
import p745y2.InterfaceC20527z2;

/* JADX INFO: renamed from: x4.d3 */
/* JADX INFO: loaded from: classes.dex */
public final class C19956d3 implements InterfaceC20527z2 {

    /* JADX INFO: renamed from: a */
    public final SparseLongArray f99004a = new SparseLongArray();

    /* JADX INFO: renamed from: b */
    public long f99005b;

    @Override // p745y2.InterfaceC20527z2
    /* JADX INFO: renamed from: B */
    public void mo620B(C17559f0 c17559f0) {
    }

    /* JADX INFO: renamed from: a */
    public void m94720a(int i10, long j10) {
        long j11 = this.f99004a.get(i10, -9223372036854775807L);
        if (j11 == -9223372036854775807L || j10 > j11) {
            this.f99004a.put(i10, j10);
            if (j11 == -9223372036854775807L || j11 == this.f99005b) {
                this.f99005b = C18643w0.m90367I0(this.f99004a);
            }
        }
    }

    @Override // p745y2.InterfaceC20527z2
    /* JADX INFO: renamed from: e */
    public C17559f0 mo634e() {
        return C17559f0.f89441d;
    }

    @Override // p745y2.InterfaceC20527z2
    /* JADX INFO: renamed from: u */
    public long mo649u() {
        return this.f99005b;
    }
}
