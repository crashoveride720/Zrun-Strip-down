package com.baidu.navisdk.module.future.panel.histrogram;

import android.content.Context;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import androidx.recyclerview.widget.C1171p;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.navisdk.util.common.LogUtil;

/* JADX INFO: loaded from: classes2.dex */
public class FutureTripLinearLayoutManager extends LinearLayoutManager {

    /* JADX INFO: renamed from: a */
    private InterfaceC5085b f24542a;

    /* JADX INFO: renamed from: com.baidu.navisdk.module.future.panel.histrogram.FutureTripLinearLayoutManager$a */
    public class C5084a extends C1171p {
        public C5084a(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.C1171p
        public float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
            if (FutureTripLinearLayoutManager.this.f24542a == null || !FutureTripLinearLayoutManager.this.f24542a.m23392b()) {
                return super.calculateSpeedPerPixel(displayMetrics);
            }
            if (LogUtil.LOGGABLE && FutureTripLinearLayoutManager.this.f24542a.m23391a() <= 1.0f) {
                LogUtil.m37974e("calculateSpeedPerPixel", "你确定设置为这样快速的么");
            }
            return super.calculateSpeedPerPixel(displayMetrics) * FutureTripLinearLayoutManager.this.f24542a.m23391a();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.future.panel.histrogram.FutureTripLinearLayoutManager$b */
    public interface InterfaceC5085b {
        /* JADX INFO: renamed from: a */
        float m23391a();

        /* JADX INFO: renamed from: b */
        boolean m23392b();
    }

    public FutureTripLinearLayoutManager(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.C1116a0 c1116a0, int i10) {
        C5084a c5084a = new C5084a(recyclerView.getContext());
        c5084a.setTargetPosition(i10);
        startSmoothScroll(c5084a);
    }
}
