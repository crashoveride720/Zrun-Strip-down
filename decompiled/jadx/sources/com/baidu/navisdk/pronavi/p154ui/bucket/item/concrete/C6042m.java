package com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete;

import android.util.Size;
import androidx.lifecycle.LifecycleOwner;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.bucket.config.C6002c;
import com.baidu.navisdk.pronavi.p154ui.bucket.item.C6006b;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.bucket.item.concrete.m */
/* JADX INFO: loaded from: classes2.dex */
public final class C6042m extends C6006b {
    public C6042m(C5978b c5978b, C6002c c6002c, LifecycleOwner lifecycleOwner) {
        super(c5978b, c6002c, C4662R.drawable.nsdk_baidu_map_logo, 0, null);
    }

    /* JADX INFO: renamed from: A */
    private final Size m29441A() {
        return new Size(this.f28270a.m26176A().mo26170b(C4662R.dimen.nsdk_rg_logo_view_width), this.f28270a.m26176A().mo26170b(C4662R.dimen.nsdk_rg_logo_view_height));
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: b */
    public int mo28705b(int i10, int i11) {
        return this.f28270a.m26176A().mo26170b(C4662R.dimen.nsdk_rg_screen_common_right_margin);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.C6006b
    /* JADX INFO: renamed from: d */
    public Size mo29279d(int i10) {
        return m29441A();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.C6006b
    /* JADX INFO: renamed from: e */
    public Size mo29280e(int i10) {
        return m29441A();
    }
}
