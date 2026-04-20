package com.qcwireless.smart.ui.base.repository.device;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.provider.ContactsContract;
import com.qcwireless.smart.QCApplication;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.ui.base.repository.dao.QcContactsDao;
import com.qcwireless.smart.ui.base.repository.dao.QcDatabase;
import com.qcwireless.smart.ui.base.repository.entity.ContactsEntity;
import com.qcwireless.smart.ui.device.contact.bean.ContactBean;
import com.qcwireless.smart.ui.device.contact.bean.PinYinStringHelper;
import com.qcwireless.smart.ui.device.contact.bean.SortComparator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\u000e\u001a\u00020\r2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0003J\u0013\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\t0\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/device/ContactsRepository;", "", "<init>", "()V", "", "Lcom/qcwireless/smart/ui/base/repository/entity/ContactsEntity;", "localList", "Landroid/content/Context;", "context", "Lcom/qcwireless/smart/ui/device/contact/bean/ContactBean;", "getContacts", "(Ljava/util/List;Landroid/content/Context;)Ljava/util/List;", "mutableList", "", "addDefaultContact", "(Ljava/util/List;)V", "deleteAllData", "queryAll", "()Ljava/util/List;", "getContactsFromPhone", "(Ljava/util/List;)Ljava/util/List;", "Lcom/qcwireless/smart/ui/base/repository/dao/QcContactsDao;", "a", "Lcom/qcwireless/smart/ui/base/repository/dao/QcContactsDao;", "qcContactDao", "", "", "b", "[Ljava/lang/String;", "PROJECTION", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ContactsRepository {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final QcContactsDao qcContactDao = QcDatabase.INSTANCE.getDatabase(QCApplication.INSTANCE.getCONTEXT()).qcContactDao();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final String[] PROJECTION = {"display_name", "data1"};

    private final List<ContactBean> getContacts(List<ContactsEntity> localList, Context context) {
        ArrayList arrayList = new ArrayList();
        ContentResolver contentResolver = context.getContentResolver();
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = contentResolver.query(ContactsContract.CommonDataKinds.Phone.CONTENT_URI, this.PROJECTION, null, null, "sort_key");
                if (cursorQuery != null) {
                    int columnIndex = cursorQuery.getColumnIndex("display_name");
                    int columnIndex2 = cursorQuery.getColumnIndex("data1");
                    while (cursorQuery.moveToNext()) {
                        String string = cursorQuery.getString(columnIndex2);
                        String string2 = cursorQuery.getString(columnIndex);
                        ContactBean contactBean = new ContactBean();
                        String headChar = PinYinStringHelper.getHeadChar(string2);
                        Intrinsics.checkNotNullExpressionValue(headChar, "getHeadChar(...)");
                        contactBean.setFirstName(headChar);
                        contactBean.setPhoneNumber(string);
                        contactBean.setContactName(string2);
                        if (!PinYinStringHelper.isLetter(contactBean.getFirstName())) {
                            contactBean.setFirstName("#");
                        }
                        Iterator<ContactsEntity> it = localList.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                ContactsEntity next = it.next();
                                if (Intrinsics.areEqual(next.getContactName(), contactBean.getContactName()) && Intrinsics.areEqual(next.getPhoneNumber(), contactBean.getPhoneNumber())) {
                                    contactBean.setSelect(true);
                                    break;
                                }
                            }
                        }
                        arrayList.add(contactBean);
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
                if (cursorQuery != null) {
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            Collections.sort(arrayList, new SortComparator());
            return arrayList;
        } catch (Throwable th) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th;
        }
    }

    public final void addDefaultContact(@NotNull List<ContactsEntity> mutableList) {
        Intrinsics.checkNotNullParameter(mutableList, "mutableList");
        if (mutableList.size() > 0) {
            this.qcContactDao.insertAll(mutableList);
        }
    }

    public final void deleteAllData() {
        this.qcContactDao.deleteList(this.qcContactDao.queryAll(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear()));
    }

    @NotNull
    public final List<ContactBean> getContactsFromPhone(@NotNull List<ContactsEntity> localList) {
        Intrinsics.checkNotNullParameter(localList, "localList");
        return getContacts(localList, QCApplication.INSTANCE.getCONTEXT());
    }

    @NotNull
    public final List<ContactsEntity> queryAll() {
        return this.qcContactDao.queryAll(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear());
    }
}
