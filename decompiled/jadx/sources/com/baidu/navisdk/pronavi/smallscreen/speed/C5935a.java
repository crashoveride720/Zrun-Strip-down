package com.baidu.navisdk.pronavi.smallscreen.speed;

import android.util.AttributeSet;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6860d;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.smallscreen.speed.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5935a extends C6860d {
    static {
        new a(null);
    }

    public /* synthetic */ C5935a(C5978b c5978b, AttributeSet attributeSet, int i10, int i11, C15509j c15509j) {
        this(c5978b, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6860d
    /* JADX INFO: renamed from: a */
    public void mo28873a(int i10, int i11) {
        TextView mRangeView = getMRangeView();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(i10);
        sb2.append('~');
        sb2.append(i11);
        mRangeView.setText(sb2.toString());
        if (getMRangeView().getText().length() > 5) {
            getMRangeView().setTextSize(0, mo28872a(C4662R.dimen.nsdk_rg_ss_navi_dimens_18dp));
        } else {
            getMRangeView().setTextSize(0, mo28872a(C4662R.dimen.nsdk_rg_ss_navi_dimens_20dp));
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6860d
    public int getLayoutId() {
        return C4662R.layout.nsdk_layout_rg_ss_smart_traffic_green_light_speed_view;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.smallscreen.speed.a$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5935a(C5978b c5978b, AttributeSet attributeSet, int i10) {
        super(c5978b, attributeSet, i10);
        c5978b.getClass();
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6860d
    /* JADX INFO: renamed from: a */
    public void mo28874a(C5978b c5978b) {
        c5978b.getClass();
        c5978b.m26176A().mo26159a(c5978b.mo20774a(), getLayoutId(), this, true, "ace_speed");
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6860d
    /* JADX INFO: renamed from: a */
    public int mo28872a(int i10) {
        return getUiContext().m26176A().mo26157a("ace_speed", i10);
    }
}
