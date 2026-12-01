package com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete;

import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.pronavi.data.p138vm.C5565n;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.bucket.config.C6002c;
import com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a;
import com.baidu.navisdk.pronavi.p154ui.bucket.item.C6006b;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.bucket.item.concrete.e */
/* JADX INFO: loaded from: classes2.dex */
public class C6019e extends C6006b {

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.bucket.item.concrete.e$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C5565n c5565n = (C5565n) ((AbstractC6005a) C6019e.this).f28270a.mo25969c(C5565n.class);
            if (c5565n == null || !c5565n.m27105f()) {
                return;
            }
            C6019e.this.m29349A();
        }
    }

    public C6019e(C5978b c5978b, C6002c c6002c, LifecycleOwner lifecycleOwner) {
        super(c5978b, c6002c, C4662R.drawable.nsdk_drawable_anolog_play, lifecycleOwner);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A */
    public void m29349A() {
        C5565n c5565n = (C5565n) this.f28270a.mo25969c(C5565n.class);
        if (c5565n != null ? c5565n.m27104e() : true) {
            m29281f(C4662R.drawable.nsdk_drawable_anolog_pause);
        } else {
            m29281f(C4662R.drawable.nsdk_drawable_anolog_play);
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.C6006b, com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: c */
    public int mo28706c(int i10) {
        return (this.f28270a.m26184I() && BNSettingManager.isAnalogSwitchButtonVisible()) ? 0 : 8;
    }

    @Override // com.baidu.navisdk.p159ui.widget.bucket.BNBucketItem
    public View.OnClickListener getOnClickListener() {
        return new a();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: m */
    public boolean mo29270m() {
        return true;
    }

    @Override // com.baidu.navisdk.p159ui.widget.bucket.BNBucketItem
    public void onVisibleChange(int i10) {
        super.onVisibleChange(i10);
        if (i10 == 0) {
            m29349A();
        }
    }
}
