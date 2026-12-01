package com.baidu.navisdk.p159ui.widget.ptrrecyclerview;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.AbstractC1122d0;

/* JADX INFO: loaded from: classes3.dex */
public class PtrrvBaseAdapter<VH extends RecyclerView.AbstractC1122d0> extends RecyclerView.AbstractC1126h<VH> {
    public static final int TYPE_HEADER = 0;
    public static final int TYPE_HISVIDEO = 1;
    public static final int TYPE_MESSAGE = 2;
    protected Context mContext;
    protected int mCount = 0;

    public PtrrvBaseAdapter(Context context) {
        this.mContext = context;
    }

    public Object getItem(int i10) {
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    public int getItemCount() {
        return this.mCount;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    public void onBindViewHolder(VH vh2, int i10) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    public VH onCreateViewHolder(ViewGroup viewGroup, int i10) {
        return null;
    }
}
