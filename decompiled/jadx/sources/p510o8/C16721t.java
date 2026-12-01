package p510o8;

import com.bumptech.glide.load.data.InterfaceC8218e;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p365h9.C14196k;
import p477m8.C15927i;
import p630t1.InterfaceC18591e;

/* JADX INFO: renamed from: o8.t */
/* JADX INFO: loaded from: classes3.dex */
public class C16721t<Data, ResourceType, Transcode> {

    /* JADX INFO: renamed from: a */
    public final Class<Data> f86874a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC18591e<List<Throwable>> f86875b;

    /* JADX INFO: renamed from: c */
    public final List<? extends C16710i<Data, ResourceType, Transcode>> f86876c;

    /* JADX INFO: renamed from: d */
    public final String f86877d;

    public C16721t(Class<Data> cls, Class<ResourceType> cls2, Class<Transcode> cls3, List<C16710i<Data, ResourceType, Transcode>> list, InterfaceC18591e<List<Throwable>> interfaceC18591e) {
        this.f86874a = cls;
        this.f86875b = interfaceC18591e;
        this.f86876c = (List) C14196k.m74655c(list);
        this.f86877d = "Failed LoadPath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    /* JADX INFO: renamed from: a */
    public InterfaceC16723v<Transcode> m83725a(InterfaceC8218e<Data> interfaceC8218e, C15927i c15927i, int i10, int i11, C16710i.a<ResourceType> aVar) throws C16718q {
        List<Throwable> list = (List) C14196k.m74656d(this.f86875b.mo75879b());
        try {
            return m83726b(interfaceC8218e, c15927i, i10, i11, aVar, list);
        } finally {
            this.f86875b.mo75878a(list);
        }
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC16723v<Transcode> m83726b(InterfaceC8218e<Data> interfaceC8218e, C15927i c15927i, int i10, int i11, C16710i.a<ResourceType> aVar, List<Throwable> list) throws C16718q {
        int size = this.f86876c.size();
        InterfaceC16723v<Transcode> interfaceC16723vM83655a = null;
        for (int i12 = 0; i12 < size; i12++) {
            try {
                interfaceC16723vM83655a = this.f86876c.get(i12).m83655a(interfaceC8218e, i10, i11, c15927i, aVar);
            } catch (C16718q e10) {
                list.add(e10);
            }
            if (interfaceC16723vM83655a != null) {
                break;
            }
        }
        if (interfaceC16723vM83655a != null) {
            return interfaceC16723vM83655a;
        }
        throw new C16718q(this.f86877d, new ArrayList(list));
    }

    public String toString() {
        return "LoadPath{decodePaths=" + Arrays.toString(this.f86876c.toArray()) + '}';
    }
}
