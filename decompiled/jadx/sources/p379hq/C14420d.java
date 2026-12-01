package p379hq;

import com.baidu.tts.client.SpeechSynthesizer;
import java.util.ArrayList;
import java.util.List;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import p316eq.C13448d;
import p444kq.C15567a;
import p444kq.C15568b;

/* JADX INFO: renamed from: hq.d */
/* JADX INFO: loaded from: classes6.dex */
public class C14420d extends AbstractC14417a<C14420d> {

    /* JADX INFO: renamed from: j */
    public MediaType f79241j;

    /* JADX INFO: renamed from: k */
    public List<MultipartBody.Part> f79242k;

    /* JADX INFO: renamed from: l */
    public List<C13448d> f79243l;

    public C14420d(String str, EnumC14425i enumC14425i) {
        super(str, enumC14425i);
    }

    /* JADX INFO: renamed from: A */
    public final C14420d m75348A(C13448d c13448d) {
        List arrayList = this.f79243l;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.f79243l = arrayList;
        }
        arrayList.add(c13448d);
        return this;
    }

    @Override // p379hq.InterfaceC14422f
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public C14420d mo75347l(String str, Object obj) {
        return obj == null ? this : m75348A(new C13448d(str, obj));
    }

    /* JADX INFO: renamed from: C */
    public boolean m75350C() {
        return this.f79241j != null;
    }

    @Override // p379hq.InterfaceC14423g
    /* JADX INFO: renamed from: h */
    public RequestBody mo75346h() {
        return m75350C() ? C15567a.m80005b(this.f79241j, this.f79243l, this.f79242k) : C15567a.m80004a(this.f79243l);
    }

    @Override // p379hq.AbstractC14418b
    /* JADX INFO: renamed from: q */
    public String mo75334q() {
        ArrayList arrayList = new ArrayList();
        List<C13448d> listM75339v = m75339v();
        List<C13448d> list = this.f79243l;
        if (listM75339v != null) {
            arrayList.addAll(listM75339v);
        }
        if (list != null) {
            arrayList.addAll(list);
        }
        return C15567a.m80007d(mo75328e(), C15568b.m80009b(arrayList), m75338u()).toString();
    }

    public String toString() {
        String strMo75328e = mo75328e();
        if (strMo75328e.startsWith(SpeechSynthesizer.REQUEST_PROTOCOL_HTTP)) {
            strMo75328e = m75341x();
        }
        return "FormParam{url = " + strMo75328e + " bodyParam = " + this.f79243l + '}';
    }
}
