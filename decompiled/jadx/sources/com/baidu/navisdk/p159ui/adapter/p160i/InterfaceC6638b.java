package com.baidu.navisdk.p159ui.adapter.p160i;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import p614rp.C18237m;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.adapter.i.b */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC6638b extends InterfaceC6637a {
    /* JADX INFO: renamed from: a */
    View mo26158a(Context context, int i10, ViewGroup viewGroup, String str);

    /* JADX INFO: renamed from: a */
    View mo26159a(Context context, int i10, ViewGroup viewGroup, boolean z10, String str);

    /* JADX INFO: renamed from: a */
    View mo26160a(Context context, int i10, String str);

    /* JADX INFO: renamed from: a */
    InterfaceC6637a mo26161a();

    /* JADX INFO: renamed from: a */
    void mo26163a(View view);

    /* JADX INFO: renamed from: a */
    void mo26164a(View view, int i10);

    /* JADX INFO: renamed from: a */
    void mo26166a(ImageView imageView, int i10);

    /* JADX INFO: renamed from: a */
    void mo26167a(TextView textView, int i10);

    /* JADX INFO: renamed from: a */
    void mo26169a(boolean z10);

    /* JADX INFO: renamed from: b */
    void mo26172b();

    /* JADX INFO: renamed from: c */
    void mo26174c();

    void onDestroy();

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.adapter.i.b$a */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static /* synthetic */ View m33345a(InterfaceC6638b interfaceC6638b, Context context, int i10, ViewGroup viewGroup, boolean z10, String str, int i11, Object obj) {
            if (obj != null) {
                C18237m.m88688a("Super calls with default arguments not supported in this target, function: inflate");
                return null;
            }
            if ((i11 & 16) != 0) {
                str = null;
            }
            return interfaceC6638b.mo26159a(context, i10, viewGroup, z10, str);
        }

        /* JADX INFO: renamed from: b */
        public static void m33348b(InterfaceC6638b interfaceC6638b) {
        }

        /* JADX INFO: renamed from: a */
        public static void m33347a(InterfaceC6638b interfaceC6638b, boolean z10) {
        }

        /* JADX INFO: renamed from: a */
        public static void m33346a(InterfaceC6638b interfaceC6638b) {
        }
    }
}
