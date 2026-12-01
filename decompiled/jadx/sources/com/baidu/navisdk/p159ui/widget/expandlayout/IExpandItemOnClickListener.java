package com.baidu.navisdk.p159ui.widget.expandlayout;

import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public interface IExpandItemOnClickListener {

    public static final class DefaultImpls {
        public static boolean onClickTopFixedItem(IExpandItemOnClickListener iExpandItemOnClickListener, View view) {
            view.getClass();
            return false;
        }
    }

    void onClickBottomFixedItem(String str, View view);

    void onClickDynamicItem(String str, View view);

    boolean onClickTopFixedItem(View view);
}
