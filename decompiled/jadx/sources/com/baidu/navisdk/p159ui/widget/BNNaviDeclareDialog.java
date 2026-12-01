package com.baidu.navisdk.p159ui.widget;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.baidu.mapframework.app.fpstack.Page;
import com.baidu.navisdk.carlife.common.DialogC4521a;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4666b;

/* JADX INFO: loaded from: classes3.dex */
public abstract class BNNaviDeclareDialog extends DialogC4521a {
    private BNDeclareClickListener mBNDeclareClickListener;

    public interface BNDeclareClickListener {
        void clickAgree();

        void clickDisAgree();
    }

    public BNNaviDeclareDialog(Context context) {
        super(context, C4662R.style.BNCommonFullScreen);
        View viewCreateView = createView(context);
        setContentView(viewCreateView);
        changeFullScreenStatus();
        viewCreateView.findViewById(C4662R.id.bnav_declare_agree).setOnClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.ui.widget.BNNaviDeclareDialog.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (BNNaviDeclareDialog.this.mBNDeclareClickListener != null) {
                    BNNaviDeclareDialog.this.mBNDeclareClickListener.clickAgree();
                }
            }
        });
        viewCreateView.findViewById(C4662R.id.bnav_declare_disagree).setOnClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.ui.widget.BNNaviDeclareDialog.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (BNNaviDeclareDialog.this.mBNDeclareClickListener != null) {
                    BNNaviDeclareDialog.this.mBNDeclareClickListener.clickDisAgree();
                }
            }
        });
    }

    private void changeFullScreenStatus() {
        getWindow().setStatusBarColor(statusBarColor());
        if (!supportFullScreen()) {
            getWindow().getDecorView().setSystemUiVisibility(256);
            C4666b.m21006a(getWindow(), false);
        } else {
            getWindow().getDecorView().setSystemUiVisibility(1280);
            C4666b.m21006a(getWindow(), pageStyle() != Page.PageStyle.BLACK);
            getWindow().addFlags(Integer.MIN_VALUE);
            getWindow().setStatusBarColor(statusBarColor());
        }
    }

    private View createView(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(C4662R.layout.bnav_declare_dialog, (ViewGroup) null);
        ViewGroup viewGroup = (ViewGroup) viewInflate.findViewById(C4662R.id.bnav_declare_scrollview);
        View viewOnCreateView = onCreateView(context, viewGroup);
        if (viewOnCreateView != null) {
            viewGroup.addView(viewOnCreateView);
        }
        return viewInflate;
    }

    private Page.PageStyle pageStyle() {
        return Page.PageStyle.WHITE;
    }

    private int statusBarColor() {
        return supportFullScreen() ? 0 : -16777216;
    }

    private boolean supportFullScreen() {
        return true;
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
    }

    public abstract View onCreateView(Context context, ViewGroup viewGroup);

    public void setBNDeclareClickListener(BNDeclareClickListener bNDeclareClickListener) {
        this.mBNDeclareClickListener = bNDeclareClickListener;
    }
}
