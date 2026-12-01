package com.baidu.navisdk.ugc.pictures.show;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.util.C7089k;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ShowPicLayout extends LinearLayout implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    protected int f30691a;

    /* JADX INFO: renamed from: b */
    protected int f30692b;

    /* JADX INFO: renamed from: c */
    protected ImageView[] f30693c;

    public ShowPicLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        setOrientation(0);
        setGravity(16);
        this.f30691a = context.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_6dp);
        this.f30693c = new ImageView[3];
    }

    /* JADX INFO: renamed from: a */
    public ImageView m32557a(int i10) {
        ImageView imageView = new ImageView(getContext());
        imageView.setTag(C4662R.id.view_tag_first, Integer.valueOf(i10));
        imageView.setOnClickListener(this);
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(this.f30692b, -1);
        if (i10 != 0) {
            layoutParams.leftMargin = this.f30691a;
        }
        layoutParams.gravity = 17;
        imageView.setLayoutParams(layoutParams);
        addView(imageView);
        return imageView;
    }

    /* JADX INFO: renamed from: b */
    public void m32559b(int i10) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
        this.f30692b = (((i10 - marginLayoutParams.leftMargin) - marginLayoutParams.rightMargin) - (this.f30691a * 2)) / 3;
    }

    public ShowPicLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ShowPicLayout(Context context) {
        this(context, null);
    }

    /* JADX INFO: renamed from: a */
    public void mo32558a() {
        ImageView[] imageViewArr = this.f30693c;
        if (imageViewArr != null) {
            for (ImageView imageView : imageViewArr) {
                if (imageView != null) {
                    C7089k.m37849b(imageView);
                }
            }
            this.f30693c = null;
        }
        removeAllViews();
    }
}
