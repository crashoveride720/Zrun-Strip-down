package p745y2;

import p567q2.C17559f0;
import p631t2.C18643w0;
import p631t2.InterfaceC18614i;

/* JADX INFO: renamed from: y2.d4 */
/* JADX INFO: loaded from: classes.dex */
public final class C20403d4 implements InterfaceC20527z2 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC18614i f100623a;

    /* JADX INFO: renamed from: b */
    public boolean f100624b;

    /* JADX INFO: renamed from: c */
    public long f100625c;

    /* JADX INFO: renamed from: d */
    public long f100626d;

    /* JADX INFO: renamed from: e */
    public C17559f0 f100627e = C17559f0.f89441d;

    public C20403d4(InterfaceC18614i interfaceC18614i) {
        this.f100623a = interfaceC18614i;
    }

    @Override // p745y2.InterfaceC20527z2
    /* JADX INFO: renamed from: B */
    public void mo620B(C17559f0 c17559f0) {
        if (this.f100624b) {
            m96386a(mo649u());
        }
        this.f100627e = c17559f0;
    }

    /* JADX INFO: renamed from: a */
    public void m96386a(long j10) {
        this.f100625c = j10;
        if (this.f100624b) {
            this.f100626d = this.f100623a.mo90077a();
        }
    }

    /* JADX INFO: renamed from: b */
    public void m96387b() {
        if (this.f100624b) {
            return;
        }
        this.f100626d = this.f100623a.mo90077a();
        this.f100624b = true;
    }

    /* JADX INFO: renamed from: c */
    public void m96388c() {
        if (this.f100624b) {
            m96386a(mo649u());
            this.f100624b = false;
        }
    }

    @Override // p745y2.InterfaceC20527z2
    /* JADX INFO: renamed from: e */
    public C17559f0 mo634e() {
        return this.f100627e;
    }

    @Override // p745y2.InterfaceC20527z2
    /* JADX INFO: renamed from: u */
    public long mo649u() {
        long j10 = this.f100625c;
        if (!this.f100624b) {
            return j10;
        }
        long jMo90077a = this.f100623a.mo90077a() - this.f100626d;
        C17559f0 c17559f0 = this.f100627e;
        return j10 + (c17559f0.f89444a == 1.0f ? C18643w0.m90371K0(jMo90077a) : c17559f0.m85650a(jMo90077a));
    }
}
