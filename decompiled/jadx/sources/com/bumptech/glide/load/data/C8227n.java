package com.bumptech.glide.load.data;

import android.content.ContentResolver;
import android.content.UriMatcher;
import android.net.Uri;
import android.provider.ContactsContract;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import p614rp.C18220e1;

/* JADX INFO: renamed from: com.bumptech.glide.load.data.n */
/* JADX INFO: loaded from: classes3.dex */
public class C8227n extends AbstractC8225l<InputStream> {

    /* JADX INFO: renamed from: d */
    public static final UriMatcher f39883d;

    static {
        UriMatcher uriMatcher = new UriMatcher(-1);
        f39883d = uriMatcher;
        uriMatcher.addURI("com.android.contacts", "contacts/lookup/*/#", 1);
        uriMatcher.addURI("com.android.contacts", "contacts/lookup/*", 1);
        uriMatcher.addURI("com.android.contacts", "contacts/#/photo", 2);
        uriMatcher.addURI("com.android.contacts", "contacts/#", 3);
        uriMatcher.addURI("com.android.contacts", "contacts/#/display_photo", 4);
        uriMatcher.addURI("com.android.contacts", "phone_lookup/*", 5);
    }

    public C8227n(ContentResolver contentResolver, Uri uri) {
        super(contentResolver, uri);
    }

    @Override // com.bumptech.glide.load.data.InterfaceC8217d
    /* JADX INFO: renamed from: a */
    public Class<InputStream> mo43683a() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.data.AbstractC8225l
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public void mo43684c(InputStream inputStream) throws IOException {
        inputStream.close();
    }

    @Override // com.bumptech.glide.load.data.AbstractC8225l
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public InputStream mo43685f(Uri uri, ContentResolver contentResolver) throws FileNotFoundException {
        InputStream inputStreamM43718i = m43718i(uri, contentResolver);
        if (inputStreamM43718i != null) {
            return inputStreamM43718i;
        }
        C18220e1.m88572a("InputStream is null for ", uri);
        return null;
    }

    /* JADX INFO: renamed from: i */
    public final InputStream m43718i(Uri uri, ContentResolver contentResolver) throws FileNotFoundException {
        int iMatch = f39883d.match(uri);
        if (iMatch != 1) {
            if (iMatch == 3) {
                return m43719j(contentResolver, uri);
            }
            if (iMatch != 5) {
                return contentResolver.openInputStream(uri);
            }
        }
        Uri uriLookupContact = ContactsContract.Contacts.lookupContact(contentResolver, uri);
        if (uriLookupContact != null) {
            return m43719j(contentResolver, uriLookupContact);
        }
        throw new FileNotFoundException("Contact cannot be found");
    }

    /* JADX INFO: renamed from: j */
    public final InputStream m43719j(ContentResolver contentResolver, Uri uri) {
        return ContactsContract.Contacts.openContactPhotoInputStream(contentResolver, uri, true);
    }
}
