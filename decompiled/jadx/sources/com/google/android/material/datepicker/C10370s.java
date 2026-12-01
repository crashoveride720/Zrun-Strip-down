package com.google.android.material.datepicker;

import android.content.Context;
import android.util.DisplayMetrics;
import androidx.recyclerview.widget.C1171p;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: renamed from: com.google.android.material.datepicker.s */
/* JADX INFO: loaded from: classes4.dex */
public class C10370s extends LinearLayoutManager {

    /* JADX INFO: renamed from: com.google.android.material.datepicker.s$a */
    public class a extends C1171p {
        public a(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.C1171p
        public float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
            return 100.0f / displayMetrics.densityDpi;
        }
    }

    public C10370s(Context context, int i10, boolean z10) {
        super(context, i10, z10);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.C1116a0 c1116a0, int i10) {
        a aVar = new a(recyclerView.getContext());
        aVar.setTargetPosition(i10);
        startSmoothScroll(aVar);
    }
}
