package com.baidu.navisdk.p159ui.widget;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.baidu.navisdk.carlife.common.DialogC4521a;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.jar.JarUtils;

/* JADX INFO: loaded from: classes3.dex */
public class NewerGuideDialog extends DialogC4521a {
    private static final int HIGHT_VIEW_ID = 1;
    private RelativeLayout mContent;
    private Activity mContext;
    private ImageView mInfoImageView;

    public NewerGuideDialog(Activity activity) {
        super(activity, C4662R.style.BNDialog);
        View viewInflate = JarUtils.inflate(activity, C4662R.layout.nsdk_layout_newer_guide_dialog, null);
        setContentView(viewInflate);
        this.mContent = (RelativeLayout) viewInflate.findViewById(C4662R.id.content);
        this.mInfoImageView = (ImageView) viewInflate.findViewById(C4662R.id.infor_imageview);
        getWindow().setLayout(-1, -1);
        this.mContext = activity;
        viewInflate.setOnClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.ui.widget.NewerGuideDialog.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                NewerGuideDialog.this.dissmss();
            }
        });
    }

    public NewerGuideDialog addHighLightView(View view, int i10, boolean z10) {
        try {
            Rect rect = new Rect();
            view.getGlobalVisibleRect(rect);
            ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(view.getLayoutParams());
            Rect rect2 = new Rect();
            this.mContext.getWindow().getDecorView().getWindowVisibleDisplayFrame(rect2);
            LogUtil.m37974e("NewER", "status bar height2=" + rect2.top);
            marginLayoutParams.setMargins(rect.left, rect.top - rect2.top, 0, 0);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(marginLayoutParams);
            layoutParams.addRule(10);
            layoutParams.addRule(9);
            ImageView imageView = new ImageView(this.mContext);
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(rect.right - rect.left, rect.bottom - rect.top, Bitmap.Config.ARGB_8888);
            view.draw(new Canvas(bitmapCreateBitmap));
            imageView.setImageBitmap(bitmapCreateBitmap);
            imageView.setId(1);
            RelativeLayout relativeLayout = this.mContent;
            if (relativeLayout != null) {
                relativeLayout.addView(imageView, layoutParams);
            }
            this.mInfoImageView.setBackgroundDrawable(JarUtils.getResources().getDrawable(i10));
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
            if (z10) {
                layoutParams2.addRule(3, 1);
            } else {
                layoutParams2.addRule(2, 1);
            }
            layoutParams2.addRule(5, 1);
            this.mInfoImageView.setLayoutParams(layoutParams2);
            RelativeLayout relativeLayout2 = this.mContent;
            if (relativeLayout2 != null) {
                relativeLayout2.requestLayout();
                this.mContent.invalidate();
            }
        } catch (Exception unused) {
        }
        return this;
    }

    public void dissmss() {
        dismiss();
    }
}
