package com.baidu.navisdk.p159ui.routeguide.widget;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.TypefaceSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6896j0;
import com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a;
import com.baidu.navisdk.pronavi.p154ui.guidepanel.InterfaceC6152a;
import com.baidu.navisdk.util.common.LogUtil;
import java.util.HashMap;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.widget.b */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7057b extends AbstractC7059d implements InterfaceC6152a {

    /* JADX INFO: renamed from: i */
    public HashMap<View, Object> f34369i;

    public AbstractC7057b(Context context, ViewGroup viewGroup, InterfaceC7030a interfaceC7030a) {
        super(context, viewGroup, interfaceC7030a);
        this.f34369i = new HashMap<>();
    }

    /* JADX INFO: renamed from: R */
    public abstract View mo24496R();

    /* JADX INFO: renamed from: S */
    public abstract int mo24497S();

    /* JADX INFO: renamed from: T */
    public boolean mo24498T() {
        return false;
    }

    /* JADX INFO: renamed from: a */
    public void m37692a(TextView textView, SpannableStringBuilder spannableStringBuilder) {
        int length = spannableStringBuilder.length();
        if (textView == null || TextUtils.isEmpty(textView.getText())) {
            LogUtil.out("setTextSpan", "setTextSpan fail");
            return;
        }
        spannableStringBuilder.append(textView.getText());
        Typeface typeface = Typeface.DEFAULT;
        if (Build.VERSION.SDK_INT >= 28) {
            spannableStringBuilder.setSpan(C6896j0.m35930a(typeface), length, spannableStringBuilder.length(), 34);
        } else {
            spannableStringBuilder.setSpan(new TypefaceSpan("sans-serif"), length, spannableStringBuilder.length(), 34);
        }
    }

    /* JADX INFO: renamed from: b */
    public void mo24500b(String str) {
    }

    /* JADX INFO: renamed from: e */
    public boolean mo24501e(int i10) {
        return false;
    }

    /* JADX INFO: renamed from: a */
    public boolean m37693a(View view) {
        return this.f34369i.containsKey(view) && ((Integer) this.f34369i.get(view)).intValue() == 0;
    }

    /* JADX INFO: renamed from: a */
    public void m37691a(View view, int i10) {
        this.f34369i.put(view, Integer.valueOf(i10));
        view.setVisibility(i10);
    }
}
