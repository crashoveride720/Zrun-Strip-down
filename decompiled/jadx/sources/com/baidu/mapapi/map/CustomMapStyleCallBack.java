package com.baidu.mapapi.map;

/* JADX INFO: loaded from: classes2.dex */
public interface CustomMapStyleCallBack {
    boolean onCustomMapStyleLoadFailed(int i10, String str, String str2);

    boolean onCustomMapStyleLoadSuccess(boolean z10, String str);

    boolean onPreLoadLastCustomMapStyle(String str);
}
