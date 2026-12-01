package com.google.android.gms.internal.ads;

import com.baidu.p057b.C3582i;
import com.google.android.gms.internal.ads.j75;
import com.google.android.gms.internal.ads.k75;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;
import p000a.TheRouterServiceProvideInjecter;

/* JADX INFO: loaded from: classes4.dex */
public abstract class j75<MessageType extends k75<MessageType, BuilderType>, BuilderType extends j75<MessageType, BuilderType>> implements qa5 {
    /* JADX INFO: renamed from: l */
    public static sb5 m51125l(ra5 ra5Var) {
        return new sb5(ra5Var);
    }

    /* JADX INFO: renamed from: m */
    public static <T> void m51126m(Iterable<T> iterable, List<? super T> list) {
        iterable.getClass();
        if (!(iterable instanceof fa5)) {
            if (iterable instanceof za5) {
                list.addAll((Collection) iterable);
                return;
            } else {
                m51127n(iterable, list);
                return;
            }
        }
        List listM49162k = ((fa5) iterable).m49162k();
        fa5 fa5Var = (fa5) list;
        int size = list.size();
        for (Object obj : listM49162k) {
            if (obj == null) {
                int size2 = fa5Var.size() - size;
                StringBuilder sb2 = new StringBuilder(String.valueOf(size2).length() + 26);
                sb2.append("Element at index ");
                sb2.append(size2);
                sb2.append(" is null.");
                String string = sb2.toString();
                int size3 = fa5Var.size();
                while (true) {
                    size3--;
                    if (size3 < size) {
                        C3582i.m15514a(string);
                        return;
                    }
                    fa5Var.remove(size3);
                }
            } else if (obj instanceof c85) {
                fa5Var.m49163p();
            } else if (obj instanceof byte[]) {
                byte[] bArr = (byte[]) obj;
                c85.m47680F(bArr, 0, bArr.length);
                fa5Var.m49163p();
            } else {
                fa5Var.add((String) obj);
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public static <T> void m51127n(Iterable<T> iterable, List<? super T> list) {
        if (iterable instanceof Collection) {
            int size = ((Collection) iterable).size();
            if (list instanceof ArrayList) {
                ((ArrayList) list).ensureCapacity(list.size() + size);
            } else if (list instanceof bb5) {
                ((bb5) list).m46905i(list.size() + size);
            }
        }
        int size2 = list.size();
        if (!(iterable instanceof List) || !(iterable instanceof RandomAccess)) {
            for (Object obj : iterable) {
                if (obj == null) {
                    m51128o(list, size2);
                }
                list.add(obj);
            }
            return;
        }
        List list2 = (List) iterable;
        int size3 = list2.size();
        for (int i10 = 0; i10 < size3; i10++) {
            TheRouterServiceProvideInjecter theRouterServiceProvideInjecter = (Object) list2.get(i10);
            if (theRouterServiceProvideInjecter == null) {
                m51128o(list, size2);
            }
            list.add(theRouterServiceProvideInjecter);
        }
    }

    /* JADX INFO: renamed from: o */
    public static void m51128o(List<?> list, int i10) {
        int size = list.size() - i10;
        StringBuilder sb2 = new StringBuilder(String.valueOf(size).length() + 26);
        sb2.append("Element at index ");
        sb2.append(size);
        sb2.append(" is null.");
        String string = sb2.toString();
        int size2 = list.size();
        while (true) {
            size2--;
            if (size2 < i10) {
                throw new NullPointerException(string);
            }
            list.remove(size2);
        }
    }

    /* JADX INFO: renamed from: j */
    public BuilderType m51129j(byte[] bArr, t85 t85Var) throws ca5 {
        return (BuilderType) mo48127k(bArr, 0, bArr.length, t85Var);
    }

    /* JADX INFO: renamed from: k */
    public abstract BuilderType mo48127k(byte[] bArr, int i10, int i11, t85 t85Var) throws ca5;
}
