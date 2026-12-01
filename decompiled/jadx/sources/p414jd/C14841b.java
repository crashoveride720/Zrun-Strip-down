package p414jd;

import android.graphics.Typeface;
import android.view.accessibility.CaptioningManager;
import p456ld.C15703m0;

/* JADX INFO: renamed from: jd.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C14841b {

    /* JADX INFO: renamed from: g */
    public static final C14841b f80895g = new C14841b(-1, -16777216, 0, 0, -1, null);

    /* JADX INFO: renamed from: a */
    public final int f80896a;

    /* JADX INFO: renamed from: b */
    public final int f80897b;

    /* JADX INFO: renamed from: c */
    public final int f80898c;

    /* JADX INFO: renamed from: d */
    public final int f80899d;

    /* JADX INFO: renamed from: e */
    public final int f80900e;

    /* JADX INFO: renamed from: f */
    public final Typeface f80901f;

    public C14841b(int i10, int i11, int i12, int i13, int i14, Typeface typeface) {
        this.f80896a = i10;
        this.f80897b = i11;
        this.f80898c = i12;
        this.f80899d = i13;
        this.f80900e = i14;
        this.f80901f = typeface;
    }

    /* JADX INFO: renamed from: a */
    public static C14841b m77093a(CaptioningManager.CaptionStyle captionStyle) {
        return C15703m0.f83822a >= 21 ? m77095c(captionStyle) : m77094b(captionStyle);
    }

    /* JADX INFO: renamed from: b */
    public static C14841b m77094b(CaptioningManager.CaptionStyle captionStyle) {
        return new C14841b(captionStyle.foregroundColor, captionStyle.backgroundColor, 0, captionStyle.edgeType, captionStyle.edgeColor, captionStyle.getTypeface());
    }

    /* JADX INFO: renamed from: c */
    public static C14841b m77095c(CaptioningManager.CaptionStyle captionStyle) {
        return new C14841b(captionStyle.hasForegroundColor() ? captionStyle.foregroundColor : f80895g.f80896a, captionStyle.hasBackgroundColor() ? captionStyle.backgroundColor : f80895g.f80897b, captionStyle.hasWindowColor() ? captionStyle.windowColor : f80895g.f80898c, captionStyle.hasEdgeType() ? captionStyle.edgeType : f80895g.f80899d, captionStyle.hasEdgeColor() ? captionStyle.edgeColor : f80895g.f80900e, captionStyle.getTypeface());
    }
}
