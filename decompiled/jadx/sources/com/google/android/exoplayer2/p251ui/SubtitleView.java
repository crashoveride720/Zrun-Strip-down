package com.google.android.exoplayer2.p251ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.CaptioningManager;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p414jd.C14841b;
import p414jd.C14856i0;
import p456ld.C15703m0;
import p614rp.C18246q0;
import p640tb.InterfaceC18838r2;
import p755yc.C20609b;

/* JADX INFO: loaded from: classes3.dex */
public final class SubtitleView extends FrameLayout implements InterfaceC18838r2.d {

    /* JADX INFO: renamed from: a */
    public List<C20609b> f41964a;

    /* JADX INFO: renamed from: b */
    public C14841b f41965b;

    /* JADX INFO: renamed from: c */
    public int f41966c;

    /* JADX INFO: renamed from: d */
    public float f41967d;

    /* JADX INFO: renamed from: e */
    public float f41968e;

    /* JADX INFO: renamed from: f */
    public boolean f41969f;

    /* JADX INFO: renamed from: g */
    public boolean f41970g;

    /* JADX INFO: renamed from: h */
    public int f41971h;

    /* JADX INFO: renamed from: i */
    public InterfaceC8590a f41972i;

    /* JADX INFO: renamed from: j */
    public View f41973j;

    /* JADX INFO: renamed from: com.google.android.exoplayer2.ui.SubtitleView$a */
    public interface InterfaceC8590a {
        /* JADX INFO: renamed from: a */
        void mo45367a(List<C20609b> list, C14841b c14841b, float f10, int i10, float f11);
    }

    public SubtitleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f41964a = Collections.EMPTY_LIST;
        this.f41965b = C14841b.f80895g;
        this.f41966c = 0;
        this.f41967d = 0.0533f;
        this.f41968e = 0.08f;
        this.f41969f = true;
        this.f41970g = true;
        C8594a c8594a = new C8594a(context);
        this.f41972i = c8594a;
        this.f41973j = c8594a;
        addView(c8594a);
        this.f41971h = 1;
    }

    private List<C20609b> getCuesWithStylingPreferencesApplied() {
        if (this.f41969f && this.f41970g) {
            return this.f41964a;
        }
        ArrayList arrayList = new ArrayList(this.f41964a.size());
        for (int i10 = 0; i10 < this.f41964a.size(); i10++) {
            arrayList.add(m45361p(this.f41964a.get(i10)));
        }
        return arrayList;
    }

    private float getUserCaptionFontScale() {
        CaptioningManager captioningManager;
        if (C15703m0.f83822a < 19 || isInEditMode() || (captioningManager = (CaptioningManager) getContext().getSystemService("captioning")) == null || !captioningManager.isEnabled()) {
            return 1.0f;
        }
        return captioningManager.getFontScale();
    }

    private C14841b getUserCaptionStyle() {
        if (C15703m0.f83822a < 19 || isInEditMode()) {
            return C14841b.f80895g;
        }
        CaptioningManager captioningManager = (CaptioningManager) getContext().getSystemService("captioning");
        return (captioningManager == null || !captioningManager.isEnabled()) ? C14841b.f80895g : C14841b.m77093a(captioningManager.getUserStyle());
    }

    private <T extends View & InterfaceC8590a> void setView(T t10) {
        removeView(this.f41973j);
        View view = this.f41973j;
        if (view instanceof C8599f) {
            ((C8599f) view).m45535g();
        }
        this.f41973j = t10;
        this.f41972i = t10;
        addView(t10);
    }

    @Override // p640tb.InterfaceC18838r2.d
    public void onCues(List<C20609b> list) {
        setCues(list);
    }

    /* JADX INFO: renamed from: p */
    public final C20609b m45361p(C20609b c20609b) {
        C20609b.b bVarM97159b = c20609b.m97159b();
        if (!this.f41969f) {
            C14856i0.m77171c(bVarM97159b);
        } else if (!this.f41970g) {
            C14856i0.m77172d(bVarM97159b);
        }
        return bVarM97159b.m97160a();
    }

    /* JADX INFO: renamed from: q */
    public void m45362q(float f10, boolean z10) {
        m45363r(z10 ? 1 : 0, f10);
    }

    /* JADX INFO: renamed from: r */
    public final void m45363r(int i10, float f10) {
        this.f41966c = i10;
        this.f41967d = f10;
        m45366y();
    }

    /* JADX INFO: renamed from: s */
    public void m45364s() {
        setStyle(getUserCaptionStyle());
    }

    public void setApplyEmbeddedFontSizes(boolean z10) {
        this.f41970g = z10;
        m45366y();
    }

    public void setApplyEmbeddedStyles(boolean z10) {
        this.f41969f = z10;
        m45366y();
    }

    public void setBottomPaddingFraction(float f10) {
        this.f41968e = f10;
        m45366y();
    }

    public void setCues(List<C20609b> list) {
        if (list == null) {
            list = Collections.EMPTY_LIST;
        }
        this.f41964a = list;
        m45366y();
    }

    public void setFractionalTextSize(float f10) {
        m45362q(f10, false);
    }

    public void setStyle(C14841b c14841b) {
        this.f41965b = c14841b;
        m45366y();
    }

    public void setViewType(int i10) {
        if (this.f41971h == i10) {
            return;
        }
        if (i10 == 1) {
            setView(new C8594a(getContext()));
        } else {
            if (i10 != 2) {
                C18246q0.m88765a();
                return;
            }
            setView(new C8599f(getContext()));
        }
        this.f41971h = i10;
    }

    /* JADX INFO: renamed from: w */
    public void m45365w() {
        setFractionalTextSize(getUserCaptionFontScale() * 0.0533f);
    }

    /* JADX INFO: renamed from: y */
    public final void m45366y() {
        this.f41972i.mo45367a(getCuesWithStylingPreferencesApplied(), this.f41965b, this.f41967d, this.f41966c, this.f41968e);
    }
}
