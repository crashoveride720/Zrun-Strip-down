package com.baidu.navisdk.p159ui.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes3.dex */
public class BNLoadingView extends RelativeLayout {
    public static final int LOAD_END = 2;
    public static final int LOAD_FAILE = 3;
    public static final int LOAD_START = 1;
    private RelativeLayout mLoadFailTab;
    private RelativeLayout mLoadStartTab;
    private TextView mLoadText;
    private BNResultErrorView mRouteErrorView;

    @Retention(RetentionPolicy.SOURCE)
    public @interface LoadStatus {
    }

    public BNLoadingView(Context context) {
        super(context);
        this.mLoadStartTab = null;
        this.mLoadFailTab = null;
        this.mRouteErrorView = null;
        this.mLoadText = null;
        initView(context);
    }

    private void initView(Context context) {
        LayoutInflater.from(context).inflate(C4662R.layout.nsdk_layout_rr_route_loading, (ViewGroup) this, true);
        this.mLoadStartTab = (RelativeLayout) findViewById(C4662R.id.load_plan_start);
        this.mLoadFailTab = (RelativeLayout) findViewById(C4662R.id.load_plan_result);
        this.mRouteErrorView = (BNResultErrorView) findViewById(C4662R.id.route_error_view);
        this.mLoadText = (TextView) findViewById(C4662R.id.load_text);
    }

    private void setMapClickable(boolean z10) {
        RelativeLayout relativeLayout = this.mLoadStartTab;
        if (relativeLayout != null) {
            if (z10) {
                relativeLayout.setOnClickListener(null);
            } else {
                relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.ui.widget.BNLoadingView.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                    }
                });
            }
        }
    }

    public void resetBottomLoadtab(int i10) {
        if (i10 == 1) {
            setVisibility(0);
            RelativeLayout relativeLayout = this.mLoadStartTab;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(0);
            }
            RelativeLayout relativeLayout2 = this.mLoadFailTab;
            if (relativeLayout2 != null) {
                relativeLayout2.setVisibility(8);
            }
            TextView textView = this.mLoadText;
            if (textView != null) {
                textView.setVisibility(8);
            }
            setMapClickable(false);
            return;
        }
        if (i10 == 3) {
            setVisibility(0);
            RelativeLayout relativeLayout3 = this.mLoadStartTab;
            if (relativeLayout3 != null) {
                relativeLayout3.setVisibility(8);
            }
            RelativeLayout relativeLayout4 = this.mLoadFailTab;
            if (relativeLayout4 != null) {
                relativeLayout4.setVisibility(0);
            }
            TextView textView2 = this.mLoadText;
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
            setMapClickable(true);
            return;
        }
        if (i10 == 2) {
            setVisibility(8);
            RelativeLayout relativeLayout5 = this.mLoadStartTab;
            if (relativeLayout5 != null) {
                relativeLayout5.setVisibility(8);
            }
            RelativeLayout relativeLayout6 = this.mLoadFailTab;
            if (relativeLayout6 != null) {
                relativeLayout6.setVisibility(8);
            }
            TextView textView3 = this.mLoadText;
            if (textView3 != null) {
                textView3.setVisibility(8);
            }
            setMapClickable(true);
        }
    }

    public void setErrorRepeatBtnListener(View.OnClickListener onClickListener) {
        BNResultErrorView bNResultErrorView = this.mRouteErrorView;
        if (bNResultErrorView != null) {
            bNResultErrorView.setRepeatButtonListener(onClickListener);
        }
    }

    public void setErrorViewText(String str, String str2, boolean z10) {
        if (this.mRouteErrorView != null) {
            if (TextUtils.isEmpty(str2)) {
                str2 = "重试";
            }
            this.mRouteErrorView.setText(str);
            this.mRouteErrorView.setRepeatText(str2);
            BNResultErrorView bNResultErrorView = this.mRouteErrorView;
            if (z10) {
                bNResultErrorView.setmRepeatButtonVisible();
            } else {
                bNResultErrorView.setmRepeatButtonGone();
            }
        }
    }

    public void setLoadingText(String str) {
        if (this.mLoadText == null) {
            return;
        }
        boolean zIsEmpty = TextUtils.isEmpty(str);
        TextView textView = this.mLoadText;
        if (zIsEmpty) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
            this.mLoadText.setText(str);
        }
    }

    public BNLoadingView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mLoadStartTab = null;
        this.mLoadFailTab = null;
        this.mRouteErrorView = null;
        this.mLoadText = null;
        initView(context);
    }

    public BNLoadingView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.mLoadStartTab = null;
        this.mLoadFailTab = null;
        this.mRouteErrorView = null;
        this.mLoadText = null;
        initView(context);
    }

    public void setErrorViewText(String str, boolean z10) {
        setErrorViewText(str, "重试", z10);
    }
}
