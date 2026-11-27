import javax.swing.JFrame;
import java.awt.Container;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;

import java.awt.event.MouseEvent;
import java.awt.event.MouseAdapter;

import java.awt.Font;

public class WorkD3 extends JFrame {
  JLabel label;
  JButton button1, button2;

  WorkD3(String windowName, int wt, int ht) {
    super(windowName);
    super.setDefaultCloseOperation(javax.swing.JFrame.EXIT_ON_CLOSE);
    super.setSize(wt, ht);

    // コンポーネントを配置する領域の取得と配置方法の指定
    Container contentPane = super.getContentPane();
    contentPane.setLayout(new BoxLayout(contentPane, javax.swing.BoxLayout.Y_AXIS));

    // コンポーネントのインスタンスの生成
    button1 = new JButton("スタート");
    button2 = new JButton("ストップ");
    label = new JLabel("10秒チャレンジ");

    // コンポーネントの配置
    contentPane.add(button1);
    contentPane.add(button2);
    contentPane.add(label);

    // ラベルとボタンのフォントサイズを変更しておく
    label.setFont(new Font(Font.SERIF, Font.PLAIN, 24));
    button1.setFont(new Font(Font.SERIF, Font.PLAIN, 24));
    button2.setFont(new Font(Font.SERIF, Font.PLAIN, 24));

    // ボタンが押すイベントが発生したらmouseClickedメソッドが呼び出されるようにリスナを設定
    ActionAdapter adapter = new ActionAdapter();
    button1.addMouseListener(adapter);
    button2.addMouseListener(adapter);

  }

  class ActionAdapter extends MouseAdapter {
    long start = 0, end = 0;

    public void mouseClicked(MouseEvent e) {
      if (e.getSource() == button1) {
        start = System.currentTimeMillis();
        label.setText("カウントスタート");

      } else if (e.getSource() == button2) {

        int time = 0;
        end = System.currentTimeMillis();
        time = (int) (end - start) / 1000; // 開始から終了までの時間を計算して秒に変換（結果は整数）
        if (time == 10) {
          label.setText(time + "秒で成功！");

        } else {
          label.setText(time + "秒で失敗");
        }

      }

    }
  }

  public static void main(String[] args) {
    // wd0をWorkD3クラスのインスタンスに変更する
    WorkD3 wd0 = new WorkD3("課題3", 800, 600);
    wd0.setVisible(true);
  }

}
