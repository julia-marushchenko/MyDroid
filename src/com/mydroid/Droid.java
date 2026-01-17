/**
 *  Java program of a Droid with battery level and name. Droid can perform tasks, do energy report and share battery.
 */

package com.mydroid;

/**
 *  Droid class.
 */
public class Droid {

    // Fields of class Droid.
    int batteryLevel;
    String name;

    public Droid(String droidName) {

        this.name = droidName;
        this.batteryLevel = 100;

    }

    public void performTask(String task) {

        System.out.println(name + " is performing task: " + task + ".");
        batteryLevel-=10;

    }

    public void energyReport() {

        System.out.println("Battery level: " + batteryLevel);

    }

    public void energyTransfer(Droid droid){

        if (batteryLevel > 20) {
            batteryLevel-=10;
            droid.batteryLevel+=10;
        }

    }

    public String toString() {
        return "Droid" + name;
    }

    public static void main(String [] args) {

        Droid droid = new Droid("Codey");

        System.out.println(droid.name);

        droid.performTask("cooking");

        droid.performTask("painting");

        droid.energyReport();

        Droid droid1 = new Droid("Drone");

        droid1.performTask("cooking");

        droid1.performTask("painting");

        droid1.performTask("dancing");

        droid1.performTask("reading");

        droid1.energyReport();

        droid.energyTransfer(droid1);

        droid.energyReport();

        droid1.energyReport();

    }
}