package com.baidu.mapsdkplatform.comapi.util;

import android.content.Context;
import android.content.SharedPreferences;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.mapsdkplatform.comapi.util.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C4118e {

    /* JADX INFO: renamed from: a */
    private static volatile C4118e f20616a;

    /* JADX INFO: renamed from: b */
    private boolean f20617b = false;

    /* JADX INFO: renamed from: c */
    private boolean f20618c = true;

    /* JADX INFO: renamed from: d */
    private final List<C4117d> f20619d = new ArrayList();

    /* JADX INFO: renamed from: e */
    private C4117d f20620e = null;

    private C4118e() {
    }

    /* JADX INFO: renamed from: a */
    public C4117d m17875a(Context context) {
        String string = context.getSharedPreferences("map_pref", 0).getString("PREFFERED_SD_CARD", "");
        if (string == null || string.length() <= 0) {
            return null;
        }
        for (C4117d c4117d : this.f20619d) {
            if (c4117d.m17871c().equals(string)) {
                return c4117d;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public void m17877b(Context context) {
        if (this.f20617b || context == null) {
            return;
        }
        this.f20617b = true;
        try {
            this.f20618c = false;
            this.f20620e = new C4117d(context);
            this.f20619d.clear();
            this.f20619d.add(this.f20620e);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        try {
            if (this.f20619d.size() > 0) {
                C4117d c4117d = null;
                int i10 = 0;
                for (C4117d c4117d2 : this.f20619d) {
                    if (new File(c4117d2.m17869a()).exists()) {
                        i10++;
                        c4117d = c4117d2;
                    }
                }
                if (i10 == 0) {
                    C4117d c4117dM17875a = m17875a(context);
                    this.f20620e = c4117dM17875a;
                    if (c4117dM17875a == null) {
                        for (C4117d c4117d3 : this.f20619d) {
                            if (m17876a(context, c4117d3)) {
                                this.f20620e = c4117d3;
                                break;
                            }
                        }
                    }
                } else if (i10 != 1) {
                    this.f20620e = m17875a(context);
                } else if (m17876a(context, c4117d)) {
                    this.f20620e = c4117d;
                }
                if (this.f20620e == null) {
                    this.f20620e = this.f20619d.get(0);
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        try {
            if (this.f20620e == null) {
                this.f20618c = false;
                this.f20620e = new C4117d(context);
                this.f20619d.clear();
                this.f20619d.add(this.f20620e);
            }
        } catch (Exception e12) {
            e12.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public C4117d m17874a() {
        return this.f20620e;
    }

    /* JADX INFO: renamed from: a */
    public boolean m17876a(Context context, C4117d c4117d) {
        String strM17871c = c4117d.m17871c();
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("map_pref", 0).edit();
        editorEdit.putString("PREFFERED_SD_CARD", strM17871c);
        return editorEdit.commit();
    }

    /* JADX INFO: renamed from: b */
    public static C4118e m17873b() {
        if (f20616a == null) {
            synchronized (C4118e.class) {
                try {
                    if (f20616a == null) {
                        f20616a = new C4118e();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f20616a;
    }
}
