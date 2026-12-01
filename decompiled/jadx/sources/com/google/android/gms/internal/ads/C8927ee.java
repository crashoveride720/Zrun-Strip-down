package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.umeng.analytics.pro.C11807bt;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import p614rp.C18221f;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.ee */
/* JADX INFO: loaded from: classes4.dex */
public final class C8927ee implements InterfaceC9293o7 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC9293o7 f46907a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC9709zd f46908b;

    /* JADX INFO: renamed from: g */
    public InterfaceC8817be f46913g;

    /* JADX INFO: renamed from: h */
    public lv5 f46914h;

    /* JADX INFO: renamed from: i */
    public boolean f46915i;

    /* JADX INFO: renamed from: d */
    public int f46910d = 0;

    /* JADX INFO: renamed from: e */
    public int f46911e = 0;

    /* JADX INFO: renamed from: f */
    public byte[] f46912f = m93.f52495b;

    /* JADX INFO: renamed from: c */
    public final rq2 f46909c = new rq2();

    public C8927ee(InterfaceC9293o7 interfaceC9293o7, InterfaceC9709zd interfaceC9709zd) {
        this.f46907a = interfaceC9293o7;
        this.f46908b = interfaceC9709zd;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9293o7
    /* JADX INFO: renamed from: b */
    public final void mo47478b(lv5 lv5Var) {
        String str = lv5Var.f52281p;
        str.getClass();
        g64.m49630a(C9676yh.m58228f(str) == 3);
        if (!lv5Var.equals(this.f46914h)) {
            this.f46914h = lv5Var;
            InterfaceC9709zd interfaceC9709zd = this.f46908b;
            this.f46913g = interfaceC9709zd.mo56526b(lv5Var) ? interfaceC9709zd.mo56527c(lv5Var) : null;
        }
        InterfaceC8817be interfaceC8817be = this.f46913g;
        InterfaceC9293o7 interfaceC9293o7 = this.f46907a;
        if (interfaceC8817be == null) {
            interfaceC9293o7.mo47478b(lv5Var);
            return;
        }
        gt5 gt5VarM52485a = lv5Var.m52485a();
        gt5VarM52485a.m50022u0("application/x-media3-cues");
        gt5VarM52485a.m50014q0(str);
        gt5VarM52485a.m50032z0(Long.MAX_VALUE);
        gt5VarM52485a.m50009o(this.f46908b.mo56525a(lv5Var));
        interfaceC9293o7.mo47478b(gt5VarM52485a.m50013q());
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9293o7
    /* JADX INFO: renamed from: e */
    public final void mo47479e(final long j10, final int i10, int i11, int i12, C9218m7 c9218m7) {
        if (this.f46913g == null) {
            this.f46907a.mo47479e(j10, i10, i11, i12, c9218m7);
            return;
        }
        g64.m49631b(c9218m7 == null, "DRM on subtitles is not supported");
        int i13 = (this.f46911e - i12) - i11;
        try {
            this.f46913g.mo46929a(this.f46912f, i13, i11, C8779ae.m46203a(), new ev1() { // from class: com.google.android.gms.internal.ads.de
                @Override // com.google.android.gms.internal.ads.ev1
                /* JADX INFO: renamed from: a */
                public final /* synthetic */ void mo48188a(Object obj) {
                    this.f45907a.m48679i(j10, i10, (C9448sd) obj);
                }
            });
        } catch (RuntimeException e10) {
            if (!this.f46915i) {
                throw e10;
            }
            t82.m56036d("SubtitleTranscodingTO", "Parsing subtitles failed, ignoring sample.", e10);
        }
        int i14 = i13 + i11;
        this.f46910d = i14;
        if (i14 == this.f46911e) {
            this.f46910d = 0;
            this.f46911e = 0;
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9293o7
    /* JADX INFO: renamed from: f */
    public final void mo47480f(rq2 rq2Var, int i10, int i11) {
        if (this.f46913g == null) {
            this.f46907a.mo47480f(rq2Var, i10, i11);
            return;
        }
        m48680j(i10);
        rq2Var.m55243L(this.f46912f, this.f46911e, i10);
        this.f46911e += i10;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9293o7
    /* JADX INFO: renamed from: g */
    public final int mo47481g(ti5 ti5Var, int i10, boolean z10, int i11) throws IOException {
        if (this.f46913g == null) {
            return this.f46907a.mo47481g(ti5Var, i10, z10, 0);
        }
        m48680j(i10);
        int iMo46821U0 = ti5Var.mo46821U0(this.f46912f, this.f46911e, i10);
        if (iMo46821U0 != -1) {
            this.f46911e += iMo46821U0;
            return iMo46821U0;
        }
        if (z10) {
            return -1;
        }
        C18221f.m88573a();
        return 0;
    }

    /* JADX INFO: renamed from: h */
    public final void m48678h(boolean z10) {
        this.f46915i = true;
    }

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ void m48679i(long j10, int i10, C9448sd c9448sd) {
        this.f46914h.getClass();
        m94 m94Var = c9448sd.f56377a;
        long j11 = c9448sd.f56379c;
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(m94Var.size());
        Iterator<E> it = m94Var.iterator();
        while (it.hasNext()) {
            arrayList.add(((g81) it.next()).m49655b());
        }
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList(C11807bt.f67028aL, arrayList);
        bundle.putLong("d", j11);
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeBundle(bundle);
        byte[] bArrMarshall = parcelObtain.marshall();
        parcelObtain.recycle();
        rq2 rq2Var = this.f46909c;
        int length = bArrMarshall.length;
        rq2Var.m55232A(bArrMarshall, length);
        InterfaceC9293o7 interfaceC9293o7 = this.f46907a;
        interfaceC9293o7.mo49521a(rq2Var, length);
        long j12 = c9448sd.f56378b;
        lv5 lv5Var = this.f46914h;
        if (j12 == -9223372036854775807L) {
            g64.m49637h(lv5Var.f52286u == Long.MAX_VALUE);
        } else {
            long j13 = lv5Var.f52286u;
            j10 = j13 == Long.MAX_VALUE ? j10 + j12 : j12 + j13;
        }
        interfaceC9293o7.mo47479e(j10, i10 | 1, length, 0, null);
    }

    /* JADX INFO: renamed from: j */
    public final void m48680j(int i10) {
        int length = this.f46912f.length;
        int i11 = this.f46911e;
        if (length - i11 >= i10) {
            return;
        }
        int i12 = i11 - this.f46910d;
        int iMax = Math.max(i12 + i12, i10 + i12);
        byte[] bArr = this.f46912f;
        byte[] bArr2 = iMax <= bArr.length ? bArr : new byte[iMax];
        System.arraycopy(bArr, this.f46910d, bArr2, 0, i12);
        this.f46910d = 0;
        this.f46911e = i12;
        this.f46912f = bArr2;
    }
}
