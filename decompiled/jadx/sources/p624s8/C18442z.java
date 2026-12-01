package p624s8;

import android.net.Uri;
import com.baidu.tts.client.SpeechSynthesizer;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import p477m8.C15927i;

/* JADX INFO: renamed from: s8.z */
/* JADX INFO: loaded from: classes3.dex */
public class C18442z<Data> implements InterfaceC18431o<Uri, Data> {

    /* JADX INFO: renamed from: b */
    public static final Set<String> f94062b = Collections.unmodifiableSet(new HashSet(Arrays.asList(SpeechSynthesizer.REQUEST_PROTOCOL_HTTP, SpeechSynthesizer.REQUEST_PROTOCOL_HTTPS)));

    /* JADX INFO: renamed from: a */
    public final InterfaceC18431o<C18424h, Data> f94063a;

    /* JADX INFO: renamed from: s8.z$a */
    public static class a implements InterfaceC18432p<Uri, InputStream> {
        @Override // p624s8.InterfaceC18432p
        /* JADX INFO: renamed from: d */
        public InterfaceC18431o<Uri, InputStream> mo89371d(C18435s c18435s) {
            return new C18442z(c18435s.m89443d(C18424h.class, InputStream.class));
        }
    }

    public C18442z(InterfaceC18431o<C18424h, Data> interfaceC18431o) {
        this.f94063a = interfaceC18431o;
    }

    @Override // p624s8.InterfaceC18431o
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC18431o.a<Data> mo89367b(Uri uri, int i10, int i11, C15927i c15927i) {
        return this.f94063a.mo89367b(new C18424h(uri.toString()), i10, i11, c15927i);
    }

    @Override // p624s8.InterfaceC18431o
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo89366a(Uri uri) {
        return f94062b.contains(uri.getScheme());
    }
}
