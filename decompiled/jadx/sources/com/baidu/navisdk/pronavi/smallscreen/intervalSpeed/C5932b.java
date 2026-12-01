package com.baidu.navisdk.pronavi.smallscreen.intervalSpeed;

import android.util.AttributeSet;
import android.view.View;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.speed.helper.C6364c;
import com.baidu.navisdk.pronavi.p154ui.speed.helper.InterfaceC6366e;
import com.baidu.navisdk.pronavi.smallscreen.speed.C5937c;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.smallscreen.intervalSpeed.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C5932b extends C5937c {
    public /* synthetic */ C5932b(C5978b c5978b, AttributeSet attributeSet, int i10, int i11, C15509j c15509j) {
        this(c5978b, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    @Override // com.baidu.navisdk.pronavi.smallscreen.speed.C5937c, com.baidu.navisdk.pronavi.p154ui.speed.base.C6358a
    /* JADX INFO: renamed from: a */
    public void mo28867a(C5978b c5978b) {
        c5978b.getClass();
        c5978b.m26176A().mo26159a(c5978b.mo20774a(), getLayoutId(), this, true, "interval_speed");
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.speed.base.C6358a
    public InterfaceC6366e getRealAnimationHelper() {
        View mInnerView = getMInnerView();
        mInnerView.getClass();
        return new C6364c(this, mInnerView);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5932b(C5978b c5978b, AttributeSet attributeSet, int i10) {
        super(c5978b, attributeSet, i10);
        c5978b.getClass();
    }
}
