package com.yourname.notes;

import android.app.Application;

import com.yourname.notes.business.AppService;
import com.yourname.notes.business.DefaultAppService;
import com.yourname.notes.persistence.NoteDaoMemory;

public class MyContext extends Application {
    private AppService appService;
    @Override
    public void onCreate() {
        super.onCreate();
        appService = DefaultAppService.getInstance();
        DefaultAppService.init(new NoteDaoMemory());
    }
    public AppService getAppService(){
        return appService;
    }
}
