package p321f3;

import android.net.Uri;
import androidx.media3.common.C1072a;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import p359h3.InterfaceC14142y;
import p518og.C16844h;
import p518og.C16853q;
import p518og.InterfaceC16843g;
import p518og.InterfaceFutureC16850n;
import p567q2.C17571l0;
import p692w2.C19652f;
import p745y2.C20397c4;
import p745y2.C20507v2;
import p745y2.C20522y2;

/* JADX INFO: renamed from: f3.t */
/* JADX INFO: loaded from: classes.dex */
public final class C13548t implements InterfaceC13502b0 {

    /* JADX INFO: renamed from: a */
    public final Uri f75797a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC13546s f75798b;

    /* JADX INFO: renamed from: c */
    public final C13527j1 f75799c;

    /* JADX INFO: renamed from: d */
    public final byte[] f75800d;

    /* JADX INFO: renamed from: e */
    public final AtomicBoolean f75801e;

    /* JADX INFO: renamed from: f */
    public final AtomicReference<Throwable> f75802f;

    /* JADX INFO: renamed from: g */
    public final ArrayList<b> f75803g;

    /* JADX INFO: renamed from: h */
    public InterfaceFutureC16850n<?> f75804h;

    /* JADX INFO: renamed from: f3.t$a */
    public class a implements InterfaceC16843g<Object> {
        public a() {
        }

        @Override // p518og.InterfaceC16843g
        /* JADX INFO: renamed from: a */
        public void mo72458a(Throwable th2) {
            C13548t.this.f75802f.set(th2);
        }

        @Override // p518og.InterfaceC16843g
        public void onSuccess(Object obj) {
            C13548t.this.f75801e.set(true);
        }
    }

    /* JADX INFO: renamed from: f3.t$b */
    public final class b implements InterfaceC13561z0 {

        /* JADX INFO: renamed from: a */
        public int f75806a = 0;

        public b() {
        }

        /* JADX INFO: renamed from: a */
        public void m72459a() {
            if (this.f75806a == 2) {
                this.f75806a = 1;
            }
        }

        @Override // p321f3.InterfaceC13561z0
        /* JADX INFO: renamed from: c */
        public boolean mo72311c() {
            return C13548t.this.f75801e.get();
        }

        @Override // p321f3.InterfaceC13561z0
        /* JADX INFO: renamed from: d */
        public void mo72312d() throws IOException {
            Throwable th2 = (Throwable) C13548t.this.f75802f.get();
            if (th2 != null) {
                throw new IOException(th2);
            }
        }

        @Override // p321f3.InterfaceC13561z0
        /* JADX INFO: renamed from: e */
        public int mo72313e(long j10) {
            return 0;
        }

        @Override // p321f3.InterfaceC13561z0
        /* JADX INFO: renamed from: f */
        public int mo72314f(C20507v2 c20507v2, C19652f c19652f, int i10) {
            int i11 = this.f75806a;
            if (i11 == 2) {
                c19652f.m94041e(4);
                return -4;
            }
            if ((i10 & 2) != 0 || i11 == 0) {
                c20507v2.f101089b = C13548t.this.f75799c.m72396b(0).m85769a(0);
                this.f75806a = 1;
                return -5;
            }
            if (!C13548t.this.f75801e.get()) {
                return -3;
            }
            int length = C13548t.this.f75800d.length;
            c19652f.m94041e(1);
            c19652f.f98247f = 0L;
            if ((i10 & 4) == 0) {
                c19652f.m94057t(length);
                c19652f.f98245d.put(C13548t.this.f75800d, 0, length);
            }
            if ((i10 & 1) == 0) {
                this.f75806a = 2;
            }
            return -4;
        }
    }

    public C13548t(Uri uri, String str, InterfaceC13546s interfaceC13546s) {
        this.f75797a = uri;
        C1072a c1072aM5454P = new C1072a.b().m5489y0(str).m5454P();
        this.f75798b = interfaceC13546s;
        this.f75799c = new C13527j1(new C17571l0(c1072aM5454P));
        this.f75800d = uri.toString().getBytes(StandardCharsets.UTF_8);
        this.f75801e = new AtomicBoolean();
        this.f75802f = new AtomicReference<>();
        this.f75803g = new ArrayList<>();
    }

    @Override // p321f3.InterfaceC13502b0, p321f3.InterfaceC13500a1
    /* JADX INFO: renamed from: a */
    public long mo72251a() {
        return this.f75801e.get() ? Long.MIN_VALUE : 0L;
    }

    @Override // p321f3.InterfaceC13502b0, p321f3.InterfaceC13500a1
    /* JADX INFO: renamed from: b */
    public boolean mo72252b() {
        return !this.f75801e.get();
    }

    @Override // p321f3.InterfaceC13502b0, p321f3.InterfaceC13500a1
    /* JADX INFO: renamed from: c */
    public long mo72253c() {
        return this.f75801e.get() ? Long.MIN_VALUE : 0L;
    }

    @Override // p321f3.InterfaceC13502b0, p321f3.InterfaceC13500a1
    /* JADX INFO: renamed from: d */
    public void mo72254d(long j10) {
    }

    @Override // p321f3.InterfaceC13502b0
    /* JADX INFO: renamed from: e */
    public long mo72257e(long j10) {
        for (int i10 = 0; i10 < this.f75803g.size(); i10++) {
            this.f75803g.get(i10).m72459a();
        }
        return j10;
    }

    @Override // p321f3.InterfaceC13502b0, p321f3.InterfaceC13500a1
    /* JADX INFO: renamed from: f */
    public boolean mo72255f(C20522y2 c20522y2) {
        return !this.f75801e.get();
    }

    @Override // p321f3.InterfaceC13502b0
    /* JADX INFO: renamed from: g */
    public long mo72258g() {
        return -9223372036854775807L;
    }

    @Override // p321f3.InterfaceC13502b0
    /* JADX INFO: renamed from: i */
    public void mo72259i() {
    }

    @Override // p321f3.InterfaceC13502b0
    /* JADX INFO: renamed from: k */
    public C13527j1 mo72260k() {
        return this.f75799c;
    }

    @Override // p321f3.InterfaceC13502b0
    /* JADX INFO: renamed from: m */
    public void mo72261m(long j10, boolean z10) {
    }

    @Override // p321f3.InterfaceC13502b0
    /* JADX INFO: renamed from: o */
    public long mo72262o(long j10, C20397c4 c20397c4) {
        return j10;
    }

    @Override // p321f3.InterfaceC13502b0
    /* JADX INFO: renamed from: p */
    public long mo72263p(InterfaceC14142y[] interfaceC14142yArr, boolean[] zArr, InterfaceC13561z0[] interfaceC13561z0Arr, boolean[] zArr2, long j10) {
        for (int i10 = 0; i10 < interfaceC14142yArr.length; i10++) {
            InterfaceC13561z0 interfaceC13561z0 = interfaceC13561z0Arr[i10];
            if (interfaceC13561z0 != null && (interfaceC14142yArr[i10] == null || !zArr[i10])) {
                this.f75803g.remove(interfaceC13561z0);
                interfaceC13561z0Arr[i10] = null;
            }
            if (interfaceC13561z0Arr[i10] == null && interfaceC14142yArr[i10] != null) {
                b bVar = new b();
                this.f75803g.add(bVar);
                interfaceC13561z0Arr[i10] = bVar;
                zArr2[i10] = true;
            }
        }
        return j10;
    }

    /* JADX INFO: renamed from: q */
    public void m72457q() {
        InterfaceFutureC16850n<?> interfaceFutureC16850n = this.f75804h;
        if (interfaceFutureC16850n != null) {
            interfaceFutureC16850n.cancel(false);
        }
    }

    @Override // p321f3.InterfaceC13502b0
    /* JADX INFO: renamed from: v */
    public void mo72264v(InterfaceC13502b0.a aVar, long j10) {
        aVar.mo72265h(this);
        InterfaceFutureC16850n<?> interfaceFutureC16850nM72452a = this.f75798b.m72452a(new InterfaceC13546s.a(this.f75797a));
        this.f75804h = interfaceFutureC16850nM72452a;
        C16844h.m84192a(interfaceFutureC16850nM72452a, new a(), C16853q.m84205a());
    }
}
