package com.baidu.navisdk.p159ui.widget.nestedscroll.scrollableviewpager;

/* JADX INFO: loaded from: classes3.dex */
public interface IServiceManager {
    <T> T getService(Class<T> cls);

    <T> void register(Class<T> cls, T t10);
}
