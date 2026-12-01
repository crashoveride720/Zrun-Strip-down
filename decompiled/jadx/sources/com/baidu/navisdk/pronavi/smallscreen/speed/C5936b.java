package com.baidu.navisdk.pronavi.smallscreen.speed;

import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import com.baidu.navisdk.comapi.routeguide.RouteGuideParams;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.speed.C6357b;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.smallscreen.speed.b */
/* JADX INFO: loaded from: classes2.dex */
public class C5936b extends C6357b {
    static {
        new a(null);
    }

    public /* synthetic */ C5936b(C5978b c5978b, AttributeSet attributeSet, int i10, int i11, C15509j c15509j) {
        this(c5978b, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.speed.base.C6358a
    /* JADX INFO: renamed from: a */
    public void mo28867a(C5978b c5978b) {
        c5978b.getClass();
        c5978b.m26176A().mo26159a(c5978b.mo20774a(), getLayoutId(), this, true, RouteGuideParams.RGKey.AssistInfo.Speed);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.speed.base.C6358a
    public int getDefaultSpeedSize() {
        return getUiContext().m26176A().mo26157a(RouteGuideParams.RGKey.AssistInfo.Speed, C4662R.dimen.nsdk_rg_ss_2d_speed_text_size);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.speed.C6357b, com.baidu.navisdk.pronavi.p154ui.speed.base.C6358a
    public int getLayoutId() {
        return C4662R.layout.bnav_layout_rg_ss_2d_speed_view;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.smallscreen.speed.b$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5936b(C5978b c5978b, AttributeSet attributeSet, int i10) {
        super(c5978b, attributeSet, i10);
        c5978b.getClass();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.speed.C6357b, com.baidu.navisdk.pronavi.p154ui.speed.base.C6358a
    /* JADX INFO: renamed from: a */
    public int mo28875a(boolean z10) {
        return C4662R.drawable.bnav_ss_common_speed_bg;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.speed.base.C6358a
    /* JADX INFO: renamed from: a */
    public void mo28878a(TextView textView, int i10) {
        textView.getClass();
        getUiContext().m26176A().mo26167a(textView, i10);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.speed.base.C6358a
    /* JADX INFO: renamed from: a */
    public void mo28877a(View view, int i10) {
        view.getClass();
        getUiContext().m26176A().mo26164a(view, i10);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.speed.base.C6358a
    /* JADX INFO: renamed from: a */
    public void mo28876a(View view) {
        view.getClass();
        getUiContext().m26176A().mo26163a(view);
    }
}
