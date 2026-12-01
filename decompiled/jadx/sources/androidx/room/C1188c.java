package androidx.room;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import bo.InterfaceC2018i;
import com.baidu.navisdk.comapi.routeguide.RouteGuideParams;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import java.io.File;
import java.io.InputStream;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import p406j5.C14765i;
import p451l5.InterfaceC15634c;
import p474m5.InterfaceC15908d;
import p614rp.C18237m;

/* JADX INFO: renamed from: androidx.room.c */
/* JADX INFO: loaded from: classes.dex */
public class C1188c {

    /* JADX INFO: renamed from: a */
    public final Context f5501a;

    /* JADX INFO: renamed from: b */
    public final String f5502b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC15908d.c f5503c;

    /* JADX INFO: renamed from: d */
    public final AbstractC1189c0.e f5504d;

    /* JADX INFO: renamed from: e */
    public final List<AbstractC1189c0.b> f5505e;

    /* JADX INFO: renamed from: f */
    public final boolean f5506f;

    /* JADX INFO: renamed from: g */
    public final AbstractC1189c0.d f5507g;

    /* JADX INFO: renamed from: h */
    public final Executor f5508h;

    /* JADX INFO: renamed from: i */
    public final Executor f5509i;

    /* JADX INFO: renamed from: j */
    public final Intent f5510j;

    /* JADX INFO: renamed from: k */
    public final boolean f5511k;

    /* JADX INFO: renamed from: l */
    public final boolean f5512l;

    /* JADX INFO: renamed from: m */
    public final Set<Integer> f5513m;

    /* JADX INFO: renamed from: n */
    public final String f5514n;

    /* JADX INFO: renamed from: o */
    public final File f5515o;

    /* JADX INFO: renamed from: p */
    public final Callable<InputStream> f5516p;

    /* JADX INFO: renamed from: q */
    public final List<Object> f5517q;

    /* JADX INFO: renamed from: r */
    public final List<Object> f5518r;

    /* JADX INFO: renamed from: s */
    public final boolean f5519s;

    /* JADX INFO: renamed from: t */
    public final InterfaceC15634c f5520t;

    /* JADX INFO: renamed from: u */
    public final InterfaceC2018i f5521u;

    /* JADX INFO: renamed from: v */
    public final boolean f5522v;

    /* JADX INFO: renamed from: w */
    public boolean f5523w;

    /* JADX INFO: renamed from: x */
    public int f5524x;

    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"LambdaLast"})
    public C1188c(Context context, String str, InterfaceC15908d.c cVar, AbstractC1189c0.e eVar, List<? extends AbstractC1189c0.b> list, boolean z10, AbstractC1189c0.d dVar, Executor executor, Executor executor2, Intent intent, boolean z11, boolean z12, Set<Integer> set, String str2, File file, Callable<InputStream> callable, AbstractC1189c0.f fVar, List<? extends Object> list2, List<Object> list3, boolean z13, InterfaceC15634c interfaceC15634c, InterfaceC2018i interfaceC2018i) {
        context.getClass();
        eVar.getClass();
        dVar.getClass();
        executor.getClass();
        executor2.getClass();
        list2.getClass();
        list3.getClass();
        this.f5501a = context;
        this.f5502b = str;
        this.f5503c = cVar;
        this.f5504d = eVar;
        this.f5505e = list;
        this.f5506f = z10;
        this.f5507g = dVar;
        this.f5508h = executor;
        this.f5509i = executor2;
        this.f5510j = intent;
        this.f5511k = z11;
        this.f5512l = z12;
        this.f5513m = set;
        this.f5514n = str2;
        this.f5515o = file;
        this.f5516p = callable;
        this.f5517q = list2;
        this.f5518r = list3;
        this.f5519s = z13;
        this.f5520t = interfaceC15634c;
        this.f5521u = interfaceC2018i;
        this.f5522v = intent != null;
        this.f5523w = true;
        this.f5524x = 25;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public static /* synthetic */ C1188c m6440b(C1188c c1188c, Context context, String str, InterfaceC15908d.c cVar, AbstractC1189c0.e eVar, List list, boolean z10, AbstractC1189c0.d dVar, Executor executor, Executor executor2, Intent intent, boolean z11, boolean z12, Set set, String str2, File file, Callable callable, AbstractC1189c0.f fVar, List list2, List list3, boolean z13, InterfaceC15634c interfaceC15634c, InterfaceC2018i interfaceC2018i, int i10, Object obj) {
        AbstractC1189c0.f fVar2;
        InterfaceC2018i interfaceC2018i2;
        InterfaceC15634c interfaceC15634c2;
        if (obj != null) {
            C18237m.m88688a("Super calls with default arguments not supported in this target, function: copy");
            return null;
        }
        Context context2 = (i10 & 1) != 0 ? c1188c.f5501a : context;
        String str3 = (i10 & 2) != 0 ? c1188c.f5502b : str;
        InterfaceC15908d.c cVar2 = (i10 & 4) != 0 ? c1188c.f5503c : cVar;
        AbstractC1189c0.e eVar2 = (i10 & 8) != 0 ? c1188c.f5504d : eVar;
        List list4 = (i10 & 16) != 0 ? c1188c.f5505e : list;
        boolean z14 = (i10 & 32) != 0 ? c1188c.f5506f : z10;
        AbstractC1189c0.d dVar2 = (i10 & 64) != 0 ? c1188c.f5507g : dVar;
        Executor executor3 = (i10 & 128) != 0 ? c1188c.f5508h : executor;
        Executor executor4 = (i10 & 256) != 0 ? c1188c.f5509i : executor2;
        Intent intent2 = (i10 & 512) != 0 ? c1188c.f5510j : intent;
        boolean z15 = (i10 & 1024) != 0 ? c1188c.f5511k : z11;
        boolean z16 = (i10 & 2048) != 0 ? c1188c.f5512l : z12;
        Set set2 = (i10 & 4096) != 0 ? c1188c.f5513m : set;
        String str4 = (i10 & 8192) != 0 ? c1188c.f5514n : str2;
        Context context3 = context2;
        File file2 = (i10 & 16384) != 0 ? c1188c.f5515o : file;
        Callable callable2 = (i10 & 32768) != 0 ? c1188c.f5516p : callable;
        if ((i10 & 65536) != 0) {
            c1188c.getClass();
            fVar2 = null;
        } else {
            fVar2 = fVar;
        }
        Callable callable3 = callable2;
        List list5 = (i10 & 131072) != 0 ? c1188c.f5517q : list2;
        List list6 = (i10 & RouteGuideParams.EnlargeMapHideType.HIDE_FRONT) != 0 ? c1188c.f5518r : list3;
        boolean z17 = (i10 & 524288) != 0 ? c1188c.f5519s : z13;
        InterfaceC15634c interfaceC15634c3 = (i10 & 1048576) != 0 ? c1188c.f5520t : interfaceC15634c;
        if ((i10 & BmLocated.ALIGN_BOTTOM) != 0) {
            interfaceC15634c2 = interfaceC15634c3;
            interfaceC2018i2 = c1188c.f5521u;
        } else {
            interfaceC2018i2 = interfaceC2018i;
            interfaceC15634c2 = interfaceC15634c3;
        }
        return c1188c.m6441a(context3, str3, cVar2, eVar2, list4, z14, dVar2, executor3, executor4, intent2, z15, z16, set2, str4, file2, callable3, fVar2, list5, list6, z17, interfaceC15634c2, interfaceC2018i2);
    }

    /* JADX INFO: renamed from: a */
    public final C1188c m6441a(Context context, String str, InterfaceC15908d.c cVar, AbstractC1189c0.e eVar, List<? extends AbstractC1189c0.b> list, boolean z10, AbstractC1189c0.d dVar, Executor executor, Executor executor2, Intent intent, boolean z11, boolean z12, Set<Integer> set, String str2, File file, Callable<InputStream> callable, AbstractC1189c0.f fVar, List<? extends Object> list2, List<Object> list3, boolean z13, InterfaceC15634c interfaceC15634c, InterfaceC2018i interfaceC2018i) {
        context.getClass();
        eVar.getClass();
        dVar.getClass();
        executor.getClass();
        executor2.getClass();
        list2.getClass();
        list3.getClass();
        C1188c c1188c = new C1188c(context, str, cVar, eVar, list, z10, dVar, executor, executor2, intent, z11, z12, set, str2, file, callable, fVar, list2, list3, z13, interfaceC15634c, interfaceC2018i);
        c1188c.f5523w = this.f5523w;
        c1188c.f5524x = this.f5524x;
        return c1188c;
    }

    /* JADX INFO: renamed from: c */
    public final Set<Integer> m6442c() {
        return this.f5513m;
    }

    /* JADX INFO: renamed from: d */
    public final int m6443d() {
        return this.f5524x;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m6444e() {
        return this.f5523w;
    }

    /* JADX INFO: renamed from: f */
    public boolean m6445f(int i10, int i11) {
        return C14765i.m76540d(this, i10, i11);
    }

    /* JADX INFO: renamed from: g */
    public final void m6446g(boolean z10) {
        this.f5523w = z10;
    }
}
