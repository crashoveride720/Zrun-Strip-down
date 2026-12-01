package com.baidu.navisdk.module.vehiclemanager.widgets;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.utils.widget.ImageFilterView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.imageloader.ImageLoader;
import com.baidu.navisdk.imageloader.target.ImageLoaderCustomTarget;

/* JADX INFO: loaded from: classes2.dex */
public final class BNSettingCardImageView extends ConstraintLayout {

    /* JADX INFO: renamed from: a */
    private final View f26258a;

    /* JADX INFO: renamed from: b */
    private final View f26259b;

    /* JADX INFO: renamed from: c */
    private final TextView f26260c;

    /* JADX INFO: renamed from: d */
    private final TextView f26261d;

    /* JADX INFO: renamed from: e */
    private final ImageFilterView f26262e;

    /* JADX INFO: renamed from: com.baidu.navisdk.module.vehiclemanager.widgets.BNSettingCardImageView$a */
    public static final class C5370a extends ImageLoaderCustomTarget<Drawable> {
        public C5370a() {
        }

        @Override // com.baidu.navisdk.imageloader.target.ImageLoaderCustomTarget
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onImageLoaderResourceReady(Drawable drawable) {
            BNSettingCardImageView.this.getMCardLayout().setBackground(drawable);
        }
    }

    public BNSettingCardImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        View viewInflate = LayoutInflater.from(context).inflate(C4662R.layout.nsdk_layout_setting_card_image_view, this);
        this.f26258a = viewInflate;
        this.f26259b = viewInflate.findViewById(C4662R.id.card_layout);
        TextView textView = (TextView) viewInflate.findViewById(C4662R.id.style_title);
        this.f26260c = textView;
        TextView textView2 = (TextView) viewInflate.findViewById(C4662R.id.style_tips);
        this.f26261d = textView2;
        this.f26262e = (ImageFilterView) viewInflate.findViewById(C4662R.id.ai_human_icon);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4662R.styleable.BNSettingCardImageView);
        textView.setText(typedArrayObtainStyledAttributes.getString(C4662R.styleable.BNSettingCardImageView_titleText));
        textView2.setText(typedArrayObtainStyledAttributes.getString(C4662R.styleable.BNSettingCardImageView_tipsText));
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: renamed from: a */
    public final void m25777a(String str) {
        ImageLoader.with(getContext()).load(str).into(new C5370a());
    }

    /* JADX INFO: renamed from: b */
    public final void m25778b(String str) {
        ImageLoader.with(getContext()).load(str).into(this.f26262e);
    }

    public final View getMCardLayout() {
        return this.f26259b;
    }

    public final ImageFilterView getMIcon() {
        return this.f26262e;
    }

    public final View getMLayout() {
        return this.f26258a;
    }

    public final TextView getMTips() {
        return this.f26261d;
    }

    public final TextView getMTitle() {
        return this.f26260c;
    }
}
