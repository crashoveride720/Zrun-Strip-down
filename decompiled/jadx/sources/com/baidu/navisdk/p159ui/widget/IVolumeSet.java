package com.baidu.navisdk.p159ui.widget;

/* JADX INFO: loaded from: classes3.dex */
public interface IVolumeSet {
    int getProgress();

    int getProgressMax();

    void progressAdd();

    void progressSet(int i10);

    void progressSetMax(int i10);

    void progressSubtract();

    void setVolumeChangeListaner(BNVolumeSetView.ProgressChangeListaner progressChangeListaner);
}
