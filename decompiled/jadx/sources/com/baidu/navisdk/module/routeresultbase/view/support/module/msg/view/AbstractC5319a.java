package com.baidu.navisdk.module.routeresultbase.view.support.module.msg.view;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.baidu.navisdk.module.routeresultbase.view.support.module.msg.C5313a;
import com.baidu.navisdk.module.routeresultbase.view.support.module.msg.bean.C5316b;

/* JADX INFO: renamed from: com.baidu.navisdk.module.routeresultbase.view.support.module.msg.view.a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5319a<T extends C5316b> {
    /* JADX INFO: renamed from: a */
    public abstract View mo25397a(Context context, T t10);

    /* JADX INFO: renamed from: a */
    public final C5313a m25398a(Context context, ViewGroup viewGroup, T t10) {
        return new C5313a.a(t10.m25392d()).m25370a(viewGroup).m25369a(mo25397a(context, t10)).m25368a(t10.m25391c()).m25373b(t10.m25390b()).m25371a(t10.m25389a()).m25372a();
    }
}
