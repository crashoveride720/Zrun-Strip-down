package p640tb;

import id.InterfaceC14603q;
import p438kd.C15322s;
import p438kd.InterfaceC15294b;
import p456ld.C15678a;
import p456ld.C15703m0;
import p456ld.C15710s;
import p603rc.C18081q0;
import p614rp.C18246q0;

/* JADX INFO: renamed from: tb.l */
/* JADX INFO: loaded from: classes3.dex */
public class C18805l implements InterfaceC18855v1 {

    /* JADX INFO: renamed from: a */
    public final C15322s f95520a;

    /* JADX INFO: renamed from: b */
    public final long f95521b;

    /* JADX INFO: renamed from: c */
    public final long f95522c;

    /* JADX INFO: renamed from: d */
    public final long f95523d;

    /* JADX INFO: renamed from: e */
    public final long f95524e;

    /* JADX INFO: renamed from: f */
    public final int f95525f;

    /* JADX INFO: renamed from: g */
    public final boolean f95526g;

    /* JADX INFO: renamed from: h */
    public final long f95527h;

    /* JADX INFO: renamed from: i */
    public final boolean f95528i;

    /* JADX INFO: renamed from: j */
    public int f95529j;

    /* JADX INFO: renamed from: k */
    public boolean f95530k;

    public C18805l(C15322s c15322s, int i10, int i11, int i12, int i13, int i14, boolean z10, int i15, boolean z11) {
        m91326j(i12, 0, "bufferForPlaybackMs", "0");
        m91326j(i13, 0, "bufferForPlaybackAfterRebufferMs", "0");
        m91326j(i10, i12, "minBufferMs", "bufferForPlaybackMs");
        m91326j(i10, i13, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        m91326j(i11, i10, "maxBufferMs", "minBufferMs");
        m91326j(i15, 0, "backBufferDurationMs", "0");
        this.f95520a = c15322s;
        this.f95521b = C15703m0.m80659v0(i10);
        this.f95522c = C15703m0.m80659v0(i11);
        this.f95523d = C15703m0.m80659v0(i12);
        this.f95524e = C15703m0.m80659v0(i13);
        this.f95525f = i14;
        this.f95529j = i14 == -1 ? 13107200 : i14;
        this.f95526g = z10;
        this.f95527h = C15703m0.m80659v0(i15);
        this.f95528i = z11;
    }

    /* JADX INFO: renamed from: j */
    public static void m91326j(int i10, int i11, String str, String str2) {
        boolean z10 = i10 >= i11;
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 21 + String.valueOf(str2).length());
        sb2.append(str);
        sb2.append(" cannot be less than ");
        sb2.append(str2);
        C15678a.m80390b(z10, sb2.toString());
    }

    /* JADX INFO: renamed from: l */
    public static int m91327l(int i10) {
        switch (i10) {
            case -2:
                return 0;
            case -1:
            default:
                C18246q0.m88765a();
                return 0;
            case 0:
                return 144310272;
            case 1:
                return 13107200;
            case 2:
                return 131072000;
            case 3:
            case 4:
            case 5:
            case 6:
                return 131072;
        }
    }

    @Override // p640tb.InterfaceC18855v1
    /* JADX INFO: renamed from: a */
    public boolean mo91328a() {
        return this.f95528i;
    }

    @Override // p640tb.InterfaceC18855v1
    /* JADX INFO: renamed from: b */
    public long mo91329b() {
        return this.f95527h;
    }

    @Override // p640tb.InterfaceC18855v1
    /* JADX INFO: renamed from: c */
    public void mo91330c() {
        m91338m(false);
    }

    @Override // p640tb.InterfaceC18855v1
    /* JADX INFO: renamed from: d */
    public boolean mo91331d(long j10, float f10, boolean z10, long j11) {
        long jM80615Z = C15703m0.m80615Z(j10, f10);
        long jMin = z10 ? this.f95524e : this.f95523d;
        if (j11 != -9223372036854775807L) {
            jMin = Math.min(j11 / 2, jMin);
        }
        if (jMin <= 0 || jM80615Z >= jMin) {
            return true;
        }
        return !this.f95526g && this.f95520a.m79237f() >= this.f95529j;
    }

    @Override // p640tb.InterfaceC18855v1
    /* JADX INFO: renamed from: e */
    public InterfaceC15294b mo91332e() {
        return this.f95520a;
    }

    @Override // p640tb.InterfaceC18855v1
    /* JADX INFO: renamed from: f */
    public void mo91333f() {
        m91338m(true);
    }

    @Override // p640tb.InterfaceC18855v1
    /* JADX INFO: renamed from: g */
    public void mo91334g() {
        m91338m(true);
    }

    @Override // p640tb.InterfaceC18855v1
    /* JADX INFO: renamed from: h */
    public boolean mo91335h(long j10, long j11, float f10) {
        boolean z10 = true;
        boolean z11 = this.f95520a.m79237f() >= this.f95529j;
        long jMin = this.f95521b;
        if (f10 > 1.0f) {
            jMin = Math.min(C15703m0.m80610U(jMin, f10), this.f95522c);
        }
        if (j11 < Math.max(jMin, 500000L)) {
            if (!this.f95526g && z11) {
                z10 = false;
            }
            this.f95530k = z10;
            if (!z10 && j11 < 500000) {
                C15710s.m80717i("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
            }
        } else if (j11 >= this.f95522c || z11) {
            this.f95530k = false;
        }
        return this.f95530k;
    }

    @Override // p640tb.InterfaceC18855v1
    /* JADX INFO: renamed from: i */
    public void mo91336i(InterfaceC18872z2[] interfaceC18872z2Arr, C18081q0 c18081q0, InterfaceC14603q[] interfaceC14603qArr) {
        int iM91337k = this.f95525f;
        if (iM91337k == -1) {
            iM91337k = m91337k(interfaceC18872z2Arr, interfaceC14603qArr);
        }
        this.f95529j = iM91337k;
        this.f95520a.m79239h(iM91337k);
    }

    /* JADX INFO: renamed from: k */
    public int m91337k(InterfaceC18872z2[] interfaceC18872z2Arr, InterfaceC14603q[] interfaceC14603qArr) {
        int iM91327l = 0;
        for (int i10 = 0; i10 < interfaceC18872z2Arr.length; i10++) {
            if (interfaceC14603qArr[i10] != null) {
                iM91327l += m91327l(interfaceC18872z2Arr[i10].mo90930f());
            }
        }
        return Math.max(13107200, iM91327l);
    }

    /* JADX INFO: renamed from: m */
    public final void m91338m(boolean z10) {
        int i10 = this.f95525f;
        if (i10 == -1) {
            i10 = 13107200;
        }
        this.f95529j = i10;
        this.f95530k = false;
        if (z10) {
            this.f95520a.m79238g();
        }
    }

    public C18805l() {
        this(new C15322s(true, 65536), 50000, 50000, 2500, 5000, -1, false, 0, false);
    }
}
