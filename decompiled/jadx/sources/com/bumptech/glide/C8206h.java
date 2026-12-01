package com.bumptech.glide;

import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.C8219f;
import com.bumptech.glide.load.data.InterfaceC8218e;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p010a9.C0169f;
import p010a9.InterfaceC0168e;
import p279d9.C13042a;
import p279d9.C13043b;
import p279d9.C13044c;
import p279d9.C13045d;
import p279d9.C13046e;
import p279d9.C13047f;
import p390i9.C14573a;
import p477m8.InterfaceC15922d;
import p477m8.InterfaceC15929k;
import p477m8.InterfaceC15930l;
import p510o8.C16710i;
import p510o8.C16721t;
import p510o8.InterfaceC16723v;
import p624s8.C18433q;
import p624s8.InterfaceC18431o;
import p624s8.InterfaceC18432p;
import p630t1.InterfaceC18591e;

/* JADX INFO: renamed from: com.bumptech.glide.h */
/* JADX INFO: loaded from: classes3.dex */
public class C8206h {

    /* JADX INFO: renamed from: a */
    public final C18433q f39792a;

    /* JADX INFO: renamed from: b */
    public final C13042a f39793b;

    /* JADX INFO: renamed from: c */
    public final C13046e f39794c;

    /* JADX INFO: renamed from: d */
    public final C13047f f39795d;

    /* JADX INFO: renamed from: e */
    public final C8219f f39796e;

    /* JADX INFO: renamed from: f */
    public final C0169f f39797f;

    /* JADX INFO: renamed from: g */
    public final C13043b f39798g;

    /* JADX INFO: renamed from: h */
    public final C13045d f39799h = new C13045d();

    /* JADX INFO: renamed from: i */
    public final C13044c f39800i = new C13044c();

    /* JADX INFO: renamed from: j */
    public final InterfaceC18591e<List<Throwable>> f39801j;

    /* JADX INFO: renamed from: com.bumptech.glide.h$a */
    public static class a extends RuntimeException {
        public a(String str) {
            super(str);
        }
    }

    /* JADX INFO: renamed from: com.bumptech.glide.h$b */
    public static final class b extends a {
        public b() {
            super("Failed to find image header parser.");
        }
    }

    /* JADX INFO: renamed from: com.bumptech.glide.h$d */
    public static class d extends a {
        public d(Class<?> cls) {
            super("Failed to find result encoder for resource class: " + cls + ", you may need to consider registering a new Encoder for the requested type or DiskCacheStrategy.DATA/DiskCacheStrategy.NONE if caching your transformed resource is unnecessary.");
        }
    }

    /* JADX INFO: renamed from: com.bumptech.glide.h$e */
    public static class e extends a {
        public e(Class<?> cls) {
            super("Failed to find source encoder for data class: " + cls);
        }
    }

    public C8206h() {
        InterfaceC18591e<List<Throwable>> interfaceC18591eM75873e = C14573a.m75873e();
        this.f39801j = interfaceC18591eM75873e;
        this.f39792a = new C18433q(interfaceC18591eM75873e);
        this.f39793b = new C13042a();
        this.f39794c = new C13046e();
        this.f39795d = new C13047f();
        this.f39796e = new C8219f();
        this.f39797f = new C0169f();
        this.f39798g = new C13043b();
        m43597r(Arrays.asList("Animation", "Bitmap", "BitmapDrawable"));
    }

    /* JADX INFO: renamed from: a */
    public <Data, TResource> C8206h m43580a(Class<Data> cls, Class<TResource> cls2, InterfaceC15929k<Data, TResource> interfaceC15929k) {
        m43584e("legacy_append", cls, cls2, interfaceC15929k);
        return this;
    }

    /* JADX INFO: renamed from: b */
    public <Model, Data> C8206h m43581b(Class<Model> cls, Class<Data> cls2, InterfaceC18432p<Model, Data> interfaceC18432p) {
        this.f39792a.m89431a(cls, cls2, interfaceC18432p);
        return this;
    }

    /* JADX INFO: renamed from: c */
    public <Data> C8206h m43582c(Class<Data> cls, InterfaceC15922d<Data> interfaceC15922d) {
        this.f39793b.m70214a(cls, interfaceC15922d);
        return this;
    }

    /* JADX INFO: renamed from: d */
    public <TResource> C8206h m43583d(Class<TResource> cls, InterfaceC15930l<TResource> interfaceC15930l) {
        this.f39795d.m70231a(cls, interfaceC15930l);
        return this;
    }

    /* JADX INFO: renamed from: e */
    public <Data, TResource> C8206h m43584e(String str, Class<Data> cls, Class<TResource> cls2, InterfaceC15929k<Data, TResource> interfaceC15929k) {
        this.f39794c.m70225a(str, interfaceC15929k, cls, cls2);
        return this;
    }

    /* JADX INFO: renamed from: f */
    public final <Data, TResource, Transcode> List<C16710i<Data, TResource, Transcode>> m43585f(Class<Data> cls, Class<TResource> cls2, Class<Transcode> cls3) {
        ArrayList arrayList = new ArrayList();
        for (Class cls4 : this.f39794c.m70228d(cls, cls2)) {
            for (Class cls5 : this.f39797f.m790b(cls4, cls3)) {
                arrayList.add(new C16710i(cls, cls4, cls5, this.f39794c.m70226b(cls, cls4), this.f39797f.m789a(cls4, cls5), this.f39801j));
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: g */
    public List<ImageHeaderParser> m43586g() {
        List<ImageHeaderParser> listM70218b = this.f39798g.m70218b();
        if (listM70218b.isEmpty()) {
            throw new b();
        }
        return listM70218b;
    }

    /* JADX INFO: renamed from: h */
    public <Data, TResource, Transcode> C16721t<Data, TResource, Transcode> m43587h(Class<Data> cls, Class<TResource> cls2, Class<Transcode> cls3) {
        Class<Data> cls4;
        Class<TResource> cls5;
        Class<Transcode> cls6;
        C16721t<Data, TResource, Transcode> c16721tM70219a = this.f39800i.m70219a(cls, cls2, cls3);
        C16721t<Data, TResource, Transcode> c16721t = null;
        if (this.f39800i.m70221c(c16721tM70219a)) {
            return null;
        }
        if (c16721tM70219a != null) {
            return c16721tM70219a;
        }
        List<C16710i<Data, TResource, Transcode>> listM43585f = m43585f(cls, cls2, cls3);
        if (listM43585f.isEmpty()) {
            cls4 = cls;
            cls5 = cls2;
            cls6 = cls3;
        } else {
            cls4 = cls;
            cls5 = cls2;
            cls6 = cls3;
            c16721t = new C16721t<>(cls4, cls5, cls6, listM43585f, this.f39801j);
        }
        this.f39800i.m70222d(cls4, cls5, cls6, c16721t);
        return c16721t;
    }

    /* JADX INFO: renamed from: i */
    public <Model> List<InterfaceC18431o<Model, ?>> m43588i(Model model) {
        return this.f39792a.m89433d(model);
    }

    /* JADX INFO: renamed from: j */
    public <Model, TResource, Transcode> List<Class<?>> m43589j(Class<Model> cls, Class<TResource> cls2, Class<Transcode> cls3) {
        List<Class<?>> listM70223a = this.f39799h.m70223a(cls, cls2, cls3);
        if (listM70223a == null) {
            listM70223a = new ArrayList<>();
            Iterator<Class<?>> it = this.f39792a.m89432c(cls).iterator();
            while (it.hasNext()) {
                for (Class<?> cls4 : this.f39794c.m70228d(it.next(), cls2)) {
                    if (!this.f39797f.m790b(cls4, cls3).isEmpty() && !listM70223a.contains(cls4)) {
                        listM70223a.add(cls4);
                    }
                }
            }
            this.f39799h.m70224b(cls, cls2, cls3, Collections.unmodifiableList(listM70223a));
        }
        return listM70223a;
    }

    /* JADX INFO: renamed from: k */
    public <X> InterfaceC15930l<X> m43590k(InterfaceC16723v<X> interfaceC16723v) throws d {
        InterfaceC15930l<X> interfaceC15930lM70232b = this.f39795d.m70232b(interfaceC16723v.mo83704c());
        if (interfaceC15930lM70232b != null) {
            return interfaceC15930lM70232b;
        }
        throw new d(interfaceC16723v.mo83704c());
    }

    /* JADX INFO: renamed from: l */
    public <X> InterfaceC8218e<X> m43591l(X x10) {
        return this.f39796e.m43698a(x10);
    }

    /* JADX INFO: renamed from: m */
    public <X> InterfaceC15922d<X> m43592m(X x10) throws e {
        InterfaceC15922d<X> interfaceC15922dM70215b = this.f39793b.m70215b(x10.getClass());
        if (interfaceC15922dM70215b != null) {
            return interfaceC15922dM70215b;
        }
        throw new e(x10.getClass());
    }

    /* JADX INFO: renamed from: n */
    public boolean m43593n(InterfaceC16723v<?> interfaceC16723v) {
        return this.f39795d.m70232b(interfaceC16723v.mo83704c()) != null;
    }

    /* JADX INFO: renamed from: o */
    public C8206h m43594o(ImageHeaderParser imageHeaderParser) {
        this.f39798g.m70217a(imageHeaderParser);
        return this;
    }

    /* JADX INFO: renamed from: p */
    public C8206h m43595p(InterfaceC8218e.a<?> aVar) {
        this.f39796e.m43699b(aVar);
        return this;
    }

    /* JADX INFO: renamed from: q */
    public <TResource, Transcode> C8206h m43596q(Class<TResource> cls, Class<Transcode> cls2, InterfaceC0168e<TResource, Transcode> interfaceC0168e) {
        this.f39797f.m791c(cls, cls2, interfaceC0168e);
        return this;
    }

    /* JADX INFO: renamed from: r */
    public final C8206h m43597r(List<String> list) {
        ArrayList arrayList = new ArrayList(list.size());
        arrayList.add("legacy_prepend_all");
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        arrayList.add("legacy_append");
        this.f39794c.m70229e(arrayList);
        return this;
    }

    /* JADX INFO: renamed from: com.bumptech.glide.h$c */
    public static class c extends a {
        public <M> c(M m10, List<InterfaceC18431o<M, ?>> list) {
            super("Found ModelLoaders for model class: " + list + ", but none that handle this specific model instance: " + m10);
        }

        public c(Object obj) {
            super("Failed to find any ModelLoaders registered for model class: " + obj.getClass());
        }

        public c(Class<?> cls, Class<?> cls2) {
            super("Failed to find any ModelLoaders for model: " + cls + " and data: " + cls2);
        }
    }
}
