package com.artillery.wechat.helper;

import android.app.Activity;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import androidx.core.content.FileProvider;
import com.artillery.wechat.exts.C2764c;
import com.artillery.wechat.helper.C2805t;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import p687vo.C19614g0;
import p739xn.C20221e0;
import p739xn.C20233o;
import p739xn.C20234p;

/* JADX INFO: renamed from: com.artillery.wechat.helper.t */
/* JADX INFO: loaded from: classes.dex */
public final class C2805t {

    /* JADX INFO: renamed from: a */
    public static final C2805t f13469a = new C2805t();

    /* JADX INFO: renamed from: b */
    public static final Handler f13470b = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: com.artillery.wechat.helper.t$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final C2801r f13471a;

        /* JADX INFO: renamed from: b */
        public final Uri f13472b;

        public a(C2801r c2801r, Uri uri) {
            c2801r.getClass();
            uri.getClass();
            this.f13471a = c2801r;
            this.f13472b = uri;
        }

        /* JADX INFO: renamed from: a */
        public final C2801r m12429a() {
            return this.f13471a;
        }

        /* JADX INFO: renamed from: b */
        public final Uri m12430b() {
            return this.f13472b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return C15526s.m79938b(this.f13471a, aVar.f13471a) && C15526s.m79938b(this.f13472b, aVar.f13472b);
        }

        public int hashCode() {
            return (this.f13471a.hashCode() * 31) + this.f13472b.hashCode();
        }

        public String toString() {
            return "PreparedExport(archive=" + this.f13471a + ", uri=" + this.f13472b + ")";
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m12426a(Object obj, Context context, String str, InterfaceC16567l interfaceC16567l, InterfaceC16567l interfaceC16567l2) {
        Object objM95611b;
        Throwable thM95614e = C20233o.m95614e(obj);
        if (thM95614e != null) {
            try {
                interfaceC16567l2.invoke(thM95614e);
                C20233o.m95611b(C20221e0.f100007a);
                return;
            } catch (Throwable th2) {
                C20233o.a aVar = C20233o.f100018b;
                C20233o.m95611b(C20234p.m95620a(th2));
                return;
            }
        }
        a aVar2 = (a) obj;
        try {
            f13469a.m12427a(context, str, aVar2);
            objM95611b = C20233o.m95611b(C20221e0.f100007a);
        } catch (Throwable th3) {
            C20233o.a aVar3 = C20233o.f100018b;
            objM95611b = C20233o.m95611b(C20234p.m95620a(th3));
        }
        if (C20233o.m95617h(objM95611b)) {
            try {
                interfaceC16567l.invoke(aVar2.m12430b());
                C20233o.m95611b(C20221e0.f100007a);
            } catch (Throwable th4) {
                C20233o.a aVar4 = C20233o.f100018b;
                C20233o.m95611b(C20234p.m95620a(th4));
            }
        }
        Throwable thM95614e2 = C20233o.m95614e(objM95611b);
        if (thM95614e2 != null) {
            try {
                interfaceC16567l2.invoke(thM95614e2);
                C20233o.m95611b(C20221e0.f100007a);
            } catch (Throwable th5) {
                C20233o.a aVar5 = C20233o.f100018b;
                C20233o.m95611b(C20234p.m95620a(th5));
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static final C20221e0 m12425a(Context context, final Context context2, final String str, final InterfaceC16567l interfaceC16567l, final InterfaceC16567l interfaceC16567l2) {
        Object objM95611b;
        try {
            C20233o.a aVar = C20233o.f100018b;
            C2764c c2764c = C2764c.f13126a;
            context.getClass();
            c2764c.m11977a(context);
            C2801r c2801rM12414a = C2803s.m12414a(C2803s.f13462a, context, c2764c.m11983c(context), 0L, 4, null);
            Uri uriForFile = FileProvider.getUriForFile(context, context.getPackageName() + ".fileprovider", c2801rM12414a.m12411a());
            uriForFile.getClass();
            objM95611b = C20233o.m95611b(new a(c2801rM12414a, uriForFile));
        } catch (Throwable th2) {
            C20233o.a aVar2 = C20233o.f100018b;
            objM95611b = C20233o.m95611b(C20234p.m95620a(th2));
        }
        final Object obj = objM95611b;
        f13470b.post(new Runnable() { // from class: i8.g0
            @Override // java.lang.Runnable
            public final void run() {
                C2805t.m12426a(obj, context2, str, interfaceC16567l, interfaceC16567l2);
            }
        });
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: a */
    public final void m12428a(final Context context, final String str, final InterfaceC16567l interfaceC16567l, final InterfaceC16567l interfaceC16567l2) {
        context.getClass();
        str.getClass();
        interfaceC16567l.getClass();
        interfaceC16567l2.getClass();
        final Context applicationContext = context.getApplicationContext();
        C2764c.f13126a.m11980a(new InterfaceC16556a() { // from class: i8.h0
            @Override // no.InterfaceC16556a
            public final Object invoke() {
                return C2805t.m12425a(applicationContext, context, str, interfaceC16567l2, interfaceC16567l);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final void m12427a(Context context, String str, a aVar) {
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("application/zip");
        intent.putExtra("android.intent.extra.STREAM", aVar.m12430b());
        intent.putExtra("android.intent.extra.SUBJECT", aVar.m12429a().m12411a().getName());
        intent.setClipData(ClipData.newUri(context.getContentResolver(), aVar.m12429a().m12411a().getName(), aVar.m12430b()));
        intent.addFlags(1);
        if (C19614g0.m93923o0(str)) {
            str = "导出微信 SDK 日志";
        }
        Intent intentCreateChooser = Intent.createChooser(intent, str);
        intentCreateChooser.addFlags(1);
        if (!(context instanceof Activity)) {
            intentCreateChooser.addFlags(268435456);
        }
        context.startActivity(intentCreateChooser);
    }
}
