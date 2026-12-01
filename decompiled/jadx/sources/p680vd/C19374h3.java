package p680vd;

import ae.C0186f;
import ae.C0195o;
import android.content.Context;
import android.os.RemoteException;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.ads.internal.client.zzfw;
import com.google.android.gms.ads.internal.client.zzr;
import com.google.android.gms.internal.ads.BinderC8984fx;
import com.google.android.gms.internal.ads.b40;
import com.google.android.gms.internal.ads.c60;
import com.google.android.gms.internal.ads.ig0;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import p515od.AbstractC16750d;
import p515od.C16756i;
import p515od.C16766s;
import p515od.C16768u;
import p515od.C16769v;
import p515od.C16772y;
import p515od.InterfaceC16763p;
import p559pd.InterfaceC17454d;
import p614rp.C18248r0;
import p658ue.BinderC19072b;
import p658ue.InterfaceC19071a;

/* JADX INFO: renamed from: vd.h3 */
/* JADX INFO: loaded from: classes3.dex */
public final class C19374h3 {

    /* JADX INFO: renamed from: a */
    public final ig0 f97802a;

    /* JADX INFO: renamed from: b */
    public final C19465w4 f97803b;

    /* JADX INFO: renamed from: c */
    public final AtomicBoolean f97804c;

    /* JADX INFO: renamed from: d */
    public final C16768u f97805d;

    /* JADX INFO: renamed from: e */
    public final C19472y f97806e;

    /* JADX INFO: renamed from: f */
    public InterfaceC19326a f97807f;

    /* JADX INFO: renamed from: g */
    public AbstractC16750d f97808g;

    /* JADX INFO: renamed from: h */
    public C16756i[] f97809h;

    /* JADX INFO: renamed from: i */
    public InterfaceC17454d f97810i;

    /* JADX INFO: renamed from: j */
    public InterfaceC19449u0 f97811j;

    /* JADX INFO: renamed from: k */
    public C16769v f97812k;

    /* JADX INFO: renamed from: l */
    public String f97813l;

    /* JADX INFO: renamed from: m */
    public final ViewGroup f97814m;

    /* JADX INFO: renamed from: n */
    public int f97815n;

    /* JADX INFO: renamed from: o */
    public boolean f97816o;

    /* JADX INFO: renamed from: p */
    public final AtomicLong f97817p;

    public C19374h3(ViewGroup viewGroup, AttributeSet attributeSet, boolean z10, C19465w4 c19465w4, InterfaceC19449u0 interfaceC19449u0, int i10) {
        zzr zzrVar;
        this.f97802a = new ig0();
        this.f97805d = new C16768u();
        this.f97806e = new C19362f3(this);
        this.f97817p = new AtomicLong();
        this.f97814m = viewGroup;
        this.f97803b = c19465w4;
        this.f97811j = null;
        this.f97804c = new AtomicBoolean(false);
        this.f97815n = i10;
        if (attributeSet != null) {
            Context context = viewGroup.getContext();
            try {
                C19339b5 c19339b5 = new C19339b5(context, attributeSet);
                this.f97809h = c19339b5.m93474a(z10);
                this.f97813l = c19339b5.m93475b();
                if (viewGroup.isInEditMode()) {
                    C0186f c0186fM93622a = C19466x.m93622a();
                    C16756i c16756i = this.f97809h[0];
                    int i11 = this.f97815n;
                    if (c16756i.equals(C16756i.f87016r)) {
                        zzrVar = new zzr("invalid", 0, 0, false, 0, 0, null, false, false, false, true, false, false, false, false, false);
                    } else {
                        zzrVar = new zzr(context, c16756i);
                        zzrVar.zzj = m93528f(i11);
                    }
                    c0186fM93622a.m870n(viewGroup, zzrVar, "Ads by Google");
                }
            } catch (IllegalArgumentException e10) {
                C19466x.m93622a().m869m(viewGroup, new zzr(context, C16756i.f87008j), e10.getMessage(), e10.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static zzr m93527e(Context context, C16756i[] c16756iArr, int i10) {
        for (C16756i c16756i : c16756iArr) {
            if (c16756i.equals(C16756i.f87016r)) {
                return new zzr("invalid", 0, 0, false, 0, 0, null, false, false, false, true, false, false, false, false, false);
            }
        }
        zzr zzrVar = new zzr(context, c16756iArr);
        zzrVar.zzj = m93528f(i10);
        return zzrVar;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m93528f(int i10) {
        return i10 == 1;
    }

    /* JADX INFO: renamed from: A */
    public final InterfaceC16763p m93529A() {
        return null;
    }

    /* JADX INFO: renamed from: B */
    public final C16768u m93530B() {
        return this.f97805d;
    }

    /* JADX INFO: renamed from: C */
    public final InterfaceC19475y2 m93531C() {
        InterfaceC19449u0 interfaceC19449u0 = this.f97811j;
        if (interfaceC19449u0 != null) {
            try {
                return interfaceC19449u0.mo47551y();
            } catch (RemoteException e10) {
                C0195o.m910i("#007 Could not call remote method.", e10);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final void m93532a(C16769v c16769v) {
        this.f97812k = c16769v;
        try {
            InterfaceC19449u0 interfaceC19449u0 = this.f97811j;
            if (interfaceC19449u0 != null) {
                interfaceC19449u0.mo47535j4(c16769v == null ? null : new zzfw(c16769v));
            }
        } catch (RemoteException e10) {
            C0195o.m910i("#007 Could not call remote method.", e10);
        }
    }

    /* JADX INFO: renamed from: b */
    public final C16769v m93533b() {
        return this.f97812k;
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ void m93534c(InterfaceC19071a interfaceC19071a) {
        this.f97814m.addView((View) BinderC19072b.m92463z0(interfaceC19071a));
    }

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C16768u m93535d() {
        return this.f97805d;
    }

    /* JADX INFO: renamed from: g */
    public final void m93536g() {
        try {
            InterfaceC19449u0 interfaceC19449u0 = this.f97811j;
            if (interfaceC19449u0 != null) {
                interfaceC19449u0.mo47543p();
            }
        } catch (RemoteException e10) {
            C0195o.m910i("#007 Could not call remote method.", e10);
        }
    }

    /* JADX INFO: renamed from: h */
    public final AbstractC16750d m93537h() {
        return this.f97808g;
    }

    /* JADX INFO: renamed from: i */
    public final C16756i m93538i() {
        zzr zzrVarMo47515M0;
        try {
            InterfaceC19449u0 interfaceC19449u0 = this.f97811j;
            if (interfaceC19449u0 != null && (zzrVarMo47515M0 = interfaceC19449u0.mo47515M0()) != null) {
                return C16772y.m83951a(zzrVarMo47515M0.zze, zzrVarMo47515M0.zzb, zzrVarMo47515M0.zza);
            }
        } catch (RemoteException e10) {
            C0195o.m910i("#007 Could not call remote method.", e10);
        }
        C16756i[] c16756iArr = this.f97809h;
        if (c16756iArr != null) {
            return c16756iArr[0];
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    public final C16756i[] m93539j() {
        return this.f97809h;
    }

    /* JADX INFO: renamed from: k */
    public final String m93540k() {
        InterfaceC19449u0 interfaceC19449u0;
        if (this.f97813l == null && (interfaceC19449u0 = this.f97811j) != null) {
            try {
                this.f97813l = interfaceC19449u0.mo47518Q0();
            } catch (RemoteException e10) {
                C0195o.m910i("#007 Could not call remote method.", e10);
            }
        }
        return this.f97813l;
    }

    /* JADX INFO: renamed from: l */
    public final InterfaceC17454d m93541l() {
        return this.f97810i;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00bd A[Catch: RemoteException -> 0x00bb, TRY_LEAVE, TryCatch #0 {RemoteException -> 0x00bb, blocks: (B:25:0x008a, B:27:0x0090, B:29:0x009e, B:31:0x00b0, B:34:0x00bd), top: B:53:0x008a, outer: #1 }] */
    /* JADX INFO: renamed from: m */
    public final void m93542m(C19356e3 c19356e3) {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            InterfaceC19449u0 interfaceC19449u0 = this.f97811j;
            if (interfaceC19449u0 == null) {
                if (this.f97809h == null || this.f97813l == null) {
                    if (interfaceC19449u0 == null) {
                        throw new IllegalStateException("The ad size and ad unit ID must be set before loadAd is called.");
                    }
                }
                ViewGroup viewGroup = this.f97814m;
                Context context = viewGroup.getContext();
                InterfaceC19449u0 interfaceC19449u1 = (InterfaceC19449u0) new C19388k(C19466x.m93623b(), context, m93527e(context, this.f97809h, this.f97815n), this.f97813l, this.f97802a).m93616d(context, false);
                this.f97811j = interfaceC19449u1;
                interfaceC19449u1.mo47542n5(new BinderC19411n4(this.f97806e));
                InterfaceC19326a interfaceC19326a = this.f97807f;
                if (interfaceC19326a != null) {
                    this.f97811j.mo47532h1(new BinderC19478z(interfaceC19326a));
                }
                InterfaceC17454d interfaceC17454d = this.f97810i;
                if (interfaceC17454d != null) {
                    this.f97811j.mo47550x2(new BinderC8984fx(interfaceC17454d));
                }
                if (this.f97812k != null) {
                    this.f97811j.mo47535j4(new zzfw(this.f97812k));
                }
                this.f97811j.mo47549v1(new BinderC19375h4(null));
                this.f97811j.mo47540m0(this.f97816o);
                InterfaceC19449u0 interfaceC19449u2 = this.f97811j;
                if (interfaceC19449u2 != null) {
                    try {
                        final InterfaceC19071a interfaceC19071aMo47536k = interfaceC19449u2.mo47536k();
                        if (interfaceC19071aMo47536k != null) {
                            if (((Boolean) c60.f45147f.m53280e()).booleanValue()) {
                                if (((Boolean) C19327a0.m93451c().m58502d(b40.f43788Zc)).booleanValue()) {
                                    C0186f.f763b.post(new Runnable() { // from class: vd.g3
                                        @Override // java.lang.Runnable
                                        public final /* synthetic */ void run() {
                                            this.f97798a.m93534c(interfaceC19071aMo47536k);
                                        }
                                    });
                                } else {
                                    viewGroup.addView((View) BinderC19072b.m92463z0(interfaceC19071aMo47536k));
                                }
                            } else {
                                viewGroup.addView((View) BinderC19072b.m92463z0(interfaceC19071aMo47536k));
                            }
                        }
                    } catch (RemoteException e10) {
                        C0195o.m910i("#007 Could not call remote method.", e10);
                    }
                }
            }
            c19356e3.m93522o(jCurrentTimeMillis);
            if (c19356e3.m93524q() != 0) {
                this.f97817p.set(c19356e3.m93524q());
            }
            InterfaceC19449u0 interfaceC19449u3 = this.f97811j;
            if (interfaceC19449u3 == null) {
                throw null;
            }
            AtomicLong atomicLong = this.f97817p;
            if (atomicLong.get() != 0) {
                interfaceC19449u3.mo47521X0(atomicLong.get());
            }
            interfaceC19449u3.mo47507E2(this.f97803b.m93621a(this.f97814m.getContext(), c19356e3));
        } catch (RemoteException e11) {
            C0195o.m910i("#007 Could not call remote method.", e11);
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m93543n() {
        try {
            InterfaceC19449u0 interfaceC19449u0 = this.f97811j;
            if (interfaceC19449u0 != null) {
                interfaceC19449u0.mo47534i();
            }
        } catch (RemoteException e10) {
            C0195o.m910i("#007 Could not call remote method.", e10);
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m93544o() {
        try {
            InterfaceC19449u0 interfaceC19449u0 = this.f97811j;
            if (interfaceC19449u0 != null) {
                interfaceC19449u0.mo47508G0();
            }
        } catch (RemoteException e10) {
            C0195o.m910i("#007 Could not call remote method.", e10);
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m93545p(AbstractC16750d abstractC16750d) {
        this.f97808g = abstractC16750d;
        this.f97806e.m93633t(abstractC16750d);
    }

    /* JADX INFO: renamed from: q */
    public final void m93546q(InterfaceC19326a interfaceC19326a) {
        try {
            this.f97807f = interfaceC19326a;
            InterfaceC19449u0 interfaceC19449u0 = this.f97811j;
            if (interfaceC19449u0 != null) {
                interfaceC19449u0.mo47532h1(interfaceC19326a != null ? new BinderC19478z(interfaceC19326a) : null);
            }
        } catch (RemoteException e10) {
            C0195o.m910i("#007 Could not call remote method.", e10);
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m93547r(C16756i... c16756iArr) {
        if (this.f97809h == null) {
            m93548s(c16756iArr);
        } else {
            C18248r0.m88772a("The ad size can only be set once on AdView.");
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m93548s(C16756i... c16756iArr) {
        this.f97809h = c16756iArr;
        try {
            InterfaceC19449u0 interfaceC19449u0 = this.f97811j;
            if (interfaceC19449u0 != null) {
                interfaceC19449u0.mo47547s3(m93527e(this.f97814m.getContext(), this.f97809h, this.f97815n));
            }
        } catch (RemoteException e10) {
            C0195o.m910i("#007 Could not call remote method.", e10);
        }
        this.f97814m.requestLayout();
    }

    /* JADX INFO: renamed from: t */
    public final void m93549t(String str) {
        if (this.f97813l == null) {
            this.f97813l = str;
        } else {
            C18248r0.m88772a("The ad unit ID can only be set once on AdView.");
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m93550u(InterfaceC17454d interfaceC17454d) {
        try {
            this.f97810i = interfaceC17454d;
            InterfaceC19449u0 interfaceC19449u0 = this.f97811j;
            if (interfaceC19449u0 != null) {
                interfaceC19449u0.mo47550x2(interfaceC17454d != null ? new BinderC8984fx(interfaceC17454d) : null);
            }
        } catch (RemoteException e10) {
            C0195o.m910i("#007 Could not call remote method.", e10);
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m93551v(boolean z10) {
        this.f97816o = z10;
        try {
            InterfaceC19449u0 interfaceC19449u0 = this.f97811j;
            if (interfaceC19449u0 != null) {
                interfaceC19449u0.mo47540m0(z10);
            }
        } catch (RemoteException e10) {
            C0195o.m910i("#007 Could not call remote method.", e10);
        }
    }

    /* JADX INFO: renamed from: w */
    public final C16766s m93552w() {
        InterfaceC19457v2 interfaceC19457v2Mo47530f = null;
        try {
            InterfaceC19449u0 interfaceC19449u0 = this.f97811j;
            if (interfaceC19449u0 != null) {
                interfaceC19457v2Mo47530f = interfaceC19449u0.mo47530f();
            }
        } catch (RemoteException e10) {
            C0195o.m910i("#007 Could not call remote method.", e10);
        }
        return C16766s.m83928e(interfaceC19457v2Mo47530f);
    }

    /* JADX INFO: renamed from: x */
    public final void m93553x(InterfaceC16763p interfaceC16763p) {
        try {
            InterfaceC19449u0 interfaceC19449u0 = this.f97811j;
            if (interfaceC19449u0 != null) {
                interfaceC19449u0.mo47549v1(new BinderC19375h4(interfaceC16763p));
            }
        } catch (RemoteException e10) {
            C0195o.m910i("#007 Could not call remote method.", e10);
        }
    }

    /* JADX INFO: renamed from: y */
    public final long m93554y() {
        AtomicLong atomicLong = this.f97817p;
        if (atomicLong.get() != 0) {
            return atomicLong.get();
        }
        try {
            InterfaceC19449u0 interfaceC19449u0 = this.f97811j;
            if (interfaceC19449u0 != null) {
                atomicLong.set(interfaceC19449u0.mo47523a0());
                return atomicLong.get();
            }
        } catch (RemoteException e10) {
            C0195o.m910i("#007 Could not call remote method.", e10);
        }
        return 0L;
    }

    /* JADX INFO: renamed from: z */
    public final void m93555z(long j10) {
        this.f97817p.set(j10);
        try {
            InterfaceC19449u0 interfaceC19449u0 = this.f97811j;
            if (interfaceC19449u0 != null) {
                interfaceC19449u0.mo47521X0(j10);
            }
        } catch (RemoteException e10) {
            C0195o.m910i("#007 Could not call remote method.", e10);
        }
    }

    public C19374h3(ViewGroup viewGroup, AttributeSet attributeSet, boolean z10, int i10) {
        this(viewGroup, attributeSet, z10, C19465w4.f97903a, null, i10);
    }

    public C19374h3(ViewGroup viewGroup, int i10) {
        this(viewGroup, null, false, C19465w4.f97903a, null, i10);
    }
}
