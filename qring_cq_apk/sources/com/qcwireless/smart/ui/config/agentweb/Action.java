package com.qcwireless.smart.ui.config.agentweb;

import android.content.Intent;
import android.net.Uri;
import com.qcwireless.smart.ui.config.agentweb.AgentActionFragment;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class Action {
    public ArrayList a = new ArrayList();
    public int b;
    public int c;
    public Intent d;
    public Uri e;
    public AgentActionFragment.RationaleListener f;
    public AgentActionFragment.PermissionListener g;
    public AgentActionFragment.ChooserListener h;

    public static Action createPermissionsAction(String[] strArr) {
        Action action = new Action();
        action.setAction(1);
        action.setPermissions(new ArrayList<>(Arrays.asList(strArr)));
        return action;
    }

    public int getAction() {
        return this.b;
    }

    public AgentActionFragment.ChooserListener getChooserListener() {
        return this.h;
    }

    public int getFromIntention() {
        return this.c;
    }

    public Intent getIntent() {
        return this.d;
    }

    public AgentActionFragment.PermissionListener getPermissionListener() {
        return this.g;
    }

    public ArrayList<String> getPermissions() {
        return this.a;
    }

    public AgentActionFragment.RationaleListener getRationaleListener() {
        return this.f;
    }

    public Uri getUri() {
        return this.e;
    }

    public void setAction(int i) {
        this.b = i;
    }

    public void setChooserListener(AgentActionFragment.ChooserListener chooserListener) {
        this.h = chooserListener;
    }

    public Action setFromIntention(int i) {
        this.c = i;
        return this;
    }

    public void setIntent(Intent intent) {
        this.d = intent;
    }

    public void setPermissionListener(AgentActionFragment.PermissionListener permissionListener) {
        this.g = permissionListener;
    }

    public void setPermissions(ArrayList<String> arrayList) {
        this.a = arrayList;
    }

    public void setRationaleListener(AgentActionFragment.RationaleListener rationaleListener) {
        this.f = rationaleListener;
    }

    public void setUri(Uri uri) {
        this.e = uri;
    }

    public void setPermissions(String[] strArr) {
        this.a = new ArrayList(Arrays.asList(strArr));
    }
}
