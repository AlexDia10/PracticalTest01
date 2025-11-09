package ro.pub.cs.systems.eim.practicaltest01;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

import ro.pub.cs.systems.eim.practicaltest01.Constants;

public class PracticalTest01Service extends Service {

    private ProcessingThread processingThread = null;

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        int firstNumber = intent.getIntExtra(Constants.FIRST_NUMBER, -1);
        int secondNumber = intent.getIntExtra(Constants.SECOND_NUMBER, -1);

        processingThread = new ProcessingThread(this, firstNumber, secondNumber);
        processingThread.start();

        // serviciul trebuie repornit în situația în care este distrus pentru a se recupera resursele pe care acesta le utilizează
        return Service.START_REDELIVER_INTENT;
    }

    @Override
    public IBinder onBind(Intent intent) {
        // va furniza un rezultat null, întrucât nu este necesară o interfață
        return null;
    }

    @Override
    public void onDestroy() {
        processingThread.stopThread();
    }

}