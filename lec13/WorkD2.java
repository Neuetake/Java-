import javax.swing.JFrame;
import java.awt.Container;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;

import java.awt.event.MouseEvent;
import java.awt.event.MouseAdapter;

import java.awt.Font;

public class WorkD2 extends JFrame {
  JLabel label;
  JButton button1, button2;

  WorkD2(String windowName, int wt, int ht) {
    super(windowName);
    super.setDefaultCloseOperation(javax.swing.JFrame.EXIT_ON_CLOSE);
    super.setSize(wt, ht);

    // コンポーネントを配置する領域の取得と配置方法の指定
    Container contentPane = super.getContentPane();
    contentPane.setLayout(new BoxLayout(contentPane, javax.swing.BoxLayout.Y_AXIS));

    // コンポーネントのインスタンスの生成
    button1 = new JButton("Button1");
    button2 = new JButton("Button2");
    label = new JLabel("JLabelにはテキスト(編集不可)や画像を表示できます");

    // コンポーネントの配置
    contentPane.add(button1);
    contentPane.add(button2);
    contentPane.add(label);

    // ラベルとボタンのフォントサイズを変更しておく
    label.setFont(new Font(Font.SERIF, Font.PLAIN, 24));
    button1.setFont(new Font(Font.SERIF, Font.PLAIN, 24));
    button2.setFont(new Font(Font.SERIF, Font.PLAIN, 24));

    /*
     * ボタンを押すイベントが発生したらmouseClickedメソッドが呼び出されるようにリスナを設定
     * button1，button2ともにadapterをマウスリスナとして設定する
     */
    ActionAdapter adapter = new ActionAdapter();
    button1.addMouseListener(adapter);
    button2.addMouseListener(adapter);
  }

  class ActionAdapter extends MouseAdapter {
    int n1, n2;

    public void mouseClicked(MouseEvent e) {

      if (e.getSource() == button1) {
        n1++;

      } else if (e.getSource() == button2) {
        n2++;

      }
      label.setText("ボタン1が" + n1 + "回とボタン2が" + n2 + "回クリックされました");
    }
  }

  public static void main(String[] args) {
    // wd0をWorkD2クラスのインスタンスに変更する
    WorkD2 wd0 = new WorkD2("課題2", 800, 600);
    wd0.setVisible(true);
  }
}
