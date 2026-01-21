//subclass in same pkg;

package mypkg;

import java.io.*;

public class ExStudent extends Student implements Serializable {
    double mrk;

    public ExStudent() {
        super();
        mrk = 0.0;
    }

    public void setData(int a) {
        super.setData(a);
        mrk = Util.dInput("Enter marks");
    }

    public String toString() {
        String s = super.toString() + "\nMarks: " + mrk;
        return s;
    }

    public void display() {
        Util.display(toString());
    }

    public double getMarks() {
        return mrk;
    }

    public ExStudent(int a, String b, double m) {
        super(a, b);
        mrk = m;
    }

    public void setData(int a, String b, double m) {
        super.setData(a, b);
        mrk = m;
    }
}
