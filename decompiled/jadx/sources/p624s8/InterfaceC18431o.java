package p624s8;

import com.bumptech.glide.load.data.InterfaceC8217d;
import java.util.Collections;
import java.util.List;
import p365h9.C14196k;
import p477m8.C15927i;
import p477m8.InterfaceC15924f;

/* JADX INFO: renamed from: s8.o */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC18431o<Model, Data> {
    /* JADX INFO: renamed from: a */
    boolean mo89366a(Model model);

    /* JADX INFO: renamed from: b */
    a<Data> mo89367b(Model model, int i10, int i11, C15927i c15927i);

    /* JADX INFO: renamed from: s8.o$a */
    public static class a<Data> {

        /* JADX INFO: renamed from: a */
        public final InterfaceC15924f f94018a;

        /* JADX INFO: renamed from: b */
        public final List<InterfaceC15924f> f94019b;

        /* JADX INFO: renamed from: c */
        public final InterfaceC8217d<Data> f94020c;

        public a(InterfaceC15924f interfaceC15924f, List<InterfaceC15924f> list, InterfaceC8217d<Data> interfaceC8217d) {
            this.f94018a = (InterfaceC15924f) C14196k.m74656d(interfaceC15924f);
            this.f94019b = (List) C14196k.m74656d(list);
            this.f94020c = (InterfaceC8217d) C14196k.m74656d(interfaceC8217d);
        }

        public a(InterfaceC15924f interfaceC15924f, InterfaceC8217d<Data> interfaceC8217d) {
            this(interfaceC15924f, Collections.EMPTY_LIST, interfaceC8217d);
        }
    }
}
