package p619s3;

import androidx.media3.common.C1072a;
import java.util.Collections;
import p472m3.C15859a;
import p472m3.InterfaceC15888o0;
import p567q2.C17555d0;
import p631t2.C18615i0;

/* JADX INFO: renamed from: s3.a */
/* JADX INFO: loaded from: classes.dex */
public final class C18348a extends AbstractC18352e {

    /* JADX INFO: renamed from: e */
    public static final int[] f93673e = {5512, 11025, 22050, 44100};

    /* JADX INFO: renamed from: b */
    public boolean f93674b;

    /* JADX INFO: renamed from: c */
    public boolean f93675c;

    /* JADX INFO: renamed from: d */
    public int f93676d;

    public C18348a(InterfaceC15888o0 interfaceC15888o0) {
        super(interfaceC15888o0);
    }

    @Override // p619s3.AbstractC18352e
    /* JADX INFO: renamed from: b */
    public boolean mo89038b(C18615i0 c18615i0) throws AbstractC18352e.a {
        if (this.f93674b) {
            c18615i0.m90114b0(1);
        } else {
            int iM90096L = c18615i0.m90096L();
            int i10 = (iM90096L >> 4) & 15;
            this.f93676d = i10;
            if (i10 == 2) {
                this.f93697a.mo72592a(new C1072a.b().m5461W("video/x-flv").m5489y0("audio/mpeg").m5458T(1).m5490z0(f93673e[(iM90096L >> 2) & 3]).m5454P());
                this.f93675c = true;
            } else if (i10 == 7 || i10 == 8) {
                this.f93697a.mo72592a(new C1072a.b().m5461W("video/x-flv").m5489y0(i10 == 7 ? "audio/g711-alaw" : "audio/g711-mlaw").m5458T(1).m5490z0(8000).m5454P());
                this.f93675c = true;
            } else if (i10 != 10) {
                throw new AbstractC18352e.a("Audio format not supported: " + this.f93676d);
            }
            this.f93674b = true;
        }
        return true;
    }

    @Override // p619s3.AbstractC18352e
    /* JADX INFO: renamed from: c */
    public boolean mo89039c(C18615i0 c18615i0, long j10) throws C17555d0 {
        if (this.f93676d == 2) {
            int iM90111a = c18615i0.m90111a();
            this.f93697a.m81268f(c18615i0, iM90111a);
            this.f93697a.mo72593b(j10, 1, iM90111a, 0, null);
            return true;
        }
        int iM90096L = c18615i0.m90096L();
        if (iM90096L != 0 || this.f93675c) {
            if (this.f93676d == 10 && iM90096L != 1) {
                return false;
            }
            int iM90111a2 = c18615i0.m90111a();
            this.f93697a.m81268f(c18615i0, iM90111a2);
            this.f93697a.mo72593b(j10, 1, iM90111a2, 0, null);
            return true;
        }
        int iM90111a3 = c18615i0.m90111a();
        byte[] bArr = new byte[iM90111a3];
        c18615i0.m90128q(bArr, 0, iM90111a3);
        C15859a.b bVarM81104e = C15859a.m81104e(bArr);
        this.f93697a.mo72592a(new C1072a.b().m5461W("video/x-flv").m5489y0("audio/mp4a-latm").m5459U(bVarM81104e.f84140c).m5458T(bVarM81104e.f84139b).m5490z0(bVarM81104e.f84138a).m5475k0(Collections.singletonList(bArr)).m5454P());
        this.f93675c = true;
        return false;
    }
}
