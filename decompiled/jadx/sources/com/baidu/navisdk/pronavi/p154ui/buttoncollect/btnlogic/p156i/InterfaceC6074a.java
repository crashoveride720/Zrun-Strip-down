package com.baidu.navisdk.pronavi.p154ui.buttoncollect.btnlogic.p156i;

import android.view.View;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import p614rp.C18237m;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.buttoncollect.btnlogic.i.a */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC6074a {

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.buttoncollect.btnlogic.i.a$a */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static /* synthetic */ boolean m29561a(InterfaceC6074a interfaceC6074a, C5978b c5978b, View view, Object obj, int i10, Object obj2) {
            if (obj2 != null) {
                C18237m.m88688a("Super calls with default arguments not supported in this target, function: onClickAction");
                return false;
            }
            if ((i10 & 4) != 0) {
                obj = null;
            }
            return interfaceC6074a.mo27487a(c5978b, view, obj);
        }
    }

    /* JADX INFO: renamed from: a */
    boolean mo27487a(C5978b c5978b, View view, Object obj);
}
