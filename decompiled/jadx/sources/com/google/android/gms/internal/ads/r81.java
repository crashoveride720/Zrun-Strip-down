package com.google.android.gms.internal.ads;

import ae.C0186f;
import android.content.Context;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import java.util.List;
import org.bouncycastle.i18n.TextBundle;
import org.json.JSONObject;
import p657ud.C19070s;
import p680vd.C19466x;

/* JADX INFO: loaded from: classes4.dex */
public final class r81 extends FrameLayout implements ViewTreeObserver.OnScrollChangedListener, ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a */
    public final Context f55393a;

    /* JADX INFO: renamed from: b */
    public View f55394b;

    public r81(Context context) {
        super(context);
        this.f55393a = context;
    }

    /* JADX INFO: renamed from: a */
    public static r81 m55002a(Context context, View view, z43 z43Var) {
        Resources resources;
        DisplayMetrics displayMetrics;
        r81 r81Var = new r81(context);
        List list = z43Var.f60781u;
        if (!list.isEmpty() && (resources = r81Var.f55393a.getResources()) != null && (displayMetrics = resources.getDisplayMetrics()) != null) {
            a53 a53Var = (a53) list.get(0);
            float f10 = a53Var.f42586a;
            float f11 = displayMetrics.density;
            r81Var.setLayoutParams(new FrameLayout.LayoutParams((int) (f10 * f11), (int) (a53Var.f42587b * f11)));
        }
        r81Var.f55394b = view;
        r81Var.addView(view);
        C19070s.m92437c();
        yq0.m58333b(r81Var, r81Var);
        C19070s.m92437c();
        yq0.m58332a(r81Var, r81Var);
        JSONObject jSONObject = z43Var.f60756h0;
        RelativeLayout relativeLayout = new RelativeLayout(r81Var.f55393a);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("header");
        if (jSONObjectOptJSONObject != null) {
            r81Var.m55003b(jSONObjectOptJSONObject, relativeLayout, 10);
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("footer");
        if (jSONObjectOptJSONObject2 != null) {
            r81Var.m55003b(jSONObjectOptJSONObject2, relativeLayout, 12);
        }
        r81Var.addView(relativeLayout);
        return r81Var;
    }

    /* JADX INFO: renamed from: b */
    public final void m55003b(JSONObject jSONObject, RelativeLayout relativeLayout, int i10) {
        TextView textView = new TextView(this.f55393a);
        textView.setTextColor(-1);
        textView.setBackgroundColor(-16777216);
        textView.setGravity(17);
        textView.setText(jSONObject.optString(TextBundle.TEXT_ENTRY, ""));
        textView.setTextSize((float) jSONObject.optDouble("text_size", 11.0d));
        int iM55004c = m55004c(jSONObject.optDouble("padding", 0.0d));
        textView.setPadding(0, iM55004c, 0, iM55004c);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, m55004c(jSONObject.optDouble("height", 15.0d)));
        layoutParams.addRule(i10);
        relativeLayout.addView(textView, layoutParams);
    }

    /* JADX INFO: renamed from: c */
    public final int m55004c(double d10) {
        C19466x.m93622a();
        return C0186f.m854e(this.f55393a, (int) d10);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int[] iArr = new int[2];
        getLocationInWindow(iArr);
        this.f55394b.setY(-iArr[1]);
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        int[] iArr = new int[2];
        getLocationInWindow(iArr);
        this.f55394b.setY(-iArr[1]);
    }
}
