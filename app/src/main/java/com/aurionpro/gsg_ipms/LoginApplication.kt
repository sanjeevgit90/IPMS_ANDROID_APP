package com.aurionpro.gsg_ipms

import android.app.Application
import android.content.Context
import com.aurionpro.gsg_ipms.database.DatabaseHelper.Companion.getInstance
import com.aurionpro.gsg_ipms.utility.SharedPreferenceManager.Companion.InitializeSharedPreferences

//import android.support.multidex.MultiDex;
class LoginApplication : Application() {
    //AppComponent appComponent ;
    var context: Context? = null

    //private RefWatcher refWatcher;
    /*	public static RefWatcher getRefWatcher(Context context) {
		LoginApplication application = (LoginApplication) context.getApplicationContext();
		return application.refWatcher;
	}*/
    override fun onCreate() {
        super.onCreate()
        InitializeSharedPreferences(this)
        getInstance(this)
        instance = this
    }

    override fun attachBaseContext(base: Context) {
        super.attachBaseContext(base)
        //MultiDex.install(this);
    } /*public AppComponent getAppComponent() {
		return appComponent;
	}*/
    /*public synchronized Tracker getGoogleAnalyticsTracker() {
		com.aurionpro.gsg_ipms.AnalyticsTrackers analyticsTrackers = com.aurionpro.gsg_ipms.AnalyticsTrackers.getInstance();
		return analyticsTrackers.get(com.aurionpro.gsg_ipms.AnalyticsTrackers.Target.APP);
	}

	*/
    /***
     * Tracking screen view
     *
     * @param screenName screen name to be displayed on GA dashboard
     */
    /*
	public void trackScreenView(String screenName) {
		Tracker t = getGoogleAnalyticsTracker();

		// Set screen name.
		t.setScreenName(screenName);

		// Send a screen view.
		t.send(new HitBuilders.ScreenViewBuilder().build());

		GoogleAnalytics.getInstance(this).dispatchLocalHits();
	}

	*/
    /***
     * Tracking exception
     *
     * @param e exception to be tracked
     */
    /*
	public void trackException(Exception e) {
		if (e != null) {
			Tracker t = getGoogleAnalyticsTracker();

			t.send(new HitBuilders.ExceptionBuilder()
					.setDescription(
							new StandardExceptionParser(this, null)
									.getDescription(Thread.currentThread().getName(), e))
					.setFatal(false)
					.build()
			);
		}
	}

	*/
    /***
     * Tracking event
     *
     * @param category event category
     * @param action   action of the event
     * @param label    label
     */
    /*
	public void trackEvent(String category, String action, String label) {
		Tracker t = getGoogleAnalyticsTracker();

		// Build and send an Event.
		t.send(new HitBuilders.EventBuilder().setCategory(category).setAction(action).setLabel(label).build());
	}*/
    companion object {
        var mInstance1: LoginApplication? = null

        @get:Synchronized
        var instance: LoginApplication? = null
            private set
    }
}