package com.google.android.gms.internal.ads;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TableRow;
import android.widget.TextView;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.impl.R$string;
import com.google.android.gms.ads.nativead.NativeAd;
import com.zijun.voicelib.llm.LlmConfig;
import p332fe.C13665b;
import p332fe.C13667d;
import p657ud.C19070s;

/* JADX INFO: loaded from: classes4.dex */
public final class t62 {
    /* JADX INFO: renamed from: a */
    public static final void m56019a(Context context, ViewGroup viewGroup, AdView adView) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setTag("layout");
        m56022d(linearLayout, -1, -1);
        linearLayout.setGravity(17);
        linearLayout.addView(adView);
        adView.setTag("ad_view");
        viewGroup.addView(linearLayout);
    }

    /* JADX INFO: renamed from: b */
    public static final void m56020b(Context context, ViewGroup viewGroup, NativeAd nativeAd) {
        C13667d c13667d = new C13667d(context);
        c13667d.setTag("ad_view_tag");
        m56022d(c13667d, -1, -1);
        viewGroup.addView(c13667d);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setTag("layout_tag");
        linearLayout.setOrientation(1);
        m56022d(linearLayout, -1, -1);
        linearLayout.setBackgroundColor(-1);
        c13667d.addView(linearLayout);
        Resources resourcesM57510k = C19070s.m92446l().m57510k();
        linearLayout.addView(m56021c(context, resourcesM57510k == null ? "Headline" : resourcesM57510k.getString(R$string.native_headline), R.style.TextAppearance.Small, -9210245, LlmConfig.TEMPERATURE_MIN, "headline_header_tag"));
        View viewM56021c = m56021c(context, y64.m58145a(nativeAd.mo45572b()), R.style.TextAppearance.Medium, -16777216, 12.0f, "headline_tag");
        c13667d.setHeadlineView(viewM56021c);
        linearLayout.addView(viewM56021c);
        linearLayout.addView(m56021c(context, resourcesM57510k == null ? "Body" : resourcesM57510k.getString(R$string.native_body), R.style.TextAppearance.Small, -9210245, LlmConfig.TEMPERATURE_MIN, "body_header_tag"));
        View viewM56021c2 = m56021c(context, y64.m58145a(nativeAd.mo45571a()), R.style.TextAppearance.Medium, -16777216, 12.0f, "body_tag");
        c13667d.setBodyView(viewM56021c2);
        linearLayout.addView(viewM56021c2);
        linearLayout.addView(m56021c(context, resourcesM57510k == null ? "Media View" : resourcesM57510k.getString(R$string.native_media_view), R.style.TextAppearance.Small, -9210245, LlmConfig.TEMPERATURE_MIN, "media_view_header_tag"));
        C13665b c13665b = new C13665b(context);
        c13665b.setTag("media_view_tag");
        c13667d.setMediaView(c13665b);
        linearLayout.addView(c13665b);
        c13667d.setNativeAd(nativeAd);
    }

    /* JADX INFO: renamed from: c */
    public static TextView m56021c(Context context, String str, int i10, int i11, float f10, String str2) {
        TextView textView = new TextView(context);
        textView.setTag(str2);
        m56022d(textView, -2, -2);
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new TableRow.LayoutParams();
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(layoutParams);
        marginLayoutParams.bottomMargin = (int) TypedValue.applyDimension(1, f10, textView.getResources().getDisplayMetrics());
        textView.setLayoutParams(marginLayoutParams);
        textView.setTextAppearance(context, i10);
        textView.setTextColor(i11);
        textView.setText(str);
        return textView;
    }

    /* JADX INFO: renamed from: d */
    public static void m56022d(View view, int i10, int i11) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new TableRow.LayoutParams();
        }
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(layoutParams);
        layoutParams2.height = i10;
        layoutParams2.width = i11;
        view.setLayoutParams(layoutParams2);
    }
}
