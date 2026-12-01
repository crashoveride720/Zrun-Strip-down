package com.google.common.reflect;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import p416jg.C14892o;

/* JADX INFO: renamed from: com.google.common.reflect.a */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC10563a<T> {
    /* JADX INFO: renamed from: a */
    public final Type m61651a() {
        Type genericSuperclass = getClass().getGenericSuperclass();
        C14892o.m77290h(genericSuperclass instanceof ParameterizedType, "%s isn't parameterized", genericSuperclass);
        return ((ParameterizedType) genericSuperclass).getActualTypeArguments()[0];
    }
}
