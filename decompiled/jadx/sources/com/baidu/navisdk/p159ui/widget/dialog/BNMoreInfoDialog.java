package com.baidu.navisdk.p159ui.widget.dialog;

import android.app.Activity;
import android.app.Dialog;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ScrollView;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.navisdk.util.jar.JarUtils;

/* JADX INFO: loaded from: classes3.dex */
public final class BNMoreInfoDialog extends Dialog {
    private View mCloseView;
    private TextView mContent;
    private View mLayout;
    private final ScrollView mScrollView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BNMoreInfoDialog(Activity activity) {
        super(activity, C4662R.style.BNDialog);
        activity.getClass();
        View viewInflate = JarUtils.inflate(activity, C4662R.layout.nsdk_layout_description_dialog, null);
        viewInflate.getClass();
        this.mLayout = viewInflate;
        View viewFindViewById = viewInflate.findViewById(C4662R.id.close_icon);
        viewFindViewById.getClass();
        this.mCloseView = viewFindViewById;
        View viewFindViewById2 = this.mLayout.findViewById(C4662R.id.description_detail_content);
        viewFindViewById2.getClass();
        this.mContent = (TextView) viewFindViewById2;
        View viewFindViewById3 = this.mLayout.findViewById(C4662R.id.description_scrollview);
        viewFindViewById3.getClass();
        ScrollView scrollView = (ScrollView) viewFindViewById3;
        this.mScrollView = scrollView;
        setContentView(this.mLayout);
        Window window = getWindow();
        if (window != null) {
            window.setGravity(80);
        }
        Window window2 = getWindow();
        WindowManager.LayoutParams attributes = window2 != null ? window2.getAttributes() : null;
        if (attributes != null) {
            attributes.width = -1;
        }
        Window window3 = getWindow();
        WindowManager.LayoutParams attributes2 = window3 != null ? window3.getAttributes() : null;
        if (attributes2 != null) {
            attributes2.windowAnimations = C4662R.anim.nsdk_anim_dialog_slide_in_from_bottom;
        }
        final ViewTreeObserver viewTreeObserver = scrollView.getViewTreeObserver();
        viewTreeObserver.addOnDrawListener(new ViewTreeObserver.OnDrawListener() { // from class: com.baidu.navisdk.ui.widget.dialog.BNMoreInfoDialog.1
            @Override // android.view.ViewTreeObserver.OnDrawListener
            public void onDraw() {
                int measuredHeight = BNMoreInfoDialog.this.getMContent().getMeasuredHeight();
                ViewGroup.LayoutParams layoutParams = BNMoreInfoDialog.this.getMScrollView().getLayoutParams();
                int iDip2px = ScreenUtil.getInstance().dip2px(290);
                if (measuredHeight < iDip2px) {
                    layoutParams.height = measuredHeight;
                } else {
                    layoutParams.height = iDip2px;
                }
                BNMoreInfoDialog.this.getMScrollView().setLayoutParams(layoutParams);
                if (viewTreeObserver.isAlive()) {
                    viewTreeObserver.removeOnDrawListener(this);
                }
            }
        });
        this.mCloseView.setOnClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.ui.widget.dialog.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BNMoreInfoDialog.m99658_init_$lambda0(this.f34607a, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: _init_$lambda-0, reason: not valid java name */
    public static final void m99658_init_$lambda0(BNMoreInfoDialog bNMoreInfoDialog, View view) {
        bNMoreInfoDialog.getClass();
        bNMoreInfoDialog.hide();
    }

    public final View getMCloseView() {
        return this.mCloseView;
    }

    public final TextView getMContent() {
        return this.mContent;
    }

    public final View getMLayout() {
        return this.mLayout;
    }

    public final ScrollView getMScrollView() {
        return this.mScrollView;
    }

    public final void setCloseClickEvent(View.OnClickListener onClickListener) {
        onClickListener.getClass();
        this.mCloseView.setOnClickListener(onClickListener);
    }

    public final void setContent(String str) {
        str.getClass();
        this.mContent.setText(str);
    }

    public final void setMCloseView(View view) {
        view.getClass();
        this.mCloseView = view;
    }

    public final void setMContent(TextView textView) {
        textView.getClass();
        this.mContent = textView;
    }

    public final void setMLayout(View view) {
        view.getClass();
        this.mLayout = view;
    }
}
