package p722x6;

import com.baidu.p055ar.util.SystemInfoUtil;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p614rp.InterfaceC18233k;
import p614rp.InterfaceC18235l;
import p749y6.C20558e;

/* JADX INFO: renamed from: x6.a */
/* JADX INFO: loaded from: classes.dex */
public final class C20071a {

    /* JADX INFO: renamed from: a */
    public static final C20071a f99624a = new C20071a();

    /* JADX INFO: renamed from: a */
    public final C20087q m95185a(InterfaceC18235l interfaceC18235l) {
        int i10 = Integer.parseInt(interfaceC18235l.mo88634d0());
        long j10 = Long.parseLong(interfaceC18235l.mo88634d0());
        long j11 = Long.parseLong(interfaceC18235l.mo88634d0());
        C20084n.a aVar = new C20084n.a();
        int i11 = Integer.parseInt(interfaceC18235l.mo88634d0());
        for (int i12 = 0; i12 < i11; i12++) {
            C20558e.m96971b(aVar, interfaceC18235l.mo88634d0());
        }
        return new C20087q(i10, j10, j11, aVar.m95229b(), null, null, 48, null);
    }

    /* JADX INFO: renamed from: b */
    public final void m95186b(C20087q c20087q, InterfaceC18233k interfaceC18233k) throws IOException {
        interfaceC18233k.mo88661u0(c20087q.m95240d()).writeByte(10);
        interfaceC18233k.mo88661u0(c20087q.m95242f()).writeByte(10);
        interfaceC18233k.mo88661u0(c20087q.m95243g()).writeByte(10);
        Set<Map.Entry<String, List<String>>> setEntrySet = c20087q.m95241e().m95225b().entrySet();
        Iterator<T> it = setEntrySet.iterator();
        int size = 0;
        while (it.hasNext()) {
            size += ((List) ((Map.Entry) it.next()).getValue()).size();
        }
        interfaceC18233k.mo88661u0(size).writeByte(10);
        for (Map.Entry<String, List<String>> entry : setEntrySet) {
            Iterator<String> it2 = entry.getValue().iterator();
            while (it2.hasNext()) {
                interfaceC18233k.mo88620O(entry.getKey()).mo88620O(SystemInfoUtil.COLON).mo88620O(it2.next()).writeByte(10);
            }
        }
    }
}
