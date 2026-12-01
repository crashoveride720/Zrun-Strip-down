package com.jieli.jl_filebrowse.interfaces.lrc;

/* JADX INFO: loaded from: classes4.dex */
public interface LrcReadObserver {
    void onLrcReadFailed(int i10);

    void onLrcReadStart();

    void onLrcReadStop(String str);
}
