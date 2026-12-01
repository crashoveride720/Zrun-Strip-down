package com.google.android.gms.internal.ads;

import ae.C0186f;
import ae.C0195o;
import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.google.android.gms.common.internal.C8690k;
import java.util.Iterator;
import java.util.List;
import p658ue.BinderC19072b;
import p680vd.C19466x;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class c70 extends RelativeLayout {

    /* JADX INFO: renamed from: b */
    public static final float[] f45163b = {5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f};

    /* JADX INFO: renamed from: a */
    public AnimationDrawable f45164a;

    public c70(Context context, b70 b70Var, RelativeLayout.LayoutParams layoutParams) {
        super(context);
        C8690k.m45797i(b70Var);
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(f45163b, null, null));
        shapeDrawable.getPaint().setColor(b70Var.m46853j());
        setLayoutParams(layoutParams);
        setBackground(shapeDrawable);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        if (!TextUtils.isEmpty(b70Var.mo46854k())) {
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
            TextView textView = new TextView(context);
            textView.setLayoutParams(layoutParams3);
            textView.setId(1195835393);
            textView.setTypeface(Typeface.DEFAULT);
            textView.setText(b70Var.mo46854k());
            textView.setTextColor(b70Var.m46852i());
            textView.setTextSize(b70Var.m46849G0());
            C19466x.m93622a();
            int iM854e = C0186f.m854e(context, 4);
            C19466x.m93622a();
            textView.setPadding(iM854e, 0, C0186f.m854e(context, 4), 0);
            addView(textView);
            layoutParams2.addRule(1, textView.getId());
        }
        ImageView imageView = new ImageView(context);
        imageView.setLayoutParams(layoutParams2);
        imageView.setId(1195835394);
        List listZzc = b70Var.zzc();
        if (listZzc != null && listZzc.size() > 1) {
            this.f45164a = new AnimationDrawable();
            Iterator it = listZzc.iterator();
            while (it.hasNext()) {
                try {
                    this.f45164a.addFrame((Drawable) BinderC19072b.m92463z0(((e70) it.next()).mo48579k()), b70Var.m46850b6());
                } catch (Exception e10) {
                    int i10 = C21183m1.f102850b;
                    C0195o.m905d("Error while getting drawable.", e10);
                }
            }
            imageView.setBackground(this.f45164a);
        } else if (listZzc.size() == 1) {
            try {
                imageView.setImageDrawable((Drawable) BinderC19072b.m92463z0(((e70) listZzc.get(0)).mo48579k()));
            } catch (Exception e11) {
                int i11 = C21183m1.f102850b;
                C0195o.m905d("Error while getting drawable.", e11);
            }
        }
        addView(imageView);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        AnimationDrawable animationDrawable = this.f45164a;
        if (animationDrawable != null) {
            animationDrawable.start();
        }
        super.onAttachedToWindow();
    }
}
