package com.google.android.exoplayer2.p251ui;

import android.content.Context;
import android.text.Layout;
import android.util.AttributeSet;
import android.util.Base64;
import android.view.MotionEvent;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import p414jd.C14841b;
import p414jd.C14851g;
import p414jd.C14856i0;
import p416jg.C14882e;
import p456ld.C15678a;
import p456ld.C15703m0;
import p755yc.C20609b;

/* JADX INFO: renamed from: com.google.android.exoplayer2.ui.f */
/* JADX INFO: loaded from: classes3.dex */
public final class C8599f extends FrameLayout implements SubtitleView.InterfaceC8590a {

    /* JADX INFO: renamed from: a */
    public final C8594a f42144a;

    /* JADX INFO: renamed from: b */
    public final WebView f42145b;

    /* JADX INFO: renamed from: c */
    public List<C20609b> f42146c;

    /* JADX INFO: renamed from: d */
    public C14841b f42147d;

    /* JADX INFO: renamed from: e */
    public float f42148e;

    /* JADX INFO: renamed from: f */
    public int f42149f;

    /* JADX INFO: renamed from: g */
    public float f42150g;

    /* JADX INFO: renamed from: com.google.android.exoplayer2.ui.f$a */
    public class a extends WebView {
        public a(C8599f c8599f, Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        @Override // android.webkit.WebView, android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            super.onTouchEvent(motionEvent);
            return false;
        }

        @Override // android.view.View
        public boolean performClick() {
            super.performClick();
            return false;
        }
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.ui.f$b */
    public static /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f42151a;

        static {
            int[] iArr = new int[Layout.Alignment.values().length];
            f42151a = iArr;
            try {
                iArr[Layout.Alignment.ALIGN_NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f42151a[Layout.Alignment.ALIGN_OPPOSITE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f42151a[Layout.Alignment.ALIGN_CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public C8599f(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f42146c = Collections.EMPTY_LIST;
        this.f42147d = C14841b.f80895g;
        this.f42148e = 0.0533f;
        this.f42149f = 0;
        this.f42150g = 0.08f;
        C8594a c8594a = new C8594a(context, attributeSet);
        this.f42144a = c8594a;
        a aVar = new a(this, context, attributeSet);
        this.f42145b = aVar;
        aVar.setBackgroundColor(0);
        addView(c8594a);
        addView(aVar);
    }

    /* JADX INFO: renamed from: b */
    public static int m45529b(int i10) {
        if (i10 != 1) {
            return i10 != 2 ? 0 : -100;
        }
        return -50;
    }

    /* JADX INFO: renamed from: c */
    public static String m45530c(Layout.Alignment alignment) {
        if (alignment == null) {
            return "center";
        }
        int i10 = b.f42151a[alignment.ordinal()];
        if (i10 != 1) {
            return i10 != 2 ? "center" : "end";
        }
        return "start";
    }

    /* JADX INFO: renamed from: d */
    public static String m45531d(C14841b c14841b) {
        int i10 = c14841b.f80899d;
        if (i10 == 1) {
            return C15703m0.m80666z("1px 1px 0 %1$s, 1px -1px 0 %1$s, -1px 1px 0 %1$s, -1px -1px 0 %1$s", C14851g.m77168b(c14841b.f80900e));
        }
        if (i10 == 2) {
            return C15703m0.m80666z("0.1em 0.12em 0.15em %s", C14851g.m77168b(c14841b.f80900e));
        }
        if (i10 != 3) {
            return i10 != 4 ? "unset" : C15703m0.m80666z("-0.05em -0.05em 0.15em %s", C14851g.m77168b(c14841b.f80900e));
        }
        return C15703m0.m80666z("0.06em 0.08em 0.15em %s", C14851g.m77168b(c14841b.f80900e));
    }

    /* JADX INFO: renamed from: f */
    public static String m45532f(int i10) {
        if (i10 != 1) {
            return i10 != 2 ? "horizontal-tb" : "vertical-lr";
        }
        return "vertical-rl";
    }

    /* JADX INFO: renamed from: h */
    public static String m45533h(C20609b c20609b) {
        float f10 = c20609b.f101406q;
        if (f10 == LlmConfig.TEMPERATURE_MIN) {
            return "";
        }
        int i10 = c20609b.f101405p;
        return C15703m0.m80666z("%s(%.2fdeg)", (i10 == 2 || i10 == 1) ? "skewY" : "skewX", Float.valueOf(f10));
    }

    @Override // com.google.android.exoplayer2.p251ui.SubtitleView.InterfaceC8590a
    /* JADX INFO: renamed from: a */
    public void mo45367a(List<C20609b> list, C14841b c14841b, float f10, int i10, float f11) {
        this.f42147d = c14841b;
        this.f42148e = f10;
        this.f42149f = i10;
        this.f42150g = f11;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i11 = 0; i11 < list.size(); i11++) {
            C20609b c20609b = list.get(i11);
            if (c20609b.f101393d != null) {
                arrayList.add(c20609b);
            } else {
                arrayList2.add(c20609b);
            }
        }
        if (!this.f42146c.isEmpty() || !arrayList2.isEmpty()) {
            this.f42146c = arrayList2;
            m45536i();
        }
        this.f42144a.mo45367a(arrayList, c14841b, f10, i10, f11);
        invalidate();
    }

    /* JADX INFO: renamed from: e */
    public final String m45534e(int i10, float f10) {
        float fM77174f = C14856i0.m77174f(i10, f10, getHeight(), (getHeight() - getPaddingTop()) - getPaddingBottom());
        return fM77174f == -3.4028235E38f ? "unset" : C15703m0.m80666z("%.2fpx", Float.valueOf(fM77174f / getContext().getResources().getDisplayMetrics().density));
    }

    /* JADX INFO: renamed from: g */
    public void m45535g() {
        this.f42145b.destroy();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:28:0x0107  */
    /* JADX WARN: Code duplicated, block: B:31:0x0122  */
    /* JADX WARN: Code duplicated, block: B:32:0x0125  */
    /* JADX WARN: Code duplicated, block: B:35:0x0138 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x013a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x013c  */
    /* JADX WARN: Code duplicated, block: B:39:0x0143 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x0146  */
    /* JADX WARN: Code duplicated, block: B:43:0x014c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x0159  */
    /* JADX WARN: Code duplicated, block: B:54:0x0183  */
    /* JADX WARN: Code duplicated, block: B:60:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:64:0x01db  */
    /* JADX WARN: Code duplicated, block: B:65:0x01f7  */
    /* JADX INFO: renamed from: i */
    public final void m45536i() {
        float f10;
        String strM80666z;
        int iM45529b;
        boolean z10;
        String str;
        float f11;
        String strM80666z2;
        int i10;
        int i11;
        String str2;
        String str3;
        Object obj;
        String str4;
        C8596c.b bVarM45404a;
        Layout.Alignment alignment;
        String str5;
        boolean z11;
        StringBuilder sb2 = new StringBuilder();
        float f12 = 1.2f;
        sb2.append(C15703m0.m80666z("<body><div style='-webkit-user-select:none;position:fixed;top:0;bottom:0;left:0;right:0;color:%s;font-size:%s;line-height:%.2f;text-shadow:%s;'>", C14851g.m77168b(this.f42147d.f80896a), m45534e(this.f42149f, this.f42148e), Float.valueOf(1.2f), m45531d(this.f42147d)));
        HashMap map = new HashMap();
        map.put(C14851g.m77167a("default_bg"), C15703m0.m80666z("background-color:%s;", C14851g.m77168b(this.f42147d.f80897b)));
        int i12 = 0;
        while (i12 < this.f42146c.size()) {
            C20609b c20609b = this.f42146c.get(i12);
            float f13 = c20609b.f101397h;
            float f14 = f13 != -3.4028235E38f ? f13 * 100.0f : 50.0f;
            int iM45529b2 = m45529b(c20609b.f101398i);
            float f15 = c20609b.f101394e;
            float f16 = f12;
            if (f15 != -3.4028235E38f) {
                if (c20609b.f101395f != 1) {
                    String strM80666z3 = C15703m0.m80666z("%.2f%%", Float.valueOf(f15 * 100.0f));
                    int i13 = c20609b.f101405p;
                    int i14 = c20609b.f101396g;
                    iM45529b = i13 == 1 ? -m45529b(i14) : m45529b(i14);
                    f10 = -3.4028235E38f;
                    str = strM80666z3;
                    z10 = false;
                } else {
                    f10 = -3.4028235E38f;
                    if (f15 >= LlmConfig.TEMPERATURE_MIN) {
                        strM80666z = C15703m0.m80666z("%.2fem", Float.valueOf(f15 * f16));
                        z10 = false;
                        iM45529b = 0;
                    } else {
                        strM80666z = C15703m0.m80666z("%.2fem", Float.valueOf(((-f15) - 1.0f) * f16));
                        iM45529b = 0;
                        z10 = true;
                    }
                }
                f11 = c20609b.f101399j;
                if (f11 != f10) {
                    strM80666z2 = C15703m0.m80666z("%.2f%%", Float.valueOf(f11 * 100.0f));
                } else {
                    strM80666z2 = "fit-content";
                }
                String str6 = strM80666z2;
                String strM45530c = m45530c(c20609b.f101391b);
                String strM45532f = m45532f(c20609b.f101405p);
                String strM45534e = m45534e(c20609b.f101403n, c20609b.f101404o);
                if (c20609b.f101401l) {
                    i10 = c20609b.f101402m;
                } else {
                    i10 = this.f42147d.f80898c;
                }
                String strM77168b = C14851g.m77168b(i10);
                i11 = c20609b.f101405p;
                str2 = "right";
                if (i11 != 1) {
                    if (z10) {
                        str2 = "left";
                    }
                    str3 = str2;
                    obj = "top";
                } else if (i11 != 2) {
                    obj = "left";
                    str3 = z10 ? "bottom" : "top";
                } else {
                    if (!z10) {
                        str2 = "left";
                    }
                    str3 = str2;
                    obj = "top";
                }
                if (i11 != 2 || i11 == 1) {
                    str4 = "height";
                    int i15 = iM45529b;
                    iM45529b = iM45529b2;
                    iM45529b2 = i15;
                } else {
                    str4 = "width";
                }
                String str7 = str4;
                bVarM45404a = C8596c.m45404a(c20609b.f101390a, getContext().getResources().getDisplayMetrics().density);
                for (String str8 : map.keySet()) {
                    str5 = (String) map.put(str8, (String) map.get(str8));
                    if (str5 != null || str5.equals(map.get(str8))) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    C15678a.m80394f(z11);
                }
                sb2.append(C15703m0.m80666z("<div style='position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;'>", Integer.valueOf(i12), obj, Float.valueOf(f14), str3, str, str7, str6, strM45530c, strM45532f, strM45534e, strM77168b, Integer.valueOf(iM45529b2), Integer.valueOf(iM45529b), m45533h(c20609b)));
                sb2.append(C15703m0.m80666z("<span class='%s'>", "default_bg"));
                alignment = c20609b.f101392c;
                if (alignment != null) {
                    sb2.append(C15703m0.m80666z("<span style='display:inline-block; text-align:%s;'>", m45530c(alignment)));
                    sb2.append(bVarM45404a.f42041a);
                    sb2.append("</span>");
                } else {
                    sb2.append(bVarM45404a.f42041a);
                }
                sb2.append("</span></div>");
                i12++;
                f12 = f16;
            } else {
                f10 = -3.4028235E38f;
                strM80666z = C15703m0.m80666z("%.2f%%", Float.valueOf((1.0f - this.f42150g) * 100.0f));
                iM45529b = -100;
                z10 = false;
            }
            str = strM80666z;
            f11 = c20609b.f101399j;
            if (f11 != f10) {
                strM80666z2 = C15703m0.m80666z("%.2f%%", Float.valueOf(f11 * 100.0f));
            } else {
                strM80666z2 = "fit-content";
            }
            String str9 = strM80666z2;
            String strM45530c2 = m45530c(c20609b.f101391b);
            String strM45532f2 = m45532f(c20609b.f101405p);
            String strM45534e2 = m45534e(c20609b.f101403n, c20609b.f101404o);
            if (c20609b.f101401l) {
                i10 = c20609b.f101402m;
            } else {
                i10 = this.f42147d.f80898c;
            }
            String strM77168b2 = C14851g.m77168b(i10);
            i11 = c20609b.f101405p;
            str2 = "right";
            if (i11 != 1) {
                if (z10) {
                    str2 = "left";
                }
                str3 = str2;
                obj = "top";
            } else if (i11 != 2) {
                obj = "left";
                str3 = z10 ? "bottom" : "top";
            } else {
                if (!z10) {
                    str2 = "left";
                }
                str3 = str2;
                obj = "top";
            }
            if (i11 != 2) {
                str4 = "height";
                int i16 = iM45529b;
                iM45529b = iM45529b2;
                iM45529b2 = i16;
            } else {
                str4 = "height";
                int i17 = iM45529b;
                iM45529b = iM45529b2;
                iM45529b2 = i17;
            }
            String str10 = str4;
            bVarM45404a = C8596c.m45404a(c20609b.f101390a, getContext().getResources().getDisplayMetrics().density);
            while (r10.hasNext()) {
                str5 = (String) map.put(str8, (String) map.get(str8));
                if (str5 != null) {
                    z11 = true;
                } else {
                    z11 = true;
                }
                C15678a.m80394f(z11);
            }
            sb2.append(C15703m0.m80666z("<div style='position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;'>", Integer.valueOf(i12), obj, Float.valueOf(f14), str3, str, str10, str9, strM45530c2, strM45532f2, strM45534e2, strM77168b2, Integer.valueOf(iM45529b2), Integer.valueOf(iM45529b), m45533h(c20609b)));
            sb2.append(C15703m0.m80666z("<span class='%s'>", "default_bg"));
            alignment = c20609b.f101392c;
            if (alignment != null) {
                sb2.append(C15703m0.m80666z("<span style='display:inline-block; text-align:%s;'>", m45530c(alignment)));
                sb2.append(bVarM45404a.f42041a);
                sb2.append("</span>");
            } else {
                sb2.append(bVarM45404a.f42041a);
            }
            sb2.append("</span></div>");
            i12++;
            f12 = f16;
        }
        sb2.append("</div></body></html>");
        StringBuilder sb3 = new StringBuilder("<html><head><style>");
        for (String str11 : map.keySet()) {
            sb3.append(str11);
            sb3.append("{");
            sb3.append((String) map.get(str11));
            sb3.append("}");
        }
        sb3.append("</style></head>");
        sb2.insert(0, sb3.toString());
        this.f42145b.loadData(Base64.encodeToString(sb2.toString().getBytes(C14882e.f81050c), 1), "text/html", "base64");
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (!z10 || this.f42146c.isEmpty()) {
            return;
        }
        m45536i();
    }

    public C8599f(Context context) {
        this(context, null);
    }
}
