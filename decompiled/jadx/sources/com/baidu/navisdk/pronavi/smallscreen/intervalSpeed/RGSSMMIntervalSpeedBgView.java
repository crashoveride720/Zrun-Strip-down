package com.baidu.navisdk.pronavi.smallscreen.intervalSpeed;

import android.content.Context;
import android.util.AttributeSet;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.adapter.p160i.InterfaceC6638b;
import com.baidu.navisdk.p159ui.speed.interval.RGMMIntervalSpeedBgView;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.jar.style.DimenAttr;
import com.baidu.navisdk.util.jar.style.DimenCommonView;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes2.dex */
public final class RGSSMMIntervalSpeedBgView extends RGMMIntervalSpeedBgView {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGSSMMIntervalSpeedBgView(Context context, AttributeSet attributeSet, int i10, C5978b c5978b) {
        super(context, attributeSet, i10);
        context.getClass();
        if (attributeSet != null) {
            attributeSet = c5978b == null ? null : attributeSet;
            if (attributeSet != null) {
                int attributeCount = attributeSet.getAttributeCount();
                for (int i11 = 0; i11 < attributeCount; i11++) {
                    String attributeName = attributeSet.getAttributeName(i11);
                    String attributeValue = attributeSet.getAttributeValue(i11);
                    if (C15526s.m79938b(attributeName, "nsdk_maxSize")) {
                        attributeName.getClass();
                        this.f34482a = m28859a(attributeName, attributeValue, c5978b, C4662R.dimen.nsdk_rg_ss_interval_speed_view_height);
                    } else if (C15526s.m79938b(attributeName, "nsdk_minSize")) {
                        attributeName.getClass();
                        this.f34483b = m28859a(attributeName, attributeValue, c5978b, C4662R.dimen.nsdk_rg_ss_interval_speed_view_width);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private final int m28859a(String str, String str2, C5978b c5978b, int i10) {
        InterfaceC6638b interfaceC6638bM26176A;
        int targetDimen = (int) DimenCommonView.Companion.getTargetDimen(DimenAttr.Companion.createDimenAttr$default(DimenAttr.Companion, str, str2, null, 4, null), (c5978b == null || (interfaceC6638bM26176A = c5978b.m26176A()) == null) ? null : interfaceC6638bM26176A.mo26161a(), "interval_speed");
        return targetDimen > 0 ? targetDimen : m28858a(c5978b, i10);
    }

    /* JADX INFO: renamed from: a */
    private final int m28858a(C5978b c5978b, int i10) {
        InterfaceC6638b interfaceC6638bM26176A;
        return (c5978b == null || (interfaceC6638bM26176A = c5978b.m26176A()) == null) ? JarUtils.getResources().getDimensionPixelOffset(i10) : interfaceC6638bM26176A.mo26170b(i10);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RGSSMMIntervalSpeedBgView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    public /* synthetic */ RGSSMMIntervalSpeedBgView(Context context, AttributeSet attributeSet, int i10, C5978b c5978b, int i11, C15509j c15509j) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10, c5978b);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RGSSMMIntervalSpeedBgView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ RGSSMMIntervalSpeedBgView(Context context, AttributeSet attributeSet, int i10, int i11, C15509j c15509j) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RGSSMMIntervalSpeedBgView(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, null);
        context.getClass();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public RGSSMMIntervalSpeedBgView(C5978b c5978b, AttributeSet attributeSet) {
        c5978b.getClass();
        Context contextMo20774a = c5978b.mo20774a();
        contextMo20774a.getClass();
        this(contextMo20774a, attributeSet, 0, c5978b);
    }
}
