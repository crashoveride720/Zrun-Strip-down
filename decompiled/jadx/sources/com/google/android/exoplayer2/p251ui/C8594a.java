package com.google.android.exoplayer2.p251ui;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p414jd.C14841b;
import p414jd.C14850f0;
import p414jd.C14856i0;
import p755yc.C20609b;

/* JADX INFO: renamed from: com.google.android.exoplayer2.ui.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C8594a extends View implements SubtitleView.InterfaceC8590a {

    /* JADX INFO: renamed from: a */
    public final List<C14850f0> f41993a;

    /* JADX INFO: renamed from: b */
    public List<C20609b> f41994b;

    /* JADX INFO: renamed from: c */
    public int f41995c;

    /* JADX INFO: renamed from: d */
    public float f41996d;

    /* JADX INFO: renamed from: e */
    public C14841b f41997e;

    /* JADX INFO: renamed from: f */
    public float f41998f;

    public C8594a(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f41993a = new ArrayList();
        this.f41994b = Collections.EMPTY_LIST;
        this.f41995c = 0;
        this.f41996d = 0.0533f;
        this.f41997e = C14841b.f80895g;
        this.f41998f = 0.08f;
    }

    /* JADX INFO: renamed from: b */
    public static C20609b m45379b(C20609b c20609b) {
        C20609b.b bVarM97175p = c20609b.m97159b().m97170k(-3.4028235E38f).m97171l(Integer.MIN_VALUE).m97175p(null);
        int i10 = c20609b.f101395f;
        float f10 = c20609b.f101394e;
        if (i10 == 0) {
            bVarM97175p.m97167h(1.0f - f10, 0);
        } else {
            bVarM97175p.m97167h((-f10) - 1.0f, 1);
        }
        int i11 = c20609b.f101396g;
        if (i11 == 0) {
            bVarM97175p.m97168i(2);
        } else if (i11 == 2) {
            bVarM97175p.m97168i(0);
        }
        return bVarM97175p.m97160a();
    }

    @Override // com.google.android.exoplayer2.p251ui.SubtitleView.InterfaceC8590a
    /* JADX INFO: renamed from: a */
    public void mo45367a(List<C20609b> list, C14841b c14841b, float f10, int i10, float f11) {
        this.f41994b = list;
        this.f41997e = c14841b;
        this.f41996d = f10;
        this.f41995c = i10;
        this.f41998f = f11;
        while (this.f41993a.size() < list.size()) {
            this.f41993a.add(new C14850f0(getContext()));
        }
        invalidate();
    }

    @Override // android.view.View
    public void dispatchDraw(Canvas canvas) {
        List<C20609b> list = this.f41994b;
        if (list.isEmpty()) {
            return;
        }
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int width = getWidth() - getPaddingRight();
        int paddingBottom = height - getPaddingBottom();
        if (paddingBottom <= paddingTop || width <= paddingLeft) {
            return;
        }
        int i10 = paddingBottom - paddingTop;
        float fM77174f = C14856i0.m77174f(this.f41995c, this.f41996d, height, i10);
        if (fM77174f <= LlmConfig.TEMPERATURE_MIN) {
            return;
        }
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            C20609b c20609bM45379b = list.get(i11);
            if (c20609bM45379b.f101405p != Integer.MIN_VALUE) {
                c20609bM45379b = m45379b(c20609bM45379b);
            }
            this.f41993a.get(i11).m77161b(c20609bM45379b, this.f41997e, fM77174f, C14856i0.m77174f(c20609bM45379b.f101403n, c20609bM45379b.f101404o, height, i10), this.f41998f, canvas, paddingLeft, paddingTop, width, paddingBottom);
        }
    }

    public C8594a(Context context) {
        this(context, null);
    }
}
