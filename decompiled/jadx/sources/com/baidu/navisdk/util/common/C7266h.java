package com.baidu.navisdk.util.common;

import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.baidu.p057b.C3582i;

/* JADX INFO: renamed from: com.baidu.navisdk.util.common.h */
/* JADX INFO: loaded from: classes3.dex */
public final class C7266h {
    /* JADX INFO: renamed from: a */
    public static final String m38093a(Message message) {
        message.getClass();
        StringBuilder sb2 = new StringBuilder(" what=");
        sb2.append(message.what);
        sb2.append(" arg1=");
        sb2.append(message.arg1);
        sb2.append(" arg2=");
        sb2.append(message.arg2);
        if (message.obj != null) {
            sb2.append(" obj=");
            sb2.append(message.obj);
        }
        sb2.append(" }");
        return sb2.toString();
    }

    /* JADX INFO: renamed from: a */
    public static final void m38094a(View view) {
        if ((view != null ? view.getParent() : null) instanceof ViewGroup) {
            ViewParent parent = view.getParent();
            if (parent != null) {
                ((ViewGroup) parent).removeView(view);
            } else {
                C3582i.m15514a("null cannot be cast to non-null type android.view.ViewGroup");
            }
        }
    }
}
