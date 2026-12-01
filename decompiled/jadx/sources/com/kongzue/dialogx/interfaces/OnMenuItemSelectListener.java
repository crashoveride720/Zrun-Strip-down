package com.kongzue.dialogx.interfaces;

/* JADX INFO: loaded from: classes2.dex */
public abstract class OnMenuItemSelectListener<D> implements OnMenuItemClickListener<D> {
    @Override // com.kongzue.dialogx.interfaces.OnMenuItemClickListener
    @Deprecated
    public boolean onClick(D d10, CharSequence charSequence, int i10) {
        return true;
    }

    public void onMultiItemSelect(D d10, CharSequence[] charSequenceArr, int[] iArr) {
    }

    public void onOneItemSelect(D d10, CharSequence charSequence, int i10, boolean z10) {
    }
}
