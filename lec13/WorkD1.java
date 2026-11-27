import javax.swing.JFrame;
import java.awt.Container;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;

import java.awt.event.MouseEvent;
import java.awt.event.MouseAdapter;

import java.awt.Font;
import java.awt.Color;

public class WorkD1 extends JFrame {
  JLabel label;
  JButton button;

  WorkD1(String windowName, int wt, int ht) {
    super(windowName);
    super.setDefaultCloseOperation(javax.swing.JFrame.EXIT_ON_CLOSE);
    super.setSize(wt, ht);

    // コンポーネントを配置する領域の取得と配置方法の指定
    Container contentPane = super.getContentPane();
    contentPane.setLayout(new BoxLayout(contentPane, javax.swing.BoxLayout.Y_AXIS));

    // コンポーネントのインスタンスの生成
    button = new JButton("Change");
    label = new JLabel("JLabelにはテキスト(編集不可)や画像を表示できます");

    // コンポーネントの配置
    contentPane.add(button);
    contentPane.add(label);

    // ラベルとボタンのフォントサイズを変更しておく
    label.setFont(new Font(Font.SERIF, Font.PLAIN, 24));
    label.setBackground(new Color(255, 0, 0));
    button.setFont(new Font(Font.SERIF, Font.PLAIN, 24));

    // ボタンが押すイベントが発生したらmouseClickedメソッドが呼び出されるようにリスナを設定
    ActionAdapter adapter = new ActionAdapter();
    button.addMouseListener(adapter);

  }

  class ActionAdapter extends MouseAdapter {
    int n;

    // mouseClicked(MouseEvent)メソッドをオーバーライド
    public void mouseClicked(MouseEvent e) {
      // e.getSource()でクリックイベントが起こったコンポーネントを取得発生源がフィールドbuttonであった時の処理を書く
      if (e.getSource() == button) {
        ++n;
        // nが偶数なら学生番号，奇数なら氏名をlabelに表示する
        if (n % 2 == 0) {
          label.setText("学生番号はe1z23039");
        } else {
          label.setText("氏名は竹川新");
        }

      }
    }
  }

  public static void main(String[] args) {
    // wd0をWorkD1クラスのインスタンスに変更する
    WorkD1 wd0 = new WorkD1("課題1", 800, 600);
    wd0.setVisible(true);
  }
}
