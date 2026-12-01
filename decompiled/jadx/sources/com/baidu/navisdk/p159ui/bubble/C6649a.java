package com.baidu.navisdk.p159ui.bubble;

import android.content.Context;
import android.widget.FrameLayout;
import com.baidu.navisdk.util.common.LogUtil;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.bubble.a */
/* JADX INFO: loaded from: classes3.dex */
public class C6649a {

    /* JADX INFO: renamed from: a */
    private final C6651c f31424a;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.bubble.a$b */
    public static final class b implements InterfaceC6652d {
        @Override // com.baidu.navisdk.p159ui.bubble.InterfaceC6652d
        /* JADX INFO: renamed from: a */
        public ArrayList<C6650b> mo33443a(ArrayList<C6650b> arrayList) {
            if (LogUtil.LOGGABLE) {
                LogUtil.printList("DefaultBubbleFilter", "filterBubble", "bubbles", arrayList);
            }
            C6650b c6650b = null;
            for (C6650b c6650b2 : arrayList) {
                if (c6650b2 != null && c6650b2.m33462j() && (c6650b2.m33458f() == null || c6650b2.m33458f().mo26219a())) {
                    if (c6650b == null || c6650b2.m33460h() > c6650b.m33460h()) {
                        c6650b = c6650b2;
                    }
                }
            }
            ArrayList<C6650b> arrayList2 = new ArrayList<>();
            arrayList2.add(c6650b);
            return arrayList2;
        }
    }

    public C6649a(Context context, FrameLayout frameLayout) {
        this.f31424a = new C6651c(context, frameLayout);
    }

    /* JADX INFO: renamed from: a */
    public boolean m33438a(int i10) {
        C6651c c6651c = this.f31424a;
        if (c6651c != null) {
            return c6651c.m33489a(i10);
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public void m33439b() {
        C6651c c6651c = this.f31424a;
        if (c6651c != null) {
            c6651c.m33493e();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m33437a() {
        C6651c c6651c = this.f31424a;
        if (c6651c != null) {
            c6651c.m33492d();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.bubble.a$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        private final Context f31425a;

        /* JADX INFO: renamed from: b */
        private final FrameLayout f31426b;

        /* JADX INFO: renamed from: c */
        private final C6651c.d f31427c;

        public a(Context context, FrameLayout frameLayout) {
            this.f31425a = context;
            this.f31426b = frameLayout;
            this.f31427c = new C6651c.d(context);
        }

        /* JADX INFO: renamed from: a */
        public C6649a m33441a() {
            C6649a c6649a = new C6649a(this.f31425a, this.f31426b);
            this.f31427c.m33495a(c6649a.f31424a);
            return c6649a;
        }

        /* JADX INFO: renamed from: b */
        public C6649a m33442b() {
            C6649a c6649aM33441a = m33441a();
            c6649aM33441a.m33439b();
            return c6649aM33441a;
        }

        /* JADX INFO: renamed from: a */
        public a m33440a(C6650b c6650b) {
            if (c6650b != null) {
                this.f31427c.m33494a(c6650b);
            }
            return this;
        }
    }
}
