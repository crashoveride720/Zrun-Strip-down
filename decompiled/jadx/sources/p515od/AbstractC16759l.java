package p515od;

import ae.C0182b;
import ae.C0195o;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.common.internal.C8690k;
import com.google.android.gms.internal.ads.al0;
import com.google.android.gms.internal.ads.b40;
import com.google.android.gms.internal.ads.c60;
import p559pd.InterfaceC17454d;
import p680vd.C19327a0;
import p680vd.C19374h3;
import p680vd.InterfaceC19326a;

/* JADX INFO: renamed from: od.l */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC16759l extends ViewGroup {

    /* JADX INFO: renamed from: a */
    public final C19374h3 f87034a;

    public AbstractC16759l(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet);
        this.f87034a = new C19374h3(this, attributeSet, false, i10);
    }

    /* JADX INFO: renamed from: a */
    public void m83910a() {
        b40.m46816a(getContext());
        if (((Boolean) c60.f45146e.m53280e()).booleanValue()) {
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43737Wc)).booleanValue()) {
                C0182b.f758b.execute(new Runnable() { // from class: od.c0
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        AbstractC16759l abstractC16759l = this.f86999a;
                        try {
                            abstractC16759l.f87034a.m93536g();
                        } catch (IllegalStateException e10) {
                            al0.m46323c(abstractC16759l.getContext()).mo46331b(e10, "BaseAdView.destroy");
                        }
                    }
                });
                return;
            }
        }
        this.f87034a.m93536g();
    }

    /* JADX INFO: renamed from: b */
    public void m83911b(final C16754g c16754g) {
        C8690k.m45793e("#008 Must be called on the main UI thread.");
        b40.m46816a(getContext());
        if (((Boolean) c60.f45147f.m53280e()).booleanValue()) {
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43788Zc)).booleanValue()) {
                C0182b.f758b.execute(new Runnable() { // from class: od.z
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        C16754g c16754g2 = c16754g;
                        AbstractC16759l abstractC16759l = this.f87069a;
                        try {
                            abstractC16759l.f87034a.m93542m(c16754g2.f87007a);
                        } catch (IllegalStateException e10) {
                            al0.m46323c(abstractC16759l.getContext()).mo46331b(e10, "BaseAdView.loadAd");
                        }
                    }
                });
                return;
            }
        }
        this.f87034a.m93542m(c16754g.f87007a);
    }

    /* JADX INFO: renamed from: c */
    public void m83912c() {
        b40.m46816a(getContext());
        if (((Boolean) c60.f45148g.m53280e()).booleanValue()) {
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43754Xc)).booleanValue()) {
                C0182b.f758b.execute(new Runnable() { // from class: od.a0
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        AbstractC16759l abstractC16759l = this.f86985a;
                        try {
                            abstractC16759l.f87034a.m93543n();
                        } catch (IllegalStateException e10) {
                            al0.m46323c(abstractC16759l.getContext()).mo46331b(e10, "BaseAdView.pause");
                        }
                    }
                });
                return;
            }
        }
        this.f87034a.m93543n();
    }

    /* JADX INFO: renamed from: d */
    public void m83913d() {
        b40.m46816a(getContext());
        if (((Boolean) c60.f45149h.m53280e()).booleanValue()) {
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43720Vc)).booleanValue()) {
                C0182b.f758b.execute(new Runnable() { // from class: od.b0
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        AbstractC16759l abstractC16759l = this.f86990a;
                        try {
                            abstractC16759l.f87034a.m93544o();
                        } catch (IllegalStateException e10) {
                            al0.m46323c(abstractC16759l.getContext()).mo46331b(e10, "BaseAdView.resume");
                        }
                    }
                });
                return;
            }
        }
        this.f87034a.m93544o();
    }

    public AbstractC16750d getAdListener() {
        return this.f87034a.m93537h();
    }

    public C16756i getAdSize() {
        return this.f87034a.m93538i();
    }

    public String getAdUnitId() {
        return this.f87034a.m93540k();
    }

    public InterfaceC16763p getOnPaidEventListener() {
        this.f87034a.m93529A();
        return null;
    }

    public long getPlacementId() {
        return this.f87034a.m93554y();
    }

    public C16766s getResponseInfo() {
        return this.f87034a.m93552w();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        View childAt = getChildAt(0);
        if (childAt == null || childAt.getVisibility() == 8) {
            return;
        }
        int measuredWidth = childAt.getMeasuredWidth();
        int measuredHeight = childAt.getMeasuredHeight();
        int i14 = ((i12 - i10) - measuredWidth) / 2;
        int i15 = ((i13 - i11) - measuredHeight) / 2;
        childAt.layout(i14, i15, measuredWidth + i14, measuredHeight + i15);
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        C16756i adSize;
        int iM83889b;
        int measuredWidth = 0;
        View childAt = getChildAt(0);
        if (childAt == null || childAt.getVisibility() == 8) {
            try {
                adSize = getAdSize();
            } catch (NullPointerException e10) {
                C0195o.m905d("Unable to retrieve ad size.", e10);
                adSize = null;
            }
            if (adSize != null) {
                Context context = getContext();
                int iM83891d = adSize.m83891d(context);
                iM83889b = adSize.m83889b(context);
                measuredWidth = iM83891d;
            } else {
                iM83889b = 0;
            }
        } else {
            measureChild(childAt, i10, i11);
            measuredWidth = childAt.getMeasuredWidth();
            iM83889b = childAt.getMeasuredHeight();
        }
        setMeasuredDimension(View.resolveSize(Math.max(measuredWidth, getSuggestedMinimumWidth()), i10), View.resolveSize(Math.max(iM83889b, getSuggestedMinimumHeight()), i11));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setAdListener(AbstractC16750d abstractC16750d) {
        C19374h3 c19374h3 = this.f87034a;
        c19374h3.m93545p(abstractC16750d);
        if (abstractC16750d == 0) {
            c19374h3.m93546q(null);
            return;
        }
        if (abstractC16750d instanceof InterfaceC19326a) {
            c19374h3.m93546q((InterfaceC19326a) abstractC16750d);
        }
        if (abstractC16750d instanceof InterfaceC17454d) {
            c19374h3.m93550u((InterfaceC17454d) abstractC16750d);
        }
    }

    public void setAdSize(C16756i c16756i) {
        this.f87034a.m93547r(c16756i);
    }

    public void setAdUnitId(String str) {
        this.f87034a.m93549t(str);
    }

    public void setOnPaidEventListener(InterfaceC16763p interfaceC16763p) {
        this.f87034a.m93553x(interfaceC16763p);
    }

    public void setPlacementId(long j10) {
        this.f87034a.m93555z(j10);
    }

    public AbstractC16759l(Context context, int i10) {
        super(context);
        this.f87034a = new C19374h3(this, i10);
    }
}
