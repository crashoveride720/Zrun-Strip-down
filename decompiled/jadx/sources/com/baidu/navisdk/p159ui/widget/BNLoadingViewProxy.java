package com.baidu.navisdk.p159ui.widget;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes3.dex */
public class BNLoadingViewProxy {

    public interface LoadingProxy {
        public static final int LOADING_TYPE_DEFAULT = 1;
        public static final int LOADING_TYPE_DIALOG = 2;

        View getLoadingView();

        void onLoadingEnd(int i10, boolean z10, ViewGroup viewGroup, ViewActionListener viewActionListener);

        void onLoadingStart(int i10, ViewGroup viewGroup);
    }

    public interface ViewActionListener {
        public static final int ACTION_RETRY = 1;

        void onAction(int i10);
    }
}
