package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.os.Looper;
import android.view.View;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.C8648d;
import com.google.android.gms.common.internal.C8690k;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p518og.InterfaceFutureC16850n;
import p641te.C18881c;
import p657ud.C19070s;
import p781zd.C21182m0;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class do0 implements ho0 {

    /* JADX INFO: renamed from: l */
    public static final List f46074l = Collections.synchronizedList(new ArrayList());

    /* JADX INFO: renamed from: a */
    public final id5 f46075a;

    /* JADX INFO: renamed from: b */
    public final LinkedHashMap f46076b;

    /* JADX INFO: renamed from: e */
    public final Context f46079e;

    /* JADX INFO: renamed from: f */
    public boolean f46080f;

    /* JADX INFO: renamed from: g */
    public final zzceo f46081g;

    /* JADX INFO: renamed from: c */
    public final List f46077c = new ArrayList();

    /* JADX INFO: renamed from: d */
    public final List f46078d = new ArrayList();

    /* JADX INFO: renamed from: h */
    public final Object f46082h = new Object();

    /* JADX INFO: renamed from: i */
    public HashSet f46083i = new HashSet();

    /* JADX INFO: renamed from: j */
    public boolean f46084j = false;

    /* JADX INFO: renamed from: k */
    public boolean f46085k = false;

    public do0(Context context, VersionInfoParcel versionInfoParcel, zzceo zzceoVar, String str, eo0 eo0Var) {
        C8690k.m45798j(zzceoVar, "SafeBrowsing config is not present.");
        this.f46079e = context.getApplicationContext() != null ? context.getApplicationContext() : context;
        this.f46076b = new LinkedHashMap();
        this.f46081g = zzceoVar;
        Iterator it = zzceoVar.zze.iterator();
        while (it.hasNext()) {
            this.f46083i.add(((String) it.next()).toLowerCase(Locale.ENGLISH));
        }
        this.f46083i.remove("cookie".toLowerCase(Locale.ENGLISH));
        id5 id5VarM50708i0 = if5.m50708i0();
        id5VarM50708i0.m50696N(9);
        if (str != null) {
            id5VarM50708i0.m50684B(str);
            id5VarM50708i0.m50685C(str);
        }
        kd5 kd5VarM52272f0 = ld5.m52272f0();
        String str2 = this.f46081g.zza;
        if (str2 != null) {
            kd5VarM52272f0.m51782A(str2);
        }
        id5VarM50708i0.m50686D((ld5) kd5VarM52272f0.m48133v());
        ue5 ue5VarM56955f0 = ve5.m56955f0();
        ue5VarM56955f0.m56569C(C18881c.m91789a(this.f46079e).m91788g());
        String str3 = versionInfoParcel.afmaVersion;
        if (str3 != null) {
            ue5VarM56955f0.m56567A(str3);
        }
        long jM45664a = C8648d.m45663f().m45664a(this.f46079e);
        if (jM45664a > 0) {
            ue5VarM56955f0.m56568B(jM45664a);
        }
        id5VarM50708i0.m50693K((ve5) ue5VarM56955f0.m48133v());
        this.f46075a = id5VarM50708i0;
    }

    @Override // com.google.android.gms.internal.ads.ho0
    /* JADX INFO: renamed from: G0 */
    public final void mo48292G0() {
        synchronized (this.f46082h) {
            this.f46076b.keySet();
            InterfaceFutureC16850n interfaceFutureC16850nM51318a = jf4.m51318a(Collections.EMPTY_MAP);
            pe4 pe4Var = new pe4() { // from class: com.google.android.gms.internal.ads.zn0
                @Override // com.google.android.gms.internal.ads.pe4
                /* JADX INFO: renamed from: a */
                public final /* synthetic */ InterfaceFutureC16850n mo46697a(Object obj) {
                    return this.f61179a.m48296d((Map) obj);
                }
            };
            tf4 tf4Var = kq0.f51524h;
            InterfaceFutureC16850n interfaceFutureC16850nM51327j = jf4.m51327j(interfaceFutureC16850nM51318a, pe4Var, tf4Var);
            InterfaceFutureC16850n interfaceFutureC16850nM51326i = jf4.m51326i(interfaceFutureC16850nM51327j, 10L, TimeUnit.SECONDS, kq0.f51520d);
            jf4.m51336s(interfaceFutureC16850nM51327j, new yn0(this, interfaceFutureC16850nM51326i), tf4Var);
            f46074l.add(interfaceFutureC16850nM51326i);
        }
    }

    @Override // com.google.android.gms.internal.ads.ho0
    /* JADX INFO: renamed from: a */
    public final void mo48293a(String str, Map map, int i10) {
        int iM55108a;
        synchronized (this.f46082h) {
            if (i10 == 3) {
                try {
                    this.f46085k = true;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            LinkedHashMap linkedHashMap = this.f46076b;
            if (linkedHashMap.containsKey(str)) {
                if (i10 == 3 && (iM55108a = re5.m55108a(3)) != 0) {
                    ((se5) linkedHashMap.get(str)).m55644E(iM55108a);
                }
                return;
            }
            se5 se5VarM56114h0 = te5.m56114h0();
            int iM55108a2 = re5.m55108a(i10);
            if (iM55108a2 != 0) {
                se5VarM56114h0.m55644E(iM55108a2);
            }
            se5VarM56114h0.m55640A(linkedHashMap.size());
            se5VarM56114h0.m55641B(str);
            wd5 wd5VarM58662f0 = zd5.m58662f0();
            if (!this.f46083i.isEmpty() && map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    String str2 = entry.getKey() != null ? (String) entry.getKey() : "";
                    String str3 = entry.getValue() != null ? (String) entry.getValue() : "";
                    if (this.f46083i.contains(str2.toLowerCase(Locale.ENGLISH))) {
                        ud5 ud5VarM56942f0 = vd5.m56942f0();
                        ud5VarM56942f0.m56539A(c85.m47684J(str2));
                        ud5VarM56942f0.m56540B(c85.m47684J(str3));
                        wd5VarM58662f0.m57365A((vd5) ud5VarM56942f0.m48133v());
                    }
                }
            }
            se5VarM56114h0.m55642C((zd5) wd5VarM58662f0.m48133v());
            linkedHashMap.put(str, se5VarM56114h0);
        }
    }

    @Override // com.google.android.gms.internal.ads.ho0
    /* JADX INFO: renamed from: b */
    public final void mo48294b(View view) {
        Bitmap bitmapCreateBitmap;
        if (this.f46081g.zzc && !this.f46084j) {
            C19070s.m92441g();
            final Bitmap bitmap = null;
            if (view != null) {
                try {
                    boolean zIsDrawingCacheEnabled = view.isDrawingCacheEnabled();
                    view.setDrawingCacheEnabled(true);
                    Bitmap drawingCache = view.getDrawingCache();
                    bitmapCreateBitmap = drawingCache != null ? Bitmap.createBitmap(drawingCache) : null;
                    try {
                        view.setDrawingCacheEnabled(zIsDrawingCacheEnabled);
                    } catch (RuntimeException e10) {
                        e = e10;
                        int i10 = C21183m1.f102850b;
                        C0195o.m905d("Fail to capture the web view", e);
                    }
                } catch (RuntimeException e11) {
                    e = e11;
                    bitmapCreateBitmap = null;
                }
                if (bitmapCreateBitmap == null) {
                    try {
                        int width = view.getWidth();
                        int height = view.getHeight();
                        if (width == 0 || height == 0) {
                            int i11 = C21183m1.f102850b;
                            C0195o.m907f("Width or height of view is zero");
                        } else {
                            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.RGB_565);
                            Canvas canvas = new Canvas(bitmapCreateBitmap2);
                            view.layout(0, 0, width, height);
                            view.draw(canvas);
                            bitmap = bitmapCreateBitmap2;
                        }
                    } catch (RuntimeException e12) {
                        int i12 = C21183m1.f102850b;
                        C0195o.m905d("Fail to capture the webview", e12);
                    }
                } else {
                    bitmap = bitmapCreateBitmap;
                }
            }
            if (bitmap == null) {
                go0.m49811a("Failed to capture the webview bitmap.");
                return;
            }
            this.f46084j = true;
            Runnable runnable = new Runnable() { // from class: com.google.android.gms.internal.ads.co0
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f45427a.m48295c(bitmap);
                }
            };
            if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
                runnable.run();
            } else {
                kq0.f51517a.execute(runnable);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ void m48295c(Bitmap bitmap) {
        b85 b85VarM47686h = c85.m47686h();
        bitmap.compress(Bitmap.CompressFormat.PNG, 0, b85VarM47686h);
        synchronized (this.f46082h) {
            id5 id5Var = this.f46075a;
            me5 me5VarM53827f0 = oe5.m53827f0();
            me5VarM53827f0.m52779B(b85VarM47686h.m46872g());
            me5VarM53827f0.m52778A("image/png");
            me5VarM53827f0.m52780C(2);
            id5Var.m50692J((oe5) me5VarM53827f0.m48133v());
        }
    }

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceFutureC16850n m48296d(Map map) {
        int length;
        se5 se5Var;
        InterfaceFutureC16850n interfaceFutureC16850nM51328k;
        if (map != null) {
            try {
                for (String str : map.keySet()) {
                    JSONArray jSONArrayOptJSONArray = new JSONObject((String) map.get(str)).optJSONArray("matches");
                    if (jSONArrayOptJSONArray != null) {
                        Object obj = this.f46082h;
                        synchronized (obj) {
                            try {
                                length = jSONArrayOptJSONArray.length();
                                synchronized (obj) {
                                    se5Var = (se5) this.f46076b.get(str);
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                        if (se5Var == null) {
                            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 50);
                            sb2.append("Cannot find the corresponding resource object for ");
                            sb2.append(str);
                            go0.m49811a(sb2.toString());
                        } else {
                            for (int i10 = 0; i10 < length; i10++) {
                                se5Var.m55643D(jSONArrayOptJSONArray.getJSONObject(i10).getString("threat_type"));
                            }
                            this.f46080f = (length > 0) | this.f46080f;
                        }
                    }
                }
            } catch (JSONException e10) {
                if (((Boolean) n60.f53141a.m53280e()).booleanValue()) {
                    int i11 = C21183m1.f102850b;
                    C0195o.m903b("Failed to get SafeBrowsing metadata", e10);
                }
                return jf4.m51320c(new Exception("Safebrowsing report transmission failed."));
            }
        }
        if (this.f46080f) {
            synchronized (this.f46082h) {
                this.f46075a.m50696N(10);
            }
        }
        boolean z10 = this.f46080f;
        if (!(z10 && this.f46081g.zzg) && (!(this.f46085k && this.f46081g.zzf) && (z10 || !this.f46081g.zzd))) {
            return jf4.m51318a(null);
        }
        synchronized (this.f46082h) {
            try {
                Iterator it = this.f46076b.values().iterator();
                while (it.hasNext()) {
                    this.f46075a.m50688F((te5) ((se5) it.next()).m48133v());
                }
                id5 id5Var = this.f46075a;
                id5Var.m50694L(this.f46077c);
                id5Var.m50695M(this.f46078d);
                if (go0.m49812b()) {
                    String strM50683A = id5Var.m50683A();
                    String strM50689G = id5Var.m50689G();
                    StringBuilder sb3 = new StringBuilder(String.valueOf(strM50683A).length() + 38 + String.valueOf(strM50689G).length() + 15);
                    sb3.append("Sending SB report\n  url: ");
                    sb3.append(strM50683A);
                    sb3.append("\n  clickUrl: ");
                    sb3.append(strM50689G);
                    sb3.append("\n  resources: \n");
                    StringBuilder sb4 = new StringBuilder(sb3.toString());
                    for (te5 te5Var : id5Var.m50687E()) {
                        sb4.append("    [");
                        sb4.append(te5Var.m56117g0());
                        sb4.append("] ");
                        sb4.append(te5Var.m56116f0());
                    }
                    go0.m49811a(sb4.toString());
                }
                InterfaceFutureC16850n interfaceFutureC16850nM98901b = new C21182m0(this.f46079e).m98901b(1, this.f46081g.zzb, null, ((if5) id5Var.m48133v()).m51687e());
                if (go0.m49812b()) {
                    interfaceFutureC16850nM98901b.mo245e(new Runnable() { // from class: com.google.android.gms.internal.ads.bo0
                        @Override // java.lang.Runnable
                        public final /* synthetic */ void run() {
                            List list = do0.f46074l;
                            go0.m49811a("Pinged SB successfully.");
                        }
                    }, kq0.f51517a);
                }
                interfaceFutureC16850nM51328k = jf4.m51328k(interfaceFutureC16850nM98901b, new x54() { // from class: com.google.android.gms.internal.ads.ao0
                    @Override // com.google.android.gms.internal.ads.x54
                    public final /* synthetic */ Object apply(Object obj2) {
                        List list = do0.f46074l;
                        return null;
                    }
                }, kq0.f51524h);
            } catch (Throwable th3) {
                throw th3;
            }
        }
        return interfaceFutureC16850nM51328k;
    }

    @Override // com.google.android.gms.internal.ads.ho0
    /* JADX INFO: renamed from: k */
    public final zzceo mo48297k() {
        return this.f46081g;
    }

    @Override // com.google.android.gms.internal.ads.ho0
    /* JADX INFO: renamed from: o */
    public final void mo48298o(String str) {
        synchronized (this.f46082h) {
            id5 id5Var = this.f46075a;
            try {
                if (str == null) {
                    id5Var.m50691I();
                } else {
                    id5Var.m50690H(str);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.ho0
    public final boolean zzc() {
        return this.f46081g.zzc && !this.f46084j;
    }
}
