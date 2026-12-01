package com.baidu.navisdk.module.routeresultbase.logic.longdistance;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.baidu.baidunavis.maplayer.C3587d;
import com.baidu.baidunavis.maplayer.C3588e;
import com.baidu.baidunavis.maplayer.C3590g;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.module.routeresultbase.view.support.module.longdistance.MeteorBubbleView;
import com.baidu.navisdk.module.routeresultbase.view.support.module.longdistance.view.C5308a;
import com.baidu.navisdk.module.routeresultbase.view.support.module.longdistance.view.C5309b;
import com.baidu.navisdk.module.routeresultbase.view.support.module.longdistance.view.C5310c;
import com.baidu.navisdk.module.routeresultbase.view.support.module.longdistance.view.C5311d;
import com.baidu.navisdk.module.routeresultbase.view.support.module.longdistance.view.C5312e;
import com.baidu.navisdk.module.routeresultbase.view.support.module.longdistance.view.CarPassWeatherView;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.p159ui.util.C7089k;
import com.baidu.nplatform.comapi.basestruct.C7505c;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.umeng.analytics.pro.C11807bt;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: com.baidu.navisdk.module.routeresultbase.logic.longdistance.c */
/* JADX INFO: loaded from: classes2.dex */
public class C5289c {
    /* JADX INFO: renamed from: a */
    public static C3590g m25136a(View view, C7505c c7505c, boolean z10, float f10, float f11) {
        Bundle contentSizeBundle;
        if (view != null && c7505c != null) {
            C7505c c7505cM15549a = C3588e.m15545k().m15549a(c7505c);
            C7505c c7505cM15548a = C3588e.m15545k().m15548a(c7505cM15549a.m39801c(), c7505cM15549a.m39802d());
            String str = c7505c.m39802d() + SystemInfoUtil.COMMA + c7505c.m39801c();
            if (c7505cM15548a == null) {
                return null;
            }
            C3590g c3590g = new C3590g(c7505cM15548a, str, "");
            view.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
            view.buildDrawingCache();
            Bitmap drawingCache = view.getDrawingCache();
            if (view instanceof C5309b) {
                C5309b c5309b = (C5309b) view;
                c5309b.m25317a();
                contentSizeBundle = c5309b.m25316a(z10);
            } else if (view instanceof C5310c) {
                contentSizeBundle = ((C5310c) view).m25331b(z10);
            } else if (view instanceof C5312e) {
                C5312e c5312e = (C5312e) view;
                c3590g.m15539a(c5312e.getLeftBundel());
                contentSizeBundle = c5312e.getContentSizeBundle();
            } else if (view instanceof CarPassWeatherView) {
                contentSizeBundle = ((CarPassWeatherView) view).m25304a(z10);
            } else if (view instanceof MeteorBubbleView) {
                contentSizeBundle = ((MeteorBubbleView) view).m25262a(z10);
            } else if (view instanceof C5308a) {
                C5308a c5308a = (C5308a) view;
                c3590g.m15539a(c5308a.getLeftBundel());
                contentSizeBundle = c5308a.getContentSizeBundle();
            } else {
                contentSizeBundle = null;
            }
            c3590g.m15539a(contentSizeBundle);
            c3590g.m15541b(!z10 ? 1 : 0);
            if (drawingCache != null) {
                BitmapDrawable bitmapDrawable = new BitmapDrawable(drawingCache);
                view.setDrawingCacheEnabled(false);
                c3590g.m15538a((Drawable) bitmapDrawable);
                c3590g.m15536a(f10, f11);
                return c3590g;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static String m25147b(String str, boolean z10) {
        int length;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (z10 && (length = str.length()) > 6) {
            return (length <= 6 || length > 8) ? str.substring(0, 6).concat("...") : str.substring(0, length - 2);
        }
        return str;
    }

    /* JADX INFO: renamed from: c */
    public static String m25149c(long j10) {
        StringBuffer stringBuffer = new StringBuffer("约");
        if (j10 >= 3600) {
            stringBuffer.append(j10 / 3600);
            stringBuffer.append("小时");
        }
        long j11 = j10 - ((j10 / 3600) * 3600);
        if (j11 >= 60) {
            stringBuffer.append(j11 / 60);
            stringBuffer.append("分钟");
        } else {
            stringBuffer.append("1分钟");
        }
        stringBuffer.append("到达");
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: d */
    public static String m25152d(long j10) {
        StringBuffer stringBuffer = new StringBuffer("约");
        if (j10 >= 3600) {
            stringBuffer.append(j10 / 3600);
            stringBuffer.append("小时");
        }
        long j11 = j10 - ((j10 / 3600) * 3600);
        if (j11 >= 60) {
            stringBuffer.append(j11 / 60);
            stringBuffer.append("分钟");
        } else {
            stringBuffer.append("1分钟");
        }
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: b */
    private static Bundle m25144b() {
        Bundle bundle = new Bundle();
        bundle.putInt("l", 0);
        bundle.putInt("r", 18);
        bundle.putInt(C11807bt.f67031aO, 0);
        bundle.putInt("b", 26);
        return bundle;
    }

    /* JADX INFO: renamed from: b */
    public static String m25146b(long j10) {
        if (j10 >= 1000) {
            return (j10 / 1000) + "公里";
        }
        return j10 + "米";
    }

    /* JADX INFO: renamed from: b */
    public static float m25143b(int i10, boolean z10) {
        if (i10 == 1) {
            return z10 ? 0.97f : 0.87f;
        }
        if (i10 == 2) {
            return z10 ? 0.92f : 0.85f;
        }
        if (i10 != 4) {
            return LlmConfig.TEMPERATURE_MIN;
        }
        return 1.0f;
    }

    /* JADX INFO: renamed from: b */
    public static C7505c m25145b(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] strArrSplit = str.split(SystemInfoUtil.COMMA);
        if (strArrSplit.length == 2) {
            try {
                return new C7505c(Double.parseDouble(strArrSplit[1]), Double.parseDouble(strArrSplit[0]));
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static float m25151d(int i10, boolean z10) {
        if (i10 == 1) {
            return z10 ? 0.97f : 0.87f;
        }
        if (i10 == 2) {
            return z10 ? 0.92f : 0.85f;
        }
        if (i10 != 4) {
            return LlmConfig.TEMPERATURE_MIN;
        }
        return 1.0f;
    }

    /* JADX INFO: renamed from: d */
    public static String m25153d(String str) {
        String str2;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] strArrSplit = str.split("");
        return (strArrSplit == null || strArrSplit.length != 2 || (str2 = strArrSplit[0]) == null || strArrSplit[1] == null || !str2.trim().equals(strArrSplit[1].trim())) ? str : strArrSplit[0];
    }

    /* JADX INFO: renamed from: c */
    public static float m25148c(int i10, boolean z10) {
        if (i10 == 1) {
            return z10 ? 0.03f : 0.09f;
        }
        if (i10 == 2) {
            return z10 ? 0.04f : 0.05f;
        }
        if (i10 == 4 && z10) {
            return 0.49f;
        }
        return LlmConfig.TEMPERATURE_MIN;
    }

    /* JADX INFO: renamed from: c */
    public static String m25150c(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return str.length() >= 8 ? str.substring(0, 8).concat("...") : str;
    }

    /* JADX INFO: renamed from: a */
    public static float m25133a(int i10, boolean z10) {
        if (i10 == 1) {
            return z10 ? 0.97f : 0.91f;
        }
        if (i10 == 2) {
            return z10 ? 0.96f : 0.95f;
        }
        if (i10 != 4) {
            return LlmConfig.TEMPERATURE_MIN;
        }
        return z10 ? 0.49f : 1.0f;
    }

    /* JADX INFO: renamed from: a */
    private static Bundle m25134a() {
        Bundle bundle = new Bundle();
        bundle.putInt("l", 0);
        bundle.putInt("r", 0);
        bundle.putInt(C11807bt.f67031aO, 0);
        bundle.putInt("b", 0);
        return bundle;
    }

    /* JADX INFO: renamed from: a */
    public static C3590g m25137a(C5311d c5311d, C7505c c7505c) {
        if (c5311d != null && c7505c != null) {
            C7505c c7505cM15549a = C3588e.m15545k().m15549a(c7505c);
            C7505c c7505cM15548a = C3588e.m15545k().m15548a(c7505cM15549a.m39801c(), c7505cM15549a.m39802d());
            if (c7505cM15548a == null) {
                return null;
            }
            C3590g c3590g = new C3590g(c7505cM15548a, c7505c.m39802d() + SystemInfoUtil.COMMA + c7505c.m39801c(), "");
            c5311d.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            c5311d.layout(0, 0, c5311d.getMeasuredWidth(), c5311d.getMeasuredHeight());
            c5311d.buildDrawingCache();
            Bitmap drawingCache = c5311d.getDrawingCache();
            c3590g.m15539a(c5311d.getContentSizeBundle());
            c3590g.m15541b(0);
            if (drawingCache != null) {
                BitmapDrawable bitmapDrawable = new BitmapDrawable(drawingCache);
                c5311d.setDrawingCacheEnabled(false);
                c3590g.m15538a((Drawable) bitmapDrawable);
                c3590g.m15536a(0.17f, 1.0f);
                return c3590g;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static C3590g m25138a(C5311d c5311d, C7505c c7505c, boolean z10) {
        Bitmap drawingCache;
        if (c5311d != null && c7505c != null) {
            C7505c c7505cM15549a = C3588e.m15545k().m15549a(c7505c);
            C7505c c7505cM15548a = C3588e.m15545k().m15548a(c7505cM15549a.m39801c(), c7505cM15549a.m39802d());
            if (c7505cM15548a == null) {
                return null;
            }
            C3590g c3590g = new C3590g(c7505cM15548a, c7505c.m39802d() + SystemInfoUtil.COMMA + c7505c.m39801c(), "service");
            c5311d.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            c5311d.layout(0, 0, c5311d.getMeasuredWidth(), c5311d.getMeasuredHeight());
            c3590g.m15539a(c5311d.getContentSizeBundle());
            c3590g.m15541b(1);
            if (z10) {
                drawingCache = Bitmap.createBitmap(c5311d.getMeasuredWidth(), c5311d.getMeasuredHeight(), Bitmap.Config.ALPHA_8);
            } else {
                c5311d.buildDrawingCache();
                drawingCache = c5311d.getDrawingCache();
            }
            if (drawingCache != null) {
                BitmapDrawable bitmapDrawable = new BitmapDrawable(drawingCache);
                c5311d.setDrawingCacheEnabled(false);
                c3590g.m15538a((Drawable) bitmapDrawable);
                c3590g.m15536a(0.18f, 1.0f);
                return c3590g;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static C3590g m25135a(int i10, C7505c c7505c) {
        String str;
        if (c7505c == null) {
            return null;
        }
        C7505c c7505cM15549a = C3588e.m15545k().m15549a(c7505c);
        C7505c c7505cM15548a = C3588e.m15545k().m15548a(c7505cM15549a.m39801c(), c7505cM15549a.m39802d());
        if (i10 == 3) {
            str = c7505c.m39802d() + SystemInfoUtil.COMMA + c7505c.m39801c();
        } else if (i10 == 5) {
            str = c7505c.m39802d() + SystemInfoUtil.COMMA + c7505c.m39801c();
        } else {
            str = "";
        }
        if (c7505cM15548a == null) {
            return null;
        }
        C3590g c3590g = new C3590g(c7505cM15548a, str, "service");
        if (i10 == 1) {
            c3590g.m15536a(0.5f, 0.5f);
            c3590g.m15538a(C7089k.m37845a(C7080b.m37806f(C4662R.drawable.nsdk_rr_pass_city_dot), 1.0f));
            c3590g.m15539a(m25134a());
            return c3590g;
        }
        if (i10 == 2) {
            c3590g.m15536a(0.5f, 0.5f);
            c3590g.m15538a(C7089k.m37845a(C7080b.m37806f(C4662R.drawable.nsdk_rr_navi_road_dot), 1.0f));
            c3590g.m15539a(m25134a());
            return c3590g;
        }
        if (i10 == 3) {
            c3590g.m15536a(0.5f, 1.0f);
            c3590g.m15538a(C7089k.m37845a(C7080b.m37806f(C4662R.drawable.nsdk_rr_service_dot_bg), 1.0f));
            c3590g.m15539a(m25144b());
            return c3590g;
        }
        if (i10 != 5) {
            return null;
        }
        c3590g.m15536a(0.5f, 1.0f);
        c3590g.m15538a(C7089k.m37845a(C7080b.m37806f(C4662R.drawable.nsdk_rr_checkpoint_dot_bg), 1.0f));
        c3590g.m15539a(m25144b());
        return c3590g;
    }

    /* JADX INFO: renamed from: a */
    public static String m25140a(long j10) {
        if (j10 >= 1000) {
            return (j10 / 1000) + "km";
        }
        return j10 + "m";
    }

    /* JADX INFO: renamed from: a */
    public static String m25142a(String str, boolean z10) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return (!z10 || str.length() <= 6) ? str : str.substring(0, 6).concat("...");
    }

    /* JADX INFO: renamed from: a */
    public static String m25141a(String str) {
        String str2;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] strArrSplit = str.split("-");
        return (strArrSplit == null || strArrSplit.length != 2 || (str2 = strArrSplit[0]) == null || strArrSplit[1] == null || !str2.trim().equals(strArrSplit[1].trim())) ? str : strArrSplit[0];
    }

    /* JADX INFO: renamed from: a */
    public static C7505c m25139a(C3587d c3587d) {
        if (c3587d == null) {
            return null;
        }
        return m25145b(c3587d.m15540b());
    }
}
