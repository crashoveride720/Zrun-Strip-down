package com.umeng.analytics.pro;

import com.umeng.analytics.pro.InterfaceC11823ch;
import com.umeng.analytics.pro.InterfaceC11830co;
import java.io.Serializable;

/* JADX INFO: renamed from: com.umeng.analytics.pro.ch */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC11823ch<T extends InterfaceC11823ch<?, ?>, F extends InterfaceC11830co> extends Serializable {
    void clear();

    InterfaceC11823ch<T, F> deepCopy();

    F fieldForId(int i10);

    void read(AbstractC11850dg abstractC11850dg) throws C11829cn;

    void write(AbstractC11850dg abstractC11850dg) throws C11829cn;
}
