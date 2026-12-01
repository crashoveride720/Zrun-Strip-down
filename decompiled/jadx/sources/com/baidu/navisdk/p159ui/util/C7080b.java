package com.baidu.navisdk.p159ui.util;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.animation.Animation;
import android.widget.ImageView;
import android.widget.TextView;
import com.baidu.navisdk.module.cloudconfig.C5044f;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.jar.style.BNInflaterFactory;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.util.b */
/* JADX INFO: loaded from: classes3.dex */
public class C7080b {

    /* JADX INFO: renamed from: a */
    private static boolean f34543a = true;

    /* JADX INFO: renamed from: b */
    private static boolean f34544b = true;

    /* JADX INFO: renamed from: e */
    private static final SparseIntArray f34547e = new SparseIntArray();

    /* JADX INFO: renamed from: c */
    private static Resources f34545c = JarUtils.getResources();

    /* JADX INFO: renamed from: d */
    private static Resources f34546d = JarUtils.getNightResources();

    /* JADX INFO: renamed from: a */
    public static void m37788a(View view, int i10, BNInflaterFactory bNInflaterFactory) {
        if (i10 == 0) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BNStyleManager", "setBackground id = 0");
            }
        } else {
            if (!C5044f.m23195c().f24119c.f24255C) {
                if (bNInflaterFactory != null) {
                    bNInflaterFactory.setBackground(view, i10);
                    return;
                } else {
                    BNInflaterFactory.getInstance().setBackground(view, i10);
                    return;
                }
            }
            String resourceTypeName = JarUtils.getResources().getResourceTypeName(i10);
            if ("color".equals(resourceTypeName)) {
                view.setBackgroundColor(m37796b(i10));
            } else if ("drawable".equals(resourceTypeName)) {
                view.setBackgroundDrawable(m37806f(i10));
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static ColorStateList m37797b(int i10, boolean z10) {
        if (!m37795a()) {
            return null;
        }
        try {
            return m37779a(z10).getColorStateList(i10);
        } catch (Resources.NotFoundException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static Drawable m37802c(int i10, boolean z10) {
        if (!m37795a()) {
            return null;
        }
        try {
            return m37779a(z10).getDrawable(i10);
        } catch (Resources.NotFoundException | OutOfMemoryError unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public static int m37804d(int i10) {
        if (!m37795a()) {
            return 0;
        }
        try {
            return (int) f34545c.getDimension(i10);
        } catch (Resources.NotFoundException unused) {
            return 0;
        }
    }

    /* JADX INFO: renamed from: e */
    public static int m37805e(int i10) {
        if (!m37795a()) {
            return 0;
        }
        try {
            return f34545c.getDimensionPixelOffset(i10);
        } catch (Resources.NotFoundException unused) {
            return 0;
        }
    }

    /* JADX INFO: renamed from: f */
    public static Drawable m37806f(int i10) {
        return m37802c(i10, f34543a);
    }

    /* JADX INFO: renamed from: g */
    public static String m37807g(int i10) {
        if (!m37795a()) {
            return "";
        }
        try {
            return f34545c.getString(i10);
        } catch (Exception unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: h */
    public static String[] m37808h(int i10) {
        if (!m37795a()) {
            return null;
        }
        try {
            return f34545c.getStringArray(i10);
        } catch (Resources.NotFoundException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m37800b() {
        return f34543a;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m37803c() {
        return f34544b;
    }

    /* JADX INFO: renamed from: b */
    public static int m37796b(int i10) {
        return m37778a(i10, f34544b);
    }

    /* JADX INFO: renamed from: c */
    public static ColorStateList m37801c(int i10) {
        return m37797b(i10, f34544b);
    }

    /* JADX INFO: renamed from: b */
    public static void m37799b(boolean z10) {
        f34547e.clear();
        f34543a = z10;
        f34544b = z10;
    }

    /* JADX INFO: renamed from: b */
    public static Animation m37798b(Context context, int i10) {
        return JarUtils.loadAnimation(context, i10);
    }

    /* JADX INFO: renamed from: a */
    public static Resources m37779a(boolean z10) {
        return z10 ? f34545c : f34546d;
    }

    /* JADX INFO: renamed from: a */
    public static int m37778a(int i10, boolean z10) {
        if (!m37795a()) {
            return 0;
        }
        try {
            return m37779a(z10).getColor(i10);
        } catch (Resources.NotFoundException unused) {
            return 0;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m37785a(int i10, Object... objArr) {
        if (!m37795a()) {
            return "";
        }
        try {
            return f34545c.getString(i10, objArr);
        } catch (Exception unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public static Bitmap m37780a(int i10) {
        if (!m37795a()) {
            return null;
        }
        try {
            return BitmapFactory.decodeResource(f34545c, i10);
        } catch (Resources.NotFoundException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static View m37781a(Context context, int i10) {
        if (C5044f.m23195c().f24119c.f24255C) {
            return JarUtils.inflate(context, i10, null);
        }
        return JarUtils.inflateStyle(context, i10, null);
    }

    /* JADX INFO: renamed from: a */
    public static View m37782a(Context context, int i10, ViewGroup viewGroup) {
        if (LogUtil.OUT_LOGGABLE) {
            EnumC7268i.OPEN_SDK.m38126f("BNStyleManager", "isDayNightOff = " + C5044f.m23195c().f24119c.f24255C);
        }
        if (C5044f.m23195c().f24119c.f24255C) {
            return JarUtils.inflate(context, i10, viewGroup);
        }
        return JarUtils.inflateStyle(context, i10, viewGroup);
    }

    /* JADX INFO: renamed from: a */
    public static View m37783a(Context context, int i10, ViewGroup viewGroup, boolean z10) {
        if (C5044f.m23195c().f24119c.f24255C) {
            return JarUtils.inflate(context, i10, viewGroup, z10);
        }
        return JarUtils.inflateStyle(context, i10, viewGroup, z10);
    }

    /* JADX INFO: renamed from: a */
    public static View m37784a(ViewStub viewStub) {
        if (!C5044f.m23195c().f24119c.f24255C) {
            LayoutInflater layoutInflaterCloneInContext = LayoutInflater.from(viewStub.getContext()).cloneInContext(viewStub.getContext());
            layoutInflaterCloneInContext.setFactory(BNInflaterFactory.getInstance());
            viewStub.setLayoutInflater(layoutInflaterCloneInContext);
        }
        return viewStub.inflate();
    }

    /* JADX INFO: renamed from: a */
    public static void m37787a(View view, int i10) {
        m37788a(view, i10, BNInflaterFactory.getInstance());
    }

    /* JADX INFO: renamed from: a */
    public static boolean m37795a() {
        if (f34545c == null) {
            f34545c = JarUtils.getResources();
        }
        return f34545c != null;
    }

    /* JADX INFO: renamed from: a */
    public static void m37791a(TextView textView, int i10) {
        m37794a(textView, i10, BNInflaterFactory.getInstance());
    }

    /* JADX INFO: renamed from: a */
    public static void m37794a(TextView textView, int i10, BNInflaterFactory bNInflaterFactory) {
        if (i10 == 0) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BNStyleManager", "setTextColor id = 0");
            }
        } else if (C5044f.m23195c().f24119c.f24255C) {
            textView.setTextColor(m37801c(i10));
        } else if (bNInflaterFactory != null) {
            bNInflaterFactory.setTextColor(textView, i10);
        } else {
            BNInflaterFactory.getInstance().setTextColor(textView, i10);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m37792a(TextView textView, int i10, int i11, int i12, int i13) {
        m37793a(textView, i10, i11, i12, i13, BNInflaterFactory.getInstance());
    }

    /* JADX INFO: renamed from: a */
    public static void m37793a(TextView textView, int i10, int i11, int i12, int i13, BNInflaterFactory bNInflaterFactory) {
        if (C5044f.m23195c().f24119c.f24255C) {
            textView.setCompoundDrawablesWithIntrinsicBounds(i10 > 0 ? m37806f(i10) : null, i11 > 0 ? m37806f(i11) : null, i12 > 0 ? m37806f(i12) : null, i13 > 0 ? m37806f(i13) : null);
        } else if (bNInflaterFactory != null) {
            bNInflaterFactory.setCompoundDrawables(textView, i10, i11, i12, i13);
        } else {
            BNInflaterFactory.getInstance().setCompoundDrawables(textView, i10, i11, i12, i13);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m37789a(ImageView imageView, int i10) {
        m37790a(imageView, i10, BNInflaterFactory.getInstance());
    }

    /* JADX INFO: renamed from: a */
    public static void m37790a(ImageView imageView, int i10, BNInflaterFactory bNInflaterFactory) {
        if (C5044f.m23195c().f24119c.f24255C) {
            imageView.setBackgroundDrawable(m37806f(i10));
        } else if (bNInflaterFactory != null) {
            bNInflaterFactory.setImageResource(imageView, i10);
        } else {
            BNInflaterFactory.getInstance().setImageResource(imageView, i10);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m37786a(View view) {
        if (view == null || C5044f.m23195c().f24119c.f24255C) {
            return;
        }
        BNInflaterFactory.getInstance().removeFromCache(view);
    }
}
