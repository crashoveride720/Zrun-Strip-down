package com.baidu.navisdk.ugc.dialog;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import com.baidu.navisdk.embed.C4662R;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.dialog.e */
/* JADX INFO: loaded from: classes2.dex */
public class DialogC6471e extends DialogC6472f {

    /* JADX INFO: renamed from: c */
    private View f29902c;

    public DialogC6471e(Activity activity, View view, int i10) {
        super(activity, C4662R.style.UgcPreviewPicDialog);
        this.f29903a = i10 == 2 || i10 == 4;
        this.f29902c = view;
        setContentView(view);
    }

    @Override // com.baidu.navisdk.ugc.dialog.DialogC6472f, com.baidu.navisdk.carlife.common.DialogC4521a, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        View view = this.f29902c;
        if (view != null && (view.getParent() instanceof ViewGroup)) {
            ((ViewGroup) this.f29902c.getParent()).removeView(this.f29902c);
        }
        this.f29902c = null;
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        super.onBackPressed();
    }

    @Override // com.baidu.navisdk.ugc.dialog.DialogC6472f, com.baidu.navisdk.carlife.common.DialogC4521a, android.app.Dialog
    public void show() {
        super.show();
    }
}
