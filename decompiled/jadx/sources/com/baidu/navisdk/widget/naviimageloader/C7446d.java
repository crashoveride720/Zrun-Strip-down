package com.baidu.navisdk.widget.naviimageloader;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.baidu.navisdk.util.worker.AbstractC7417b;
import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.C7418c;
import com.baidu.navisdk.util.worker.C7420e;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.baidu.navisdk.widget.naviimageloader.d */
/* JADX INFO: loaded from: classes3.dex */
public class C7446d {

    /* JADX INFO: renamed from: a */
    private Map<String, b> f35661a = new HashMap();

    /* JADX INFO: renamed from: b */
    private final Object f35662b = new Object();

    /* JADX INFO: renamed from: com.baidu.navisdk.widget.naviimageloader.d$a */
    public class a extends AbstractC7417b<String, Bitmap> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ c f35663a;

        /* JADX INFO: renamed from: com.baidu.navisdk.widget.naviimageloader.d$a$a, reason: collision with other inner class name */
        public class C21542a extends AbstractC7421f<Bitmap, String> {
            public C21542a(String str, Bitmap bitmap) {
                super(str, bitmap);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
            public String execute() {
                ArrayList arrayList;
                b bVar;
                synchronized (C7446d.this.f35662b) {
                    try {
                        arrayList = (C7446d.this.f35661a == null || (bVar = (b) C7446d.this.f35661a.get(a.this.f35663a.f35669c)) == null) ? null : bVar.f35666a;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                K k10 = this.inData;
                int i10 = 0;
                if (k10 == 0 || ((Bitmap) k10).isRecycled()) {
                    if (arrayList != null) {
                        while (i10 < arrayList.size()) {
                            C7446d.this.m39203b((c) arrayList.get(i10));
                            i10++;
                        }
                    } else {
                        a aVar = a.this;
                        C7446d.this.m39203b(aVar.f35663a);
                    }
                } else if (arrayList != null) {
                    while (i10 < arrayList.size()) {
                        C7446d.this.m39199a((Bitmap) this.inData, (c) arrayList.get(i10));
                        i10++;
                    }
                } else {
                    a aVar2 = a.this;
                    C7446d.this.m39199a((Bitmap) this.inData, aVar2.f35663a);
                }
                a aVar3 = a.this;
                C7446d.this.m39205a(aVar3.f35663a.f35669c);
                return null;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, String str2, c cVar) {
            super(str, str2);
            this.f35663a = cVar;
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7417b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void callback(Bitmap bitmap) {
            C7418c.m39119a().mo18732a((AbstractC7421f) new C21542a("BNImageLoaderEngine-submit-2", bitmap), new C7420e(99, 0));
        }

        @Override // com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public Bitmap execute() {
            this.f35663a.run();
            return this.f35663a.m39212a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m39199a(Bitmap bitmap, c cVar) {
        if (!cVar.m39211b() || bitmap == null) {
            return;
        }
        cVar.f35671e.m39171a().mo39169a(cVar.f35669c, bitmap, cVar.f35670d);
        if (cVar.f35671e.m39176f()) {
            if (!C7445c.f35652h.containsKey(cVar.f35668b)) {
                C7445c.f35652h.put(cVar.f35668b, bitmap);
            }
        } else if (cVar.f35671e.m39174d() && !cVar.f35673g.containsKey(cVar.f35668b)) {
            cVar.f35673g.put(cVar.f35668b, bitmap);
        }
        InterfaceC7447e interfaceC7447e = cVar.f35672f;
        if (interfaceC7447e != null) {
            interfaceC7447e.mo29460a(cVar.f35669c, cVar.f35670d, bitmap, cVar.f35675i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m39203b(c cVar) {
        if (cVar.m39211b()) {
            cVar.f35671e.m39171a().mo39170a(cVar.f35669c, cVar.f35671e.m39172b(), cVar.f35670d);
            InterfaceC7447e interfaceC7447e = cVar.f35672f;
            if (interfaceC7447e != null) {
                interfaceC7447e.mo29460a(cVar.f35669c, cVar.f35670d, null, cVar.f35675i);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.widget.naviimageloader.d$c */
    public static class c implements Runnable {

        /* JADX INFO: renamed from: a */
        String f35667a;

        /* JADX INFO: renamed from: b */
        String f35668b;

        /* JADX INFO: renamed from: c */
        String f35669c;

        /* JADX INFO: renamed from: d */
        ImageView f35670d;

        /* JADX INFO: renamed from: e */
        C7444b f35671e;

        /* JADX INFO: renamed from: f */
        InterfaceC7447e f35672f;

        /* JADX INFO: renamed from: g */
        C7451i f35673g;

        /* JADX INFO: renamed from: h */
        Bitmap f35674h;

        /* JADX INFO: renamed from: i */
        int f35675i;

        public c(String str, String str2, String str3, ImageView imageView, C7444b c7444b, InterfaceC7447e interfaceC7447e, C7451i c7451i) {
            this.f35667a = str2;
            this.f35669c = str3;
            this.f35670d = imageView;
            this.f35671e = c7444b;
            this.f35672f = interfaceC7447e;
            this.f35673g = c7451i;
            this.f35668b = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public boolean m39211b() {
            return (this.f35669c == null || this.f35673g == null || this.f35671e == null) ? false : true;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (m39211b()) {
                Bitmap bitmapM39221a = C7452j.m39221a(this.f35667a);
                this.f35674h = bitmapM39221a;
                if (bitmapM39221a != null) {
                    this.f35675i = 1;
                    return;
                }
                try {
                    new C7448f().m39213a(this.f35669c, new a());
                } catch (Exception unused) {
                    this.f35674h = null;
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public Bitmap m39212a() {
            return this.f35674h;
        }

        /* JADX INFO: renamed from: com.baidu.navisdk.widget.naviimageloader.d$c$a */
        public class a extends AbstractC7450h {
            public a() {
            }

            @Override // com.baidu.navisdk.widget.naviimageloader.AbstractC7450h
            /* JADX INFO: renamed from: a */
            public void mo38858a(Bitmap bitmap) {
                c cVar = c.this;
                cVar.f35674h = bitmap;
                if (bitmap == null || !cVar.f35671e.m39175e()) {
                    return;
                }
                c cVar2 = c.this;
                cVar2.f35673g.m39218a(cVar2.f35667a, cVar2.f35674h);
            }

            @Override // com.baidu.navisdk.widget.naviimageloader.C7449g
            /* JADX INFO: renamed from: a */
            public void mo38859a(Throwable th2) {
                c.this.f35674h = null;
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.widget.naviimageloader.d$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        private ArrayList<c> f35666a;

        public b(c cVar) {
            ArrayList<c> arrayList = new ArrayList<>();
            this.f35666a = arrayList;
            arrayList.add(cVar);
        }

        /* JADX INFO: renamed from: a */
        public void m39209a(c cVar) {
            this.f35666a.add(cVar);
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m39206a(String str, c cVar) {
        synchronized (this.f35662b) {
            try {
                if (cVar == null) {
                    return false;
                }
                if (this.f35661a == null) {
                    this.f35661a = new HashMap();
                }
                boolean zContainsKey = this.f35661a.containsKey(str);
                Map<String, b> map = this.f35661a;
                if (zContainsKey) {
                    b bVar = map.get(str);
                    if (bVar != null) {
                        bVar.m39209a(cVar);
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
    public void m39205a(String str) {
        synchronized (this.f35662b) {
            try {
                Map<String, b> map = this.f35661a;
                if (map != null) {
                    map.remove(str);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m39204a(c cVar) {
        if (cVar == null) {
            return;
        }
        C7418c.m39119a().mo39123a((AbstractC7417b) new a("BNImageLoaderEngine-submit", null, cVar), new C7420e(99, 0));
    }
}
