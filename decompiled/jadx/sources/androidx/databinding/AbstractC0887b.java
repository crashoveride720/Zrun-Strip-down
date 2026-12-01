package androidx.databinding;

/* JADX INFO: renamed from: androidx.databinding.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0887b extends C0886a {

    /* JADX INFO: renamed from: androidx.databinding.b$a */
    public class a extends InterfaceC0893h.a {
        public a() {
        }

        @Override // androidx.databinding.InterfaceC0893h.a
        /* JADX INFO: renamed from: d */
        public void mo4486d(InterfaceC0893h interfaceC0893h, int i10) {
            AbstractC0887b.this.notifyChange();
        }
    }

    public AbstractC0887b(InterfaceC0893h... interfaceC0893hArr) {
        if (interfaceC0893hArr == null || interfaceC0893hArr.length == 0) {
            return;
        }
        a aVar = new a();
        for (InterfaceC0893h interfaceC0893h : interfaceC0893hArr) {
            interfaceC0893h.addOnPropertyChangedCallback(aVar);
        }
    }

    public AbstractC0887b() {
    }
}
