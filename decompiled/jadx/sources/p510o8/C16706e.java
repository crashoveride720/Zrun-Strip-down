package p510o8;

import java.io.File;
import p477m8.C15927i;
import p477m8.InterfaceC15922d;
import p573q8.InterfaceC17637a;

/* JADX INFO: renamed from: o8.e */
/* JADX INFO: loaded from: classes3.dex */
public class C16706e<DataType> implements InterfaceC17637a.b {

    /* JADX INFO: renamed from: a */
    public final InterfaceC15922d<DataType> f86703a;

    /* JADX INFO: renamed from: b */
    public final DataType f86704b;

    /* JADX INFO: renamed from: c */
    public final C15927i f86705c;

    public C16706e(InterfaceC15922d<DataType> interfaceC15922d, DataType datatype, C15927i c15927i) {
        this.f86703a = interfaceC15922d;
        this.f86704b = datatype;
        this.f86705c = c15927i;
    }

    @Override // p573q8.InterfaceC17637a.b
    /* JADX INFO: renamed from: a */
    public boolean mo83585a(File file) {
        return this.f86703a.mo81364a(this.f86704b, file, this.f86705c);
    }
}
