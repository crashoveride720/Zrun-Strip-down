package com.baidu.navisdk.module.newguide.widgets;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.widgets.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5195a extends RecyclerView.AbstractC1133o {

    /* JADX INFO: renamed from: a */
    private final int f25327a;

    /* JADX INFO: renamed from: b */
    private final int f25328b;

    /* JADX INFO: renamed from: c */
    private final int f25329c;

    public C5195a(int i10, int i11, int i12) {
        this.f25327a = i10;
        this.f25328b = i11;
        this.f25329c = i12;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1133o
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.C1116a0 c1116a0) {
        int i10;
        int i11;
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        int i12 = this.f25327a;
        if (childAdapterPosition % i12 > 0 && (i11 = this.f25329c) > 0) {
            rect.left = i11;
        }
        if (childAdapterPosition < i12 || (i10 = this.f25328b) <= 0) {
            return;
        }
        rect.top = i10;
    }
}
