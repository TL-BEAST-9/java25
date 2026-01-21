import java.awt.*;
import java.awt.event.*;

class Frm12P extends Frame implements FocusListener, AdjustmentListener, ActionListener
{
   Label lr,lg,lb,lclr;
   Scrollbar sr,sg,sb;
   TextField tr,tg,tb;
   Panel pr,pg,pb,pclr;
    Button bx;
    int r, g, b;
    Color cr, cg, cb, cclr;

    Frm12P() {
        super("Scrollbar");

        lr = new Label("Red");
        lg = new Label("Green");
        lb = new Label("Blue");
        lclr = new Label("Color");

        pr = new Panel();
        pg = new Panel();
        pb = new Panel();
        pclr = new Panel();

        sr = new Scrollbar(Scrollbar.VERTICAL, 0, 10, 0, 255);
        sg = new Scrollbar(Scrollbar.VERTICAL, 0, 10, 0, 255);
        sb = new Scrollbar(Scrollbar.VERTICAL, 0, 10, 0, 255);

        sr.addAdjustmentListener(this);
        sg.addAdjustmentListener(this);
        sb.addAdjustmentListener(this);

        tr = new TextField(6);
        tg = new TextField(6);
        tb = new TextField(6);

        tr.addFocusListener(this);
        tg.addFocusListener(this);
        tb.addFocusListener(this);

        // NEW: Add TextListeners for live update
        tr.addTextListener(this);
        tg.addTextListener(this);
        tb.addTextListener(this);

        bx = new Button("Exit");
        bx.addActionListener(this);

        setLayout(null);

        lr.setBounds(50, 50, 30, 20);
        sr.setBounds(50, 80, 30, 200);
        tr.setBounds(50, 290, 30, 20);
        pr.setBounds(50, 320, 30, 20);

        lg.setBounds(100, 50, 30, 20);
        sg.setBounds(100, 80, 30, 200);
        tg.setBounds(100, 290, 30, 20);
        pg.setBounds(100, 320, 30, 20);

        lb.setBounds(150, 50, 30, 20);
        sb.setBounds(150, 80, 30, 200);
        tb.setBounds(150, 290, 30, 20);
        pb.setBounds(150, 320, 30, 20);

        lclr.setBounds(200, 50, 100, 20);
        pclr.setBounds(200, 80, 100, 230);
        bx.setBounds(200, 320, 100, 20);

        add(lr); add(sr); add(tr); add(pr);
        add(lg); add(sg); add(tg); add(pg);
        add(lb); add(sb); add(tb); add(pb);
        add(lclr); add(pclr); add(bx);

        setSize(350, 390);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        System.exit(0);
    }

    public void focusGained(FocusEvent e) {}

    public void focusLost(FocusEvent e) {
        updateFromTextFields(); // Still keep this for safety
    }

    public void textValueChanged(TextEvent e) {
        updateFromTextFields(); // Live update while typing
    }

    private void updateFromTextFields() {
        try {
            r = Integer.parseInt(tr.getText());
            g = Integer.parseInt(tg.getText());
            b = Integer.parseInt(tb.getText());

            if (r < 0 || r > 255 || g < 0 || g > 255 || b < 0 || b > 255)
                return;

            sr.setValue(r);
            sg.setValue(g);
            sb.setValue(b);

            updateColors();
        } catch (Exception ex) {
            // Ignore invalid input while typing
        }
    }

    public void adjustmentValueChanged(AdjustmentEvent e) {
        Object src = e.getSource();

        if (src == sr) {
            r = sr.getValue();
            tr.setText("" + r);
        } else if (src == sg) {
            g = sg.getValue();
            tg.setText("" + g);
        } else if (src == sb) {
            b = sb.getValue();
            tb.setText("" + b);
        }

        updateColors();
    }

    private void updateColors() {
        cr = new Color(r, 0, 0);
        cg = new Color(0, g, 0);
        cb = new Color(0, 0, b);
        cclr = new Color(r, g, b);

        pr.setBackground(cr);
        pg.setBackground(cg);
        pb.setBackground(cb);
        pclr.setBackground(cclr);
    }

    public static void main(String[] args) {
        new Frm12P();
    }
}
