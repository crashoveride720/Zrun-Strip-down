package com.baidu.navisdk.module.longlink;

import com.baidu.navisdk.util.worker.loop.HandlerC7426a;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: renamed from: com.baidu.navisdk.module.longlink.b */
/* JADX INFO: loaded from: classes2.dex */
public class C5108b {

    /* JADX INFO: renamed from: a */
    private HandlerC7426a f24626a = new HandlerC7426a("LonglinkDispatcher-DefaultMainLooper");

    /* JADX INFO: renamed from: b */
    private HashMap<JNILonglinkControl.C5106c, InterfaceC5107a> f24627b = new HashMap<>();

    /* JADX INFO: renamed from: c */
    private HashMap<Integer, ArrayList<JNILonglinkControl.C5106c>> f24628c = new HashMap<>();

    /* JADX INFO: renamed from: com.baidu.navisdk.module.longlink.b$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f24629a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ boolean f24630b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ int f24631c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ boolean f24632d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ String f24633e;

        public a(int i10, boolean z10, int i11, boolean z11, String str) {
            this.f24629a = i10;
            this.f24630b = z10;
            this.f24631c = i11;
            this.f24632d = z11;
            this.f24633e = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            ArrayList<JNILonglinkControl.C5106c> arrayList = (ArrayList) C5108b.this.f24628c.get(Integer.valueOf(this.f24629a));
            if (arrayList.isEmpty()) {
                return;
            }
            for (JNILonglinkControl.C5106c c5106c : arrayList) {
                InterfaceC5107a interfaceC5107a = (InterfaceC5107a) C5108b.this.f24627b.get(c5106c);
                if (interfaceC5107a != null) {
                    if (this.f24630b) {
                        interfaceC5107a.mo23445a(c5106c.f24625b, this.f24631c, this.f24632d, this.f24633e);
                    } else {
                        interfaceC5107a.mo23446b(c5106c.f24625b, this.f24631c, this.f24632d, this.f24633e);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m23469a(JNILonglinkControl.C5106c c5106c, InterfaceC5107a interfaceC5107a) {
        this.f24627b.put(c5106c, interfaceC5107a);
        ArrayList<JNILonglinkControl.C5106c> arrayList = this.f24628c.get(Integer.valueOf(c5106c.f24624a));
        if (arrayList != null) {
            arrayList.add(c5106c);
            return;
        }
        ArrayList<JNILonglinkControl.C5106c> arrayList2 = new ArrayList<>();
        arrayList2.add(c5106c);
        this.f24628c.put(Integer.valueOf(c5106c.f24624a), arrayList2);
    }

    /* JADX INFO: renamed from: b */
    public void m23473b(JNILonglinkControl.C5106c c5106c) {
        this.f24627b.remove(c5106c);
        ArrayList<JNILonglinkControl.C5106c> arrayList = this.f24628c.get(Integer.valueOf(c5106c.f24624a));
        if (arrayList != null) {
            arrayList.remove(c5106c);
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m23471a(int i10) {
        return this.f24628c.get(Integer.valueOf(i10)) == null || this.f24628c.get(Integer.valueOf(i10)).isEmpty();
    }

    /* JADX INFO: renamed from: a */
    public boolean m23472a(JNILonglinkControl.C5106c c5106c) {
        return this.f24627b.containsKey(c5106c);
    }

    /* JADX INFO: renamed from: a */
    public void m23470a(boolean z10, int i10, int i11, boolean z11, String str) {
        if (this.f24627b != null) {
            this.f24626a.post(new a(i10, z10, i11, z11, str));
        }
    }
}
