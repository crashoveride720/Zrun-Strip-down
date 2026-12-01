package p510o8;

import android.util.Log;
import com.bumptech.glide.load.data.InterfaceC8218e;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import p010a9.InterfaceC0168e;
import p365h9.C14196k;
import p477m8.C15927i;
import p477m8.InterfaceC15929k;
import p630t1.InterfaceC18591e;

/* JADX INFO: renamed from: o8.i */
/* JADX INFO: loaded from: classes3.dex */
public class C16710i<DataType, ResourceType, Transcode> {

    /* JADX INFO: renamed from: a */
    public final Class<DataType> f86778a;

    /* JADX INFO: renamed from: b */
    public final List<? extends InterfaceC15929k<DataType, ResourceType>> f86779b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC0168e<ResourceType, Transcode> f86780c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC18591e<List<Throwable>> f86781d;

    /* JADX INFO: renamed from: e */
    public final String f86782e;

    /* JADX INFO: renamed from: o8.i$a */
    public interface a<ResourceType> {
        /* JADX INFO: renamed from: a */
        InterfaceC16723v<ResourceType> mo83642a(InterfaceC16723v<ResourceType> interfaceC16723v);
    }

    public C16710i(Class<DataType> cls, Class<ResourceType> cls2, Class<Transcode> cls3, List<? extends InterfaceC15929k<DataType, ResourceType>> list, InterfaceC0168e<ResourceType, Transcode> interfaceC0168e, InterfaceC18591e<List<Throwable>> interfaceC18591e) {
        this.f86778a = cls;
        this.f86779b = list;
        this.f86780c = interfaceC0168e;
        this.f86781d = interfaceC18591e;
        this.f86782e = "Failed DecodePath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    /* JADX INFO: renamed from: a */
    public InterfaceC16723v<Transcode> m83655a(InterfaceC8218e<DataType> interfaceC8218e, int i10, int i11, C15927i c15927i, a<ResourceType> aVar) throws C16718q {
        return this.f86780c.mo787a(aVar.mo83642a(m83656b(interfaceC8218e, i10, i11, c15927i)), c15927i);
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC16723v<ResourceType> m83656b(InterfaceC8218e<DataType> interfaceC8218e, int i10, int i11, C15927i c15927i) throws C16718q {
        List<Throwable> list = (List) C14196k.m74656d(this.f86781d.mo75879b());
        try {
            return m83657c(interfaceC8218e, i10, i11, c15927i, list);
        } finally {
            this.f86781d.mo75878a(list);
        }
    }

    /* JADX INFO: renamed from: c */
    public final InterfaceC16723v<ResourceType> m83657c(InterfaceC8218e<DataType> interfaceC8218e, int i10, int i11, C15927i c15927i, List<Throwable> list) throws C16718q {
        int size = this.f86779b.size();
        InterfaceC16723v<ResourceType> interfaceC16723vMo81379a = null;
        for (int i12 = 0; i12 < size; i12++) {
            InterfaceC15929k<DataType, ResourceType> interfaceC15929k = this.f86779b.get(i12);
            try {
                if (interfaceC15929k.mo81380b(interfaceC8218e.mo43677a(), c15927i)) {
                    interfaceC16723vMo81379a = interfaceC15929k.mo81379a(interfaceC8218e.mo43677a(), i10, i11, c15927i);
                }
            } catch (IOException | OutOfMemoryError | RuntimeException e10) {
                if (Log.isLoggable("DecodePath", 2)) {
                    Log.v("DecodePath", "Failed to decode data for " + interfaceC15929k, e10);
                }
                list.add(e10);
            }
            if (interfaceC16723vMo81379a != null) {
                break;
            }
        }
        if (interfaceC16723vMo81379a != null) {
            return interfaceC16723vMo81379a;
        }
        throw new C16718q(this.f86782e, new ArrayList(list));
    }

    public String toString() {
        return "DecodePath{ dataClass=" + this.f86778a + ", decoders=" + this.f86779b + ", transcoder=" + this.f86780c + '}';
    }
}
