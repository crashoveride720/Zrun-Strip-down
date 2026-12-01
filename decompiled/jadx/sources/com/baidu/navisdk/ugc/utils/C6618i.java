package com.baidu.navisdk.ugc.utils;

import android.view.View;
import android.widget.ImageView;
import com.baidu.navisdk.model.datastruct.C4906l;
import com.baidu.navisdk.ugc.InterfaceC6476e;
import com.baidu.navisdk.ugc.InterfaceC6512f;
import java.util.ArrayList;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.utils.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C6618i {

    /* JADX INFO: renamed from: a */
    public static final C6618i f31303a = new C6618i();

    /* JADX INFO: renamed from: b */
    public static InterfaceC6476e f31304b;

    /* JADX INFO: renamed from: c */
    public static InterfaceC6512f f31305c;

    private C6618i() {
    }

    /* JADX INFO: renamed from: a */
    public final void m33278a(String str, ImageView imageView, boolean z10) {
        str.getClass();
        imageView.getClass();
        m33282d().mo21217a(str, imageView, z10);
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC6476e m33280b() {
        InterfaceC6476e interfaceC6476e = f31304b;
        if (interfaceC6476e != null) {
            return interfaceC6476e;
        }
        C15526s.m79949m("ugcLocationProxyImpl");
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final C4906l m33281c() {
        return m33280b().mo21219b();
    }

    /* JADX INFO: renamed from: d */
    public final InterfaceC6512f m33282d() {
        InterfaceC6512f interfaceC6512f = f31305c;
        if (interfaceC6512f != null) {
            return interfaceC6512f;
        }
        C15526s.m79949m("ugcScreenShot");
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final void m33277a(InterfaceC6512f interfaceC6512f) {
        interfaceC6512f.getClass();
        f31305c = interfaceC6512f;
    }

    /* JADX INFO: renamed from: a */
    public final C4906l m33275a() {
        return m33280b().mo21216a();
    }

    /* JADX INFO: renamed from: a */
    public final void m33276a(InterfaceC6476e interfaceC6476e) {
        interfaceC6476e.getClass();
        f31304b = interfaceC6476e;
    }

    /* JADX INFO: renamed from: a */
    public final void m33279a(ArrayList<View> arrayList, int i10, InterfaceC6512f.a aVar) {
        arrayList.getClass();
        aVar.getClass();
        m33282d().mo21218a(arrayList, i10, aVar);
    }
}
