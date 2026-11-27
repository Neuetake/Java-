import javax.swing.JFrame;
import java.awt.Container;
import java.awt.Component;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.ImageIcon;
import java.awt.event.MouseEvent;
import java.awt.event.MouseAdapter;

import java.awt.Font;

public class WorkD5 extends JFrame {
  String[] filelist = { "./img/d1.gif", "./img/d2.gif", "./img/d3.gif", "./img/d4.gif", "./img/d5.gif",
      "./img/d6.gif" };
  JButton button1, button2;
  JLabel imglabel1, imglabel2, label;

  WorkD5(String windowName, int wt, int ht) {
    super(windowName);
    super.setDefaultCloseOperation(javax.swing.JFrame.EXIT_ON_CLOSE);
    super.setSize(wt, ht);

    // コンポーネントを配置する領域の取得と配置方法の指定
    Container contentPane = super.getContentPane();
    contentPane.setLayout(new BoxLayout(contentPane, javax.swing.BoxLayout.Y_AXIS));
    // ↑ コンポーネント add された順に縦に連なって配置されるレイアウト（BoxLayoutのY_AXIS）

    // コンポーネントのインスタンスの生成
    button1 = new JButton("DICE1");
    button2 = new JButton("DICE2");

    // ラベル(サイコロの画像)を横並びにするためのパネル
    JPanel panel = new JPanel();
    // 横並びレイアウト
    panel.setLayout(new BoxLayout(panel, javax.swing.BoxLayout.X_AXIS));

    imglabel1 = new JLabel(); // 画像や図形を描画できるコンポーネント

    imglabel2 = new JLabel(); // 画像や図形を描画できるコンポーネント

    panel.add(imglabel1); // パネルの上にサイコロ画像を配置

    panel.add(imglabel2); // パネルの上にサイコロ画像を配置

    label = new JLabel();

    // ボタンのフォントサイズを変更しておく
    button1.setFont(new Font(Font.SERIF, Font.PLAIN, 24));
    button2.setFont(new Font(Font.SERIF, Font.PLAIN, 24));
    label.setFont(new Font(Font.SERIF, Font.PLAIN, 24));

    // ボタンを押すイベントが発生したらmouseClickedメソッドが呼び出されるようにリスナを設定
    // button1，button2ともにadapterをマウスリスナとして設定する
    ActionAdapter adapter = new ActionAdapter();
    button1.addMouseListener(adapter);
    button2.addMouseListener(adapter);

    // コンポーネントの配置
    contentPane.add(button1);
    contentPane.add(button2);
    contentPane.add(panel);
    contentPane.add(label);
    // すべてのコンポーネントを中央寄せする
    button1.setAlignmentX(Component.CENTER_ALIGNMENT);
    button2.setAlignmentX(Component.CENTER_ALIGNMENT);
    panel.setAlignmentX(Component.CENTER_ALIGNMENT);
    label.setAlignmentX(Component.CENTER_ALIGNMENT);
  }

  class ActionAdapter extends MouseAdapter {
    int d1num, d2num;

    ImageIcon icon;

    public void mouseClicked(MouseEvent e) {
      int num = (int) (System.currentTimeMillis() % filelist.length);
      if (num < 0) {
        num += filelist.length;
      }

      if (e.getSource() == button1) {
        d1num = num + 1;
        label.setText("");
        icon = new ImageIcon(filelist[d1num - 1]);
        //// ラベルへのアイコンの設定
        imglabel1.setIcon(icon);
      } else if (e.getSource() == button2) {

        d2num = num + 1;
        icon = new ImageIcon(filelist[d2num - 1]);
        //// ラベルへのアイコンの設定
        imglabel2.setIcon(icon);

        // d1num と d2num の値から labelにテキストを表示する
        if (d1num == d2num) {
          label.setText("ぞろ目！");
        } else {
          label.setText("ハズレ");
        }
      }
    }
  }

  public static void main(String[] args) {
    // wd0をWorkD5クラスのインスタンスに変更する
    WorkD5 wd0 = new WorkD5("課題5", 800, 600);
    wd0.setVisible(true);
  }
}
