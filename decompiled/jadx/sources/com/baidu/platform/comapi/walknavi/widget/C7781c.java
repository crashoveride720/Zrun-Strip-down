package com.baidu.platform.comapi.walknavi.widget;

import android.app.Activity;
import android.widget.ImageView;
import android.widget.TextView;
import com.baidu.bikenavi.C3594R;
import com.baidu.mapapi.walknavi.model.C3926c;
import com.baidu.platform.comapi.bikenavi.setting.BWNaviConst;
import com.baidu.platform.comapi.walknavi.p199k.p202f.AbstractC7766b;
import com.baidu.platform.comapi.wnplatform.p223p.p224p.C7865a;

/* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.widget.c */
/* JADX INFO: loaded from: classes3.dex */
public class C7781c extends AbstractC7766b {

    /* JADX INFO: renamed from: b */
    private Activity f37855b;

    /* JADX INFO: renamed from: c */
    private ImageView f37856c;

    /* JADX INFO: renamed from: d */
    private TextView f37857d;

    /* JADX INFO: renamed from: e */
    private TextView f37858e;

    /* JADX INFO: renamed from: f */
    private C3926c f37859f;

    /* JADX INFO: renamed from: a */
    public void m41811a(int i10, String str) {
        int i11 = C3594R.drawable.wn_gps_blue;
        TextView textView = this.f37857d;
        if (i10 == i11) {
            textView.setVisibility(8);
            this.f37858e.setVisibility(4);
        } else {
            textView.setVisibility(0);
        }
        boolean z10 = BWNaviConst.f36419a;
        ImageView imageView = this.f37856c;
        if (z10) {
            imageView.setImageDrawable(C7865a.m42371a(this.f37855b, i10));
        } else {
            imageView.setImageResource(i10);
        }
        if ((i10 == C3594R.drawable.wn_start_blue || i10 == C3594R.drawable.wn_start_white) && "步行导航开始".equals(str)) {
            this.f37857d.setText("步行导航开始");
        } else {
            this.f37857d.setText(str);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m41812a(C3926c c3926c) {
        this.f37859f = c3926c;
    }
}
