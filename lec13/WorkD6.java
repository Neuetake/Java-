import javax.swing.JFrame;
import java.awt.Container;
import java.awt.Component;
import javax.swing.BoxLayout;
import javax.swing.JPanel;
import javax.swing.JButton;
import java.awt.event.MouseEvent;
import java.awt.event.MouseAdapter;

import java.awt.Font;

import javax.swing.JFileChooser;
import javax.swing.filechooser.FileNameExtensionFilter;

import javax.imageio.ImageIO;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.io.IOException;

// 0.クラスとインスタンスの名前を WorkD6 に変更する。
public class WorkD6 extends JFrame {
  JButton button;
  JPanel imgpanel;
  // 選択した画像ファイル
  BufferedImage image;

  WorkD6(String windowName, int wt, int ht) {
    super(windowName);
    super.setDefaultCloseOperation(javax.swing.JFrame.EXIT_ON_CLOSE);
    super.setSize(wt, ht);

    // コンポーネントのフォントサイズを変更しておく
    javax.swing.UIManager.put("Button.font", new Font(Font.SERIF, Font.PLAIN, 24));
    javax.swing.UIManager.put("RadioButton.font", new Font(Font.SERIF, Font.PLAIN, 24));

    // コンポーネントを配置する領域の取得と配置方法の指定
    Container contentPane = super.getContentPane();
    contentPane.setLayout(new BoxLayout(contentPane, javax.swing.BoxLayout.Y_AXIS));

    // 1. フィールドに宣言されているJButtonクラスの button のインスタンスを生成しましょう。
    JButton button;

    // ボタンのラベルは "OPEN" にします。
    button = new JButton("OPEN");

    // 2. ボタンを押すイベントが発生したらmouseClickedメソッドが
    // 呼び出されるようにリスナを設定しましょう。
    ActionAdapter adapter = new ActionAdapter();
    button.addMouseListener(adapter);

    // 結果ラベルコンポーネントのインスタンスの作成
    imgpanel = new JPanel();

    // コンポーネントの配置
    // 3. コンテナ cotentPane 上に button を配置します。

    contentPane.add(button);
    contentPane.add(imgpanel);

    // すべてのコンポーネントを中央寄せする
    // 4. ボタンをコンテナの中央に配置します。以下の文のコメントを外してください。
    button.setAlignmentX(Component.CENTER_ALIGNMENT);
    imgpanel.setAlignmentX(Component.CENTER_ALIGNMENT);
  }

  // オーバーライド
  public void paint(Graphics g) {
    super.paintComponents(g);

    Graphics gc = imgpanel.getGraphics();
    if (image != null) { // 描画するファイルの image が未指定の場合は描画しない
      gc.drawImage(image, 0, 10, imgpanel);
    }
  }

  class ActionAdapter extends MouseAdapter {
    public void mouseClicked(MouseEvent e) {
      // ファイルチューザによる処理
      JFileChooser chooser = new JFileChooser("./img/");
      FileNameExtensionFilter filter = new FileNameExtensionFilter("Images", "bmp", "jpg", "jpeg", "gif", "png");
      chooser.setFileFilter(filter);
      int returnVal = chooser.showOpenDialog(button);
      if (returnVal == JFileChooser.APPROVE_OPTION) {
        try {

          // 5. 選択された画像ファイルを読み込み、フィールド image に代入しましょう。
          image = ImageIO.read(chooser.getSelectedFile());

        } catch (IOException ie) {

          // IOException を監視し、検出したら読み込み失敗の出力文を出力させる。
          System.out.println("ファイルの読み込みに失敗しました");

        }
      }
      // 【消さない】強制的に paint メソッドを呼び出し、コンポーネントを再描画する。
      repaint();
    }
  }

  public static void main(String[] args) {
    // 6. we0をWorkD6クラスのインスタンスに変更する
    WorkD6 we0 = new WorkD6("課題6", 800, 600);
    we0.setVisible(true);
  }
}
