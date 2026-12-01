package com.baidu.navisdk.uiframe.state;

import android.app.Activity;
import com.baidu.navisdk.apicenter.C4330h;
import com.baidu.navisdk.framework.data.C4668a;
import com.baidu.navisdk.framework.statemachine.C4777b;
import com.baidu.navisdk.framework.statemachine.C4778c;
import com.baidu.navisdk.uiframe.framework.C7246a;

/* JADX INFO: renamed from: com.baidu.navisdk.uiframe.state.b */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7248b extends C7246a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC7248b(Activity activity, String str, C4668a c4668a) {
        super(activity, str, c4668a);
        activity.getClass();
        c4668a.getClass();
    }

    /* JADX INFO: renamed from: a */
    public final void m37962a(int i10, int i11, int i12, C4777b c4777b) {
        m20786j().m19141e("StateMachineApi").m19123a(3).m19124a(Integer.valueOf(i10)).m19131b(Integer.valueOf(i11)).m19136c(Integer.valueOf(i12)).m19138d(c4777b).m19126a();
    }

    /* JADX INFO: renamed from: k */
    public <T extends C4778c> T m37964k() {
        C4330h c4330hM19126a = m20786j().m19141e("StateMachineApi").m19123a(1).m19126a();
        if (c4330hM19126a != null) {
            return (T) c4330hM19126a.m19161a("resultA", (Object) null);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final void m37961a(int i10) {
        m37963a(i10, (C4777b) null);
    }

    /* JADX INFO: renamed from: a */
    public final void m37963a(int i10, C4777b c4777b) {
        m37962a(i10, -1, -1, c4777b);
    }

    /* JADX INFO: renamed from: a */
    public <T extends C4778c> T m37960a(C4778c c4778c) {
        c4778c.getClass();
        C4330h c4330hM19126a = m20786j().m19141e("StateMachineApi").m19123a(2).m19124a(c4778c).m19126a();
        if (c4330hM19126a != null) {
            return (T) c4330hM19126a.m19161a("resultA", (Object) null);
        }
        return null;
    }
}
