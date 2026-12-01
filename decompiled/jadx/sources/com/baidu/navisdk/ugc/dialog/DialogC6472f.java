package com.baidu.navisdk.ugc.dialog;

import android.content.Context;
import com.baidu.navisdk.asr.C4338e;
import com.baidu.navisdk.carlife.common.DialogC4521a;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.interfaces.pronavi.AbstractC4714b;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.dialog.f */
/* JADX INFO: loaded from: classes2.dex */
public class DialogC6472f extends DialogC4521a {

    /* JADX INFO: renamed from: a */
    boolean f29903a;

    /* JADX INFO: renamed from: b */
    boolean f29904b;

    public DialogC6472f(Context context, int i10) {
        super(context, i10);
        this.f29903a = true;
        this.f29904b = true;
    }

    @Override // com.baidu.navisdk.carlife.common.DialogC4521a, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        if (this.f29903a && this.f29904b) {
            C4338e.m19198E().m19240c(true);
        }
        super.dismiss();
    }

    @Override // com.baidu.navisdk.carlife.common.DialogC4521a, android.app.Dialog
    public void show() {
        boolean zM19258s = C4338e.m19198E().m19258s();
        this.f29904b = zM19258s;
        if (this.f29903a && zM19258s) {
            AbstractC4714b abstractC4714bM21157g = C4678c.m21147p().m21157g();
            if (abstractC4714bM21157g != null && !abstractC4714bM21157g.mo21251y0()) {
                C4338e.m19198E().m19241d();
            }
            C4338e.m19198E().m19240c(false);
        }
        super.show();
    }
}
