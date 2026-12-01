package com.baidu.navisdk.p159ui.routeguide.mapmode.subview.highway;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.module.pronavi.model.C5249e;
import com.baidu.navisdk.p159ui.util.C7080b;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes3.dex */
public final class BNServiceDynaItemView extends FrameLayout {

    /* JADX INFO: renamed from: a */
    private C6886k f32831a;

    /* JADX INFO: renamed from: b */
    public ViewGroup f32832b;

    /* JADX INFO: renamed from: c */
    public TextView f32833c;

    /* JADX INFO: renamed from: d */
    public ImageView f32834d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BNServiceDynaItemView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        context.getClass();
        this.f32831a = new C6886k();
        m35667a();
    }

    /* JADX INFO: renamed from: a */
    public final void m35668a(boolean z10, C5249e c5249e) {
        c5249e.getClass();
        C6886k.b bVarM35720a = C6886k.f32894a.m35720a(c5249e, z10);
        setVisibility(bVarM35720a.m35730e() ? 0 : 8);
        getBgImg().setBackgroundColor(C7080b.m37796b(bVarM35720a.m35723a()));
        getTextView().setTextColor(C7080b.m37796b(bVarM35720a.m35729d()));
        getTextView().setText(bVarM35720a.m35727c());
        if (bVarM35720a.m35725b() < 0) {
            getIconImg().setVisibility(8);
        } else {
            getIconImg().setVisibility(0);
            getIconImg().setImageDrawable(C7080b.m37806f(bVarM35720a.m35725b()));
        }
    }

    public final ViewGroup getBgImg() {
        ViewGroup viewGroup = this.f32832b;
        if (viewGroup != null) {
            return viewGroup;
        }
        C15526s.m79949m("bgImg");
        return null;
    }

    public final ImageView getIconImg() {
        ImageView imageView = this.f32834d;
        if (imageView != null) {
            return imageView;
        }
        C15526s.m79949m("iconImg");
        return null;
    }

    public final C6886k getMUtils() {
        return this.f32831a;
    }

    public final TextView getTextView() {
        TextView textView = this.f32833c;
        if (textView != null) {
            return textView;
        }
        C15526s.m79949m("textView");
        return null;
    }

    public final void setBgImg(ViewGroup viewGroup) {
        viewGroup.getClass();
        this.f32832b = viewGroup;
    }

    public final void setIconImg(ImageView imageView) {
        imageView.getClass();
        this.f32834d = imageView;
    }

    public final void setMUtils(C6886k c6886k) {
        c6886k.getClass();
        this.f32831a = c6886k;
    }

    public final void setTextView(TextView textView) {
        textView.getClass();
        this.f32833c = textView;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BNServiceDynaItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BNServiceDynaItemView(Context context) {
        this(context, null);
        context.getClass();
    }

    /* JADX INFO: renamed from: a */
    private final void m35667a() {
        C7080b.m37783a(getContext(), C4662R.layout.nsdk_layout_hw_service_dyna_panel, this, true);
        View viewFindViewById = findViewById(C4662R.id.f22268bg);
        viewFindViewById.getClass();
        setBgImg((ViewGroup) viewFindViewById);
        View viewFindViewById2 = findViewById(C4662R.id.textView);
        viewFindViewById2.getClass();
        setTextView((TextView) viewFindViewById2);
        View viewFindViewById3 = findViewById(C4662R.id.icon);
        viewFindViewById3.getClass();
        setIconImg((ImageView) viewFindViewById3);
    }
}
