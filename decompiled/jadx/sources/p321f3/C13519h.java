package p321f3;

import java.util.List;
import kg.AbstractC15407z;
import p631t2.C18598a;
import p745y2.C20522y2;

/* JADX INFO: renamed from: f3.h */
/* JADX INFO: loaded from: classes.dex */
public final class C13519h implements InterfaceC13500a1 {

    /* JADX INFO: renamed from: a */
    public final AbstractC15407z<a> f75703a;

    /* JADX INFO: renamed from: b */
    public long f75704b;

    /* JADX INFO: renamed from: f3.h$a */
    public static final class a implements InterfaceC13500a1 {

        /* JADX INFO: renamed from: a */
        public final InterfaceC13500a1 f75705a;

        /* JADX INFO: renamed from: b */
        public final AbstractC15407z<Integer> f75706b;

        public a(InterfaceC13500a1 interfaceC13500a1, List<Integer> list) {
            this.f75705a = interfaceC13500a1;
            this.f75706b = AbstractC15407z.m79735w(list);
        }

        @Override // p321f3.InterfaceC13500a1
        /* JADX INFO: renamed from: a */
        public long mo72251a() {
            return this.f75705a.mo72251a();
        }

        @Override // p321f3.InterfaceC13500a1
        /* JADX INFO: renamed from: b */
        public boolean mo72252b() {
            return this.f75705a.mo72252b();
        }

        @Override // p321f3.InterfaceC13500a1
        /* JADX INFO: renamed from: c */
        public long mo72253c() {
            return this.f75705a.mo72253c();
        }

        @Override // p321f3.InterfaceC13500a1
        /* JADX INFO: renamed from: d */
        public void mo72254d(long j10) {
            this.f75705a.mo72254d(j10);
        }

        @Override // p321f3.InterfaceC13500a1
        /* JADX INFO: renamed from: f */
        public boolean mo72255f(C20522y2 c20522y2) {
            return this.f75705a.mo72255f(c20522y2);
        }

        /* JADX INFO: renamed from: h */
        public AbstractC15407z<Integer> m72373h() {
            return this.f75706b;
        }
    }

    public C13519h(List<? extends InterfaceC13500a1> list, List<List<Integer>> list2) {
        AbstractC15407z.a aVarM79731s = AbstractC15407z.m79731s();
        C18598a.m90012a(list.size() == list2.size());
        for (int i10 = 0; i10 < list.size(); i10++) {
            aVarM79731s.mo79454a(new a(list.get(i10), list2.get(i10)));
        }
        this.f75703a = aVarM79731s.m79747m();
        this.f75704b = -9223372036854775807L;
    }

    @Override // p321f3.InterfaceC13500a1
    /* JADX INFO: renamed from: a */
    public long mo72251a() {
        long jMin = Long.MAX_VALUE;
        for (int i10 = 0; i10 < this.f75703a.size(); i10++) {
            long jMo72251a = this.f75703a.get(i10).mo72251a();
            if (jMo72251a != Long.MIN_VALUE) {
                jMin = Math.min(jMin, jMo72251a);
            }
        }
        if (jMin == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return jMin;
    }

    @Override // p321f3.InterfaceC13500a1
    /* JADX INFO: renamed from: b */
    public boolean mo72252b() {
        for (int i10 = 0; i10 < this.f75703a.size(); i10++) {
            if (this.f75703a.get(i10).mo72252b()) {
                return true;
            }
        }
        return false;
    }

    @Override // p321f3.InterfaceC13500a1
    /* JADX INFO: renamed from: c */
    public long mo72253c() {
        long jMin = Long.MAX_VALUE;
        long jMin2 = Long.MAX_VALUE;
        for (int i10 = 0; i10 < this.f75703a.size(); i10++) {
            a aVar = this.f75703a.get(i10);
            long jMo72253c = aVar.mo72253c();
            if ((aVar.m72373h().contains(1) || aVar.m72373h().contains(2) || aVar.m72373h().contains(4)) && jMo72253c != Long.MIN_VALUE) {
                jMin = Math.min(jMin, jMo72253c);
            }
            if (jMo72253c != Long.MIN_VALUE) {
                jMin2 = Math.min(jMin2, jMo72253c);
            }
        }
        if (jMin != Long.MAX_VALUE) {
            this.f75704b = jMin;
            return jMin;
        }
        if (jMin2 == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        long j10 = this.f75704b;
        return j10 != -9223372036854775807L ? j10 : jMin2;
    }

    @Override // p321f3.InterfaceC13500a1
    /* JADX INFO: renamed from: d */
    public void mo72254d(long j10) {
        for (int i10 = 0; i10 < this.f75703a.size(); i10++) {
            this.f75703a.get(i10).mo72254d(j10);
        }
    }

    @Override // p321f3.InterfaceC13500a1
    /* JADX INFO: renamed from: f */
    public boolean mo72255f(C20522y2 c20522y2) {
        boolean zMo72255f;
        boolean z10 = false;
        do {
            long jMo72251a = mo72251a();
            if (jMo72251a == Long.MIN_VALUE) {
                return z10;
            }
            zMo72255f = false;
            for (int i10 = 0; i10 < this.f75703a.size(); i10++) {
                long jMo72251a2 = this.f75703a.get(i10).mo72251a();
                boolean z11 = jMo72251a2 != Long.MIN_VALUE && jMo72251a2 <= c20522y2.f101118a;
                if (jMo72251a2 == jMo72251a || z11) {
                    zMo72255f |= this.f75703a.get(i10).mo72255f(c20522y2);
                }
            }
            z10 |= zMo72255f;
        } while (zMo72255f);
        return z10;
    }
}
