package com.baidu.navisdk.ugc.utils;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.widget.ImageView;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.ugc.report.data.datarepository.C6561c;
import com.baidu.navisdk.widget.naviimageloader.C7444b;
import com.baidu.navisdk.widget.naviimageloader.C7445c;
import com.baidu.navisdk.widget.naviimageloader.InterfaceC7447e;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.utils.e */
/* JADX INFO: loaded from: classes2.dex */
public class C6614e {
    /* JADX INFO: renamed from: a */
    private static void m33257a(int i10, ImageView imageView, C7444b c7444b, InterfaceC7447e interfaceC7447e, String str) {
        if (imageView == null) {
            return;
        }
        if (c7444b == null) {
            c7444b = new C7444b.b().m39186a(C6561c.m32719a(i10)).m39187a();
        }
        if (str == null) {
            str = C6561c.m32726d(i10);
        }
        if (!TextUtils.isEmpty(str)) {
            C7445c.m39191d().m39196a(str, imageView, c7444b, interfaceC7447e);
            return;
        }
        m33262c(i10, imageView);
        if (interfaceC7447e != null) {
            interfaceC7447e.mo29460a(str, imageView, null, 4);
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m33261b(int i10, ImageView imageView) {
        Drawable drawableM37806f;
        if (imageView == null || (drawableM37806f = C7080b.m37806f(C6561c.m32724c(i10))) == null) {
            return false;
        }
        imageView.setImageDrawable(drawableM37806f);
        return true;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m33262c(int i10, ImageView imageView) {
        Drawable drawableM37806f;
        if (imageView == null || (drawableM37806f = C7080b.m37806f(C6561c.m32719a(i10))) == null) {
            return false;
        }
        imageView.setImageDrawable(drawableM37806f);
        return true;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m33260a(int i10, ImageView imageView) {
        Drawable drawableM37806f;
        if (imageView == null || (drawableM37806f = C7080b.m37806f(C6561c.m32722b(i10))) == null) {
            return false;
        }
        imageView.setImageDrawable(drawableM37806f);
        return true;
    }

    /* JADX INFO: renamed from: a */
    public static void m33258a(int i10, ImageView imageView, InterfaceC7447e interfaceC7447e) {
        m33257a(i10, imageView, null, interfaceC7447e, null);
    }

    /* JADX INFO: renamed from: a */
    public static void m33259a(int i10, ImageView imageView, String str) {
        m33257a(i10, imageView, null, null, str);
    }
}
