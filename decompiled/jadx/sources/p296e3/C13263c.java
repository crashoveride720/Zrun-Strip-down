package p296e3;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.media3.common.C1072a;
import com.umeng.analytics.pro.C11759a0;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import p321f3.InterfaceC13505c0;
import p567q2.C17593z;
import p631t2.C18598a;
import p631t2.C18643w0;
import p672v3.C19204b;
import p672v3.InterfaceC19203a;
import p745y2.AbstractC20428i;
import p745y2.C20507v2;
import p745y2.InterfaceC20518x3;

/* JADX INFO: renamed from: e3.c */
/* JADX INFO: loaded from: classes.dex */
public final class C13263c extends AbstractC20428i implements Handler.Callback {

    /* JADX INFO: renamed from: A */
    public long f74712A;

    /* JADX INFO: renamed from: B */
    public C17593z f74713B;

    /* JADX INFO: renamed from: C */
    public long f74714C;

    /* JADX INFO: renamed from: s */
    public final InterfaceC13261a f74715s;

    /* JADX INFO: renamed from: t */
    public final InterfaceC13262b f74716t;

    /* JADX INFO: renamed from: u */
    public final Handler f74717u;

    /* JADX INFO: renamed from: v */
    public final C19204b f74718v;

    /* JADX INFO: renamed from: w */
    public final boolean f74719w;

    /* JADX INFO: renamed from: x */
    public InterfaceC19203a f74720x;

    /* JADX INFO: renamed from: y */
    public boolean f74721y;

    /* JADX INFO: renamed from: z */
    public boolean f74722z;

    public C13263c(InterfaceC13262b interfaceC13262b, Looper looper, InterfaceC13261a interfaceC13261a, boolean z10) {
        super(5);
        this.f74716t = (InterfaceC13262b) C18598a.m90016e(interfaceC13262b);
        this.f74717u = looper == null ? null : C18643w0.m90456x(looper, this);
        this.f74715s = (InterfaceC13261a) C18598a.m90016e(interfaceC13261a);
        this.f74719w = z10;
        this.f74718v = new C19204b();
        this.f74714C = -9223372036854775807L;
    }

    @Override // p745y2.InterfaceC20513w3
    /* JADX INFO: renamed from: a */
    public boolean mo629a() {
        return this.f74722z;
    }

    @Override // p745y2.InterfaceC20518x3
    /* JADX INFO: renamed from: b */
    public int mo9055b(C1072a c1072a) {
        if (this.f74715s.mo71394b(c1072a)) {
            return InterfaceC20518x3.m96837o(c1072a.f4688P == 0 ? 4 : 2);
        }
        return InterfaceC20518x3.m96837o(0);
    }

    @Override // p745y2.InterfaceC20513w3
    /* JADX INFO: renamed from: c */
    public boolean mo631c() {
        return true;
    }

    @Override // p745y2.AbstractC20428i
    /* JADX INFO: renamed from: d0 */
    public void mo633d0() {
        this.f74713B = null;
        this.f74720x = null;
        this.f74714C = -9223372036854775807L;
    }

    @Override // p745y2.AbstractC20428i
    /* JADX INFO: renamed from: g0 */
    public void mo636g0(long j10, boolean z10) {
        this.f74713B = null;
        this.f74721y = false;
        this.f74722z = false;
    }

    @Override // p745y2.InterfaceC20513w3, p745y2.InterfaceC20518x3
    public String getName() {
        return "MetadataRenderer";
    }

    @Override // p745y2.InterfaceC20513w3
    /* JADX INFO: renamed from: h */
    public void mo9056h(long j10, long j11) {
        boolean zM71400v0 = true;
        while (zM71400v0) {
            m71401w0();
            zM71400v0 = m71400v0(j10);
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what == 1) {
            m71399u0((C17593z) message.obj);
            return true;
        }
        C11759a0.m64510a();
        return false;
    }

    @Override // p745y2.AbstractC20428i
    /* JADX INFO: renamed from: m0 */
    public void mo9057m0(C1072a[] c1072aArr, long j10, long j11, InterfaceC13505c0.b bVar) {
        this.f74720x = this.f74715s.mo71393a(c1072aArr[0]);
        C17593z c17593z = this.f74713B;
        if (c17593z != null) {
            this.f74713B = c17593z.m85985c((c17593z.f89977b + this.f74714C) - j11);
        }
        this.f74714C = j11;
    }

    /* JADX INFO: renamed from: r0 */
    public final void m71396r0(C17593z c17593z, List<C17593z.a> list) {
        for (int i10 = 0; i10 < c17593z.m85987e(); i10++) {
            C1072a wrappedMetadataFormat = c17593z.m85986d(i10).getWrappedMetadataFormat();
            if (wrappedMetadataFormat == null || !this.f74715s.mo71394b(wrappedMetadataFormat)) {
                list.add(c17593z.m85986d(i10));
            } else {
                InterfaceC19203a interfaceC19203aMo71393a = this.f74715s.mo71393a(wrappedMetadataFormat);
                byte[] bArr = (byte[]) C18598a.m90016e(c17593z.m85986d(i10).getWrappedMetadataBytes());
                this.f74718v.mo9047f();
                this.f74718v.m94057t(bArr.length);
                ((ByteBuffer) C18643w0.m90423h(this.f74718v.f98245d)).put(bArr);
                this.f74718v.m94058u();
                C17593z c17593zMo92739a = interfaceC19203aMo71393a.mo92739a(this.f74718v);
                if (c17593zMo92739a != null) {
                    m71396r0(c17593zMo92739a, list);
                }
            }
        }
    }

    /* JADX INFO: renamed from: s0 */
    public final long m71397s0(long j10) {
        C18598a.m90018g(j10 != -9223372036854775807L);
        C18598a.m90018g(this.f74714C != -9223372036854775807L);
        return j10 - this.f74714C;
    }

    /* JADX INFO: renamed from: t0 */
    public final void m71398t0(C17593z c17593z) {
        Handler handler = this.f74717u;
        if (handler != null) {
            handler.obtainMessage(1, c17593z).sendToTarget();
        } else {
            m71399u0(c17593z);
        }
    }

    /* JADX INFO: renamed from: u0 */
    public final void m71399u0(C17593z c17593z) {
        this.f74716t.mo71395z(c17593z);
    }

    /* JADX INFO: renamed from: v0 */
    public final boolean m71400v0(long j10) {
        boolean z10;
        C17593z c17593z = this.f74713B;
        if (c17593z == null || (!this.f74719w && c17593z.f89977b > m71397s0(j10))) {
            z10 = false;
        } else {
            m71398t0(this.f74713B);
            this.f74713B = null;
            z10 = true;
        }
        if (this.f74721y && this.f74713B == null) {
            this.f74722z = true;
        }
        return z10;
    }

    /* JADX INFO: renamed from: w0 */
    public final void m71401w0() {
        if (this.f74721y || this.f74713B != null) {
            return;
        }
        this.f74718v.mo9047f();
        C20507v2 c20507v2M96425V = m96425V();
        int iM96440o0 = m96440o0(c20507v2M96425V, this.f74718v, 0);
        if (iM96440o0 != -4) {
            if (iM96440o0 == -5) {
                this.f74712A = ((C1072a) C18598a.m90016e(c20507v2M96425V.f101089b)).f4709t;
                return;
            }
            return;
        }
        if (this.f74718v.m94044l()) {
            this.f74721y = true;
            return;
        }
        if (this.f74718v.f98247f >= m96427X()) {
            C19204b c19204b = this.f74718v;
            c19204b.f97108j = this.f74712A;
            c19204b.m94058u();
            C17593z c17593zMo92739a = ((InterfaceC19203a) C18643w0.m90423h(this.f74720x)).mo92739a(this.f74718v);
            if (c17593zMo92739a != null) {
                ArrayList arrayList = new ArrayList(c17593zMo92739a.m85987e());
                m71396r0(c17593zMo92739a, arrayList);
                if (arrayList.isEmpty()) {
                    return;
                }
                this.f74713B = new C17593z(m71397s0(this.f74718v.f98247f), arrayList);
            }
        }
    }

    public C13263c(InterfaceC13262b interfaceC13262b, Looper looper, InterfaceC13261a interfaceC13261a) {
        this(interfaceC13262b, looper, interfaceC13261a, false);
    }

    public C13263c(InterfaceC13262b interfaceC13262b, Looper looper) {
        this(interfaceC13262b, looper, InterfaceC13261a.f74711a);
    }
}
