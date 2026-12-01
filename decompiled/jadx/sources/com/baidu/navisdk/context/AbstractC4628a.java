package com.baidu.navisdk.context;

import android.content.Context;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.baidu.navisdk.util.common.C7263f0;

/* JADX INFO: renamed from: com.baidu.navisdk.context.a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4628a {

    /* JADX INFO: renamed from: com.baidu.navisdk.context.a$a */
    public static class a extends LayoutInflater {

        /* JADX INFO: renamed from: a */
        private static final String[] f22121a = {"android.widget.", "android.webkit.", "android.app."};

        public a(Context context) {
            super(context);
        }

        @Override // android.view.LayoutInflater
        public LayoutInflater cloneInContext(Context context) {
            return new a(context);
        }

        @Override // android.view.LayoutInflater
        public View onCreateView(String str, AttributeSet attributeSet) throws ClassNotFoundException {
            for (String str2 : f22121a) {
                try {
                    View viewCreateView = createView(str, str2, attributeSet);
                    if (viewCreateView != null) {
                        return viewCreateView;
                    }
                } catch (ClassNotFoundException unused) {
                }
            }
            return super.onCreateView(str, attributeSet);
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract Context mo20774a();

    /* JADX INFO: renamed from: a */
    public abstract void mo19471a(String... strArr);

    /* JADX INFO: renamed from: b */
    public abstract C7263f0 mo20775b();

    /* JADX INFO: renamed from: b */
    public abstract void mo19473b(String... strArr);

    /* JADX INFO: renamed from: c */
    public final boolean m20776c() {
        return Looper.getMainLooper() == Looper.myLooper();
    }
}
