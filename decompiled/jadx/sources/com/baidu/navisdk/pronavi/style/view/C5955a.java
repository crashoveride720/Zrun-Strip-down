package com.baidu.navisdk.pronavi.style.view;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.baidu.navisdk.framework.C4665a;
import java.util.HashMap;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.style.view.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5955a extends View {

    /* JADX INFO: renamed from: a */
    private View f28162a;

    /* JADX INFO: renamed from: b */
    private ImageView f28163b;

    /* JADX INFO: renamed from: c */
    private TextView f28164c;

    /* JADX INFO: renamed from: d */
    private TextView f28165d;

    /* JADX INFO: renamed from: e */
    private HashMap<String, View> f28166e;

    /* JADX INFO: renamed from: f */
    private HashMap<String, TextView> f28167f;

    public C5955a() {
        super(C4665a.m20958c().m20959a());
    }

    public final View getBgView() {
        return this.f28162a;
    }

    public final HashMap<String, View> getBgViewMap() {
        return this.f28166e;
    }

    public final TextView getColorTextView() {
        return this.f28164c;
    }

    public final ImageView getImageView() {
        return this.f28163b;
    }

    public final TextView getStrTextView() {
        return this.f28165d;
    }

    public final HashMap<String, TextView> getTextColorViewMap() {
        return this.f28167f;
    }

    public final void setBgView(View view) {
        this.f28162a = view;
    }

    public final void setBgViewMap(HashMap<String, View> map) {
        this.f28166e = map;
    }

    public final void setColorTextView(TextView textView) {
        this.f28164c = textView;
    }

    public final void setImageView(ImageView imageView) {
        this.f28163b = imageView;
    }

    public final void setStrTextView(TextView textView) {
        this.f28165d = textView;
    }

    public final void setTextColorViewMap(HashMap<String, TextView> map) {
        this.f28167f = map;
    }
}
