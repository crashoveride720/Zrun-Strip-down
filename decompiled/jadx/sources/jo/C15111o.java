package jo;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.Iterator;
import p527oo.InterfaceC16999a;
import p666uo.InterfaceC19125i;
import retrofit2.C18109a0;

/* JADX INFO: renamed from: jo.o */
/* JADX INFO: loaded from: classes5.dex */
public final class C15111o implements InterfaceC19125i<String> {

    /* JADX INFO: renamed from: a */
    public final BufferedReader f81756a;

    /* JADX INFO: renamed from: jo.o$a */
    public static final class a implements Iterator<String>, InterfaceC16999a {

        /* JADX INFO: renamed from: a */
        public String f81757a;

        /* JADX INFO: renamed from: b */
        public boolean f81758b;

        public a() {
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public String next() {
            if (!hasNext()) {
                C18109a0.m88300a();
                return null;
            }
            String str = this.f81757a;
            this.f81757a = null;
            str.getClass();
            return str;
        }

        @Override // java.util.Iterator
        public boolean hasNext() throws IOException {
            if (this.f81757a == null && !this.f81758b) {
                String line = C15111o.this.f81756a.readLine();
                this.f81757a = line;
                if (line == null) {
                    this.f81758b = true;
                }
            }
            return this.f81757a != null;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public C15111o(BufferedReader bufferedReader) {
        bufferedReader.getClass();
        this.f81756a = bufferedReader;
    }

    @Override // p666uo.InterfaceC19125i
    public Iterator<String> iterator() {
        return new a();
    }
}
