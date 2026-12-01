package com.baidu.navisdk.util.navimageloader;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.baidu.navisdk.util.cache.C7250a;
import com.baidu.navisdk.util.cache.C7251b;
import com.baidu.navisdk.util.worker.AbstractC7417b;
import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.C7418c;
import com.baidu.navisdk.util.worker.C7420e;
import com.baidu.navisdk.widget.naviimageloader.AbstractC7450h;
import com.baidu.navisdk.widget.naviimageloader.C7448f;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.baidu.navisdk.util.navimageloader.d */
/* JADX INFO: loaded from: classes3.dex */
public class C7378d {

    /* JADX INFO: renamed from: a */
    private Map<String, b> f35233a = new HashMap();

    /* JADX INFO: renamed from: b */
    private final Object f35234b = new Object();

    /* JADX INFO: renamed from: com.baidu.navisdk.util.navimageloader.d$a */
    public class a extends AbstractC7417b<String, Bitmap> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ c f35235a;

        /* JADX INFO: renamed from: com.baidu.navisdk.util.navimageloader.d$a$a, reason: collision with other inner class name */
        public class C21540a extends AbstractC7421f<Bitmap, String> {
            public C21540a(String str, Bitmap bitmap) {
                super(str, bitmap);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
            public String execute() {
                ArrayList arrayList;
                b bVar;
                synchronized (C7378d.this.f35234b) {
                    try {
                        arrayList = (C7378d.this.f35233a == null || (bVar = (b) C7378d.this.f35233a.get(a.this.f35235a.f35241c)) == null) ? null : bVar.f35238a;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                K k10 = this.inData;
                int i10 = 0;
                if (k10 == 0 || ((Bitmap) k10).isRecycled()) {
                    if (arrayList != null) {
                        while (i10 < arrayList.size()) {
                            C7378d.this.m38848b((c) arrayList.get(i10));
                            i10++;
                        }
                    } else {
                        a aVar = a.this;
                        C7378d.this.m38848b(aVar.f35235a);
                    }
                } else if (arrayList != null) {
                    while (i10 < arrayList.size()) {
                        C7378d.this.m38844a((Bitmap) this.inData, (c) arrayList.get(i10));
                        i10++;
                    }
                } else {
                    a aVar2 = a.this;
                    C7378d.this.m38844a((Bitmap) this.inData, aVar2.f35235a);
                }
                a aVar3 = a.this;
                C7378d.this.m38850a(aVar3.f35235a.f35241c);
                return null;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, String str2, c cVar) {
            super(str, str2);
            this.f35235a = cVar;
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7417b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void callback(Bitmap bitmap) {
            C7418c.m39119a().mo18732a((AbstractC7421f) new C21540a("BNImageLoaderEngine-submit-2", bitmap), new C7420e(99, 0));
        }

        @Override // com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public Bitmap execute() {
            this.f35235a.run();
            return this.f35235a.m38857a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m38844a(Bitmap bitmap, c cVar) {
        if (!cVar.m38856b() || bitmap == null) {
            return;
        }
        cVar.f35243e.m38815a().mo38813a(cVar.f35241c, bitmap, cVar.f35242d);
        if (cVar.f35243e.m38820f()) {
            if (!C7377c.f35224h.containsKey(cVar.f35240b)) {
                C7377c.f35224h.put(cVar.f35240b, bitmap);
            }
        } else if (cVar.f35243e.m38818d() && !cVar.f35245g.containsKey(cVar.f35240b)) {
            cVar.f35245g.put(cVar.f35240b, bitmap);
        }
        InterfaceC7379e interfaceC7379e = cVar.f35244f;
        if (interfaceC7379e != null) {
            interfaceC7379e.mo34949a(cVar.f35241c, cVar.f35242d, bitmap, cVar.f35247i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m38848b(c cVar) {
        if (cVar.m38856b()) {
            cVar.f35243e.m38815a().mo38814a(cVar.f35241c, cVar.f35243e.m38816b(), cVar.f35242d);
            InterfaceC7379e interfaceC7379e = cVar.f35244f;
            if (interfaceC7379e != null) {
                interfaceC7379e.mo34949a(cVar.f35241c, cVar.f35242d, null, cVar.f35247i);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.util.navimageloader.d$c */
    public static class c implements Runnable {

        /* JADX INFO: renamed from: a */
        String f35239a;

        /* JADX INFO: renamed from: b */
        String f35240b;

        /* JADX INFO: renamed from: c */
        String f35241c;

        /* JADX INFO: renamed from: d */
        ImageView f35242d;

        /* JADX INFO: renamed from: e */
        C7376b f35243e;

        /* JADX INFO: renamed from: f */
        InterfaceC7379e f35244f;

        /* JADX INFO: renamed from: g */
        C7250a f35245g;

        /* JADX INFO: renamed from: h */
        Bitmap f35246h;

        /* JADX INFO: renamed from: i */
        int f35247i;

        public c(String str, String str2, String str3, ImageView imageView, C7376b c7376b, InterfaceC7379e interfaceC7379e, C7250a c7250a) {
            this.f35239a = str2;
            this.f35241c = str3;
            this.f35242d = imageView;
            this.f35243e = c7376b;
            this.f35244f = interfaceC7379e;
            this.f35245g = c7250a;
            this.f35240b = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public boolean m38856b() {
            return (this.f35241c == null || this.f35245g == null || this.f35243e == null) ? false : true;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (m38856b()) {
                Bitmap bitmapM37970a = C7251b.m37970a(this.f35239a);
                this.f35246h = bitmapM37970a;
                if (bitmapM37970a != null) {
                    this.f35247i = 1;
                    return;
                }
                try {
                    new C7448f().m39213a(this.f35241c, new a());
                } catch (Exception unused) {
                    this.f35246h = null;
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public Bitmap m38857a() {
            return this.f35246h;
        }

        /* JADX INFO: renamed from: com.baidu.navisdk.util.navimageloader.d$c$a */
        public class a extends AbstractC7450h {
            public a() {
            }

            @Override // com.baidu.navisdk.widget.naviimageloader.AbstractC7450h
            /* JADX INFO: renamed from: a */
            public void mo38858a(Bitmap bitmap) {
                c cVar = c.this;
                cVar.f35246h = bitmap;
                if (bitmap == null || !cVar.f35243e.m38819e()) {
                    return;
                }
                c cVar2 = c.this;
                cVar2.f35245g.m37966a(cVar2.f35239a, cVar2.f35246h);
            }

            @Override // com.baidu.navisdk.widget.naviimageloader.C7449g
            /* JADX INFO: renamed from: a */
            public void mo38859a(Throwable th2) {
                c.this.f35246h = null;
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.util.navimageloader.d$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        private ArrayList<c> f35238a;

        public b(c cVar) {
            ArrayList<c> arrayList = new ArrayList<>();
            this.f35238a = arrayList;
            arrayList.add(cVar);
        }

        /* JADX INFO: renamed from: a */
        public void m38854a(c cVar) {
            this.f35238a.add(cVar);
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m38851a(String str, c cVar) {
        synchronized (this.f35234b) {
            try {
                if (cVar == null) {
                    return false;
                }
                if (this.f35233a == null) {
                    this.f35233a = new HashMap();
                }
                boolean zContainsKey = this.f35233a.containsKey(str);
                Map<String, b> map = this.f35233a;
                if (zContainsKey) {
                    b bVar = map.get(str);
                    if (bVar != null) {
                        bVar.m38854a(cVar);
                    }
                    return false;
                }
                map.put(str, new b(cVar));
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m38850a(String str) {
        synchronized (this.f35234b) {
            try {
                Map<String, b> map = this.f35233a;
                if (map != null) {
                    map.remove(str);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m38849a(c cVar) {
        if (cVar == null) {
            return;
        }
        C7418c.m39119a().mo39123a((AbstractC7417b) new a("BNImageLoaderEngine-submit", null, cVar), new C7420e(99, 0));
    }
}
