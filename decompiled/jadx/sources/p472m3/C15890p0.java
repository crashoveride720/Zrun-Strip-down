package p472m3;

import java.io.IOException;
import p631t2.C18598a;

/* JADX INFO: renamed from: m3.p0 */
/* JADX INFO: loaded from: classes.dex */
public final class C15890p0 {

    /* JADX INFO: renamed from: a */
    public final byte[] f84322a = new byte[10];

    /* JADX INFO: renamed from: b */
    public boolean f84323b;

    /* JADX INFO: renamed from: c */
    public int f84324c;

    /* JADX INFO: renamed from: d */
    public long f84325d;

    /* JADX INFO: renamed from: e */
    public int f84326e;

    /* JADX INFO: renamed from: f */
    public int f84327f;

    /* JADX INFO: renamed from: g */
    public int f84328g;

    /* JADX INFO: renamed from: a */
    public void m81270a(InterfaceC15888o0 interfaceC15888o0, InterfaceC15888o0.a aVar) {
        if (this.f84324c > 0) {
            interfaceC15888o0.mo72593b(this.f84325d, this.f84326e, this.f84327f, this.f84328g, aVar);
            this.f84324c = 0;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m81271b() {
        this.f84323b = false;
        this.f84324c = 0;
    }

    /* JADX INFO: renamed from: c */
    public void m81272c(InterfaceC15888o0 interfaceC15888o0, long j10, int i10, int i11, int i12, InterfaceC15888o0.a aVar) {
        C18598a.m90019h(this.f84328g <= i11 + i12, "TrueHD chunk samples must be contiguous in the sample queue.");
        if (this.f84323b) {
            int i13 = this.f84324c;
            int i14 = i13 + 1;
            this.f84324c = i14;
            if (i13 == 0) {
                this.f84325d = j10;
                this.f84326e = i10;
                this.f84327f = 0;
            }
            this.f84327f += i11;
            this.f84328g = i12;
            if (i14 >= 16) {
                m81270a(interfaceC15888o0, aVar);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public void m81273d(InterfaceC15891q interfaceC15891q) throws IOException {
        if (this.f84323b) {
            return;
        }
        interfaceC15891q.mo81226k(this.f84322a, 0, 10);
        interfaceC15891q.mo81219d();
        if (C15861b.m81115j(this.f84322a) == 0) {
            return;
        }
        this.f84323b = true;
    }
}
