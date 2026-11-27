import javax.swing.JFrame;
import java.awt.Container;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.ImageIcon;
import java.awt.event.MouseEvent;
import java.awt.event.MouseAdapter;

import java.awt.Font;

public class WorkD4 extends JFrame {
  String file = "./img/Earth.png";
  String[] filelist = { "./img/Earth.png", "./img/milkdrop.png" };
  JButton button1, button2;
  JLabel label;

  WorkD4(String windowName, int wt, int ht) {
    super(windowName);
    super.setDefaultCloseOperation(javax.swing.JFrame.EXIT_ON_CLOSE);
    super.setSize(wt, ht);

    // コンポーネントを配置する領域の取得と配置方法の指定
    Container contentPane = super.getContentPane();
    contentPane.setLayout(new BoxLayout(contentPane, javax.swing.BoxLayout.Y_AXIS));

    // コンポーネントのインスタンスの生成
    button1 = new JButton("Earth");
    button2 = new JButton("MilkCrown");
    label = new JLabel(); // 画像や図形を描画できるコンポーネント

    // ボタンのフォントサイズを変更しておく
    button1.setFont(new Font(Font.SERIF, Font.PLAIN, 24));
    button2.setFont(new Font(Font.SERIF, Font.PLAIN, 24));

    // ボタンを押すイベントが発生したらmouseClickedメソッドが呼び出されるようにリスナを設定
    // button1，button2ともにadapterをマウスリスナとして設定する
    ActionAdapter adapter = new ActionAdapter();
    button1.addMouseListener(adapter);
    button2.addMouseListener(adapter);

    // コンポーネントの配置
    contentPane.add(button1);
    contentPane.add(button2);
    contentPane.add(label);
  }

  class ActionAdapter extends MouseAdapter {

    ImageIcon icon;

    public void mouseClicked(MouseEvent e) {
      if (e.getSource() == button1) {
        //// アイコンの生成
        icon = new ImageIcon(filelist[0]);
        //// ラベルへのアイコンの設定
        label.setIcon(icon);
      } else if (e.getSource() == button2) {
        //// アイコンの生成
        icon = new ImageIcon(filelist[1]);
        //// ラベルへのアイコンの設定
        label.setIcon(icon);
      }
    }
  }

  public static void main(String[] args) {
    // wd0をWorkD4クラスのインスタンスに変更する
    WorkD4 wd0 = new WorkD4("課題4", 800, 600);
    wd0.setVisible(true);
  }
}
