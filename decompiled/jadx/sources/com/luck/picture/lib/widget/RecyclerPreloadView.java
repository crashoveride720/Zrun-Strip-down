package com.luck.picture.lib.widget;

import android.content.Context;
import android.util.AttributeSet;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.p057b.p060c.p061a.C3552j;
import vi.InterfaceC19524i;

/* JADX INFO: loaded from: classes2.dex */
public class RecyclerPreloadView extends RecyclerView {

    /* JADX INFO: renamed from: a */
    public boolean f66060a;

    /* JADX INFO: renamed from: b */
    public boolean f66061b;

    /* JADX INFO: renamed from: c */
    public int f66062c;

    /* JADX INFO: renamed from: d */
    public int f66063d;

    /* JADX INFO: renamed from: e */
    public int f66064e;

    /* JADX INFO: renamed from: f */
    public InterfaceC19524i f66065f;

    public RecyclerPreloadView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f66060a = false;
        this.f66061b = false;
        this.f66064e = 1;
    }

    public int getFirstVisiblePosition() {
        return this.f66062c;
    }

    public int getLastVisiblePosition() {
        return this.f66063d;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void onScrollStateChanged(int i10) {
        super.onScrollStateChanged(i10);
        if (i10 == 0 || i10 == 1) {
            RecyclerView.AbstractC1134p layoutManager = getLayoutManager();
            if (layoutManager instanceof GridLayoutManager) {
                GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
                this.f66062c = gridLayoutManager.findFirstVisibleItemPosition();
                this.f66063d = gridLayoutManager.findLastVisibleItemPosition();
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void onScrolled(int i10, int i11) {
        super.onScrolled(i10, i11);
        if (this.f66065f == null || !this.f66061b) {
            return;
        }
        RecyclerView.AbstractC1134p layoutManager = getLayoutManager();
        if (layoutManager == null) {
            C3552j.m15396a("LayoutManager is null,Please check it!");
            return;
        }
        RecyclerView.AbstractC1126h adapter = getAdapter();
        if (adapter == null) {
            C3552j.m15396a("Adapter is null,Please check it!");
            return;
        }
        if (layoutManager instanceof GridLayoutManager) {
            GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
            if (gridLayoutManager.findLastVisibleItemPosition() / gridLayoutManager.m5837o() >= (adapter.getItemCount() / gridLayoutManager.m5837o()) - this.f66064e) {
                if (this.f66060a) {
                    if (i11 == 0) {
                        this.f66060a = false;
                        return;
                    }
                    return;
                } else {
                    this.f66065f.mo63426i();
                    if (i11 > 0) {
                        this.f66060a = true;
                        return;
                    }
                    return;
                }
            }
        }
        this.f66060a = false;
    }

    public void setEnabledLoadMore(boolean z10) {
        this.f66061b = z10;
    }

    public void setOnRecyclerViewPreloadListener(InterfaceC19524i interfaceC19524i) {
        this.f66065f = interfaceC19524i;
    }

    public void setReachBottomRow(int i10) {
        if (i10 < 1) {
            i10 = 1;
        }
        this.f66064e = i10;
    }
}
