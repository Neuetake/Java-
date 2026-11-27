public class CipherC8 {
  private String key;

  public CipherC8(String key) {
    this.key = key;
  }

  public String decrypt(String cipherText) {
    StringBuilder plainText = new StringBuilder();
    for (int i = 0; i < cipherText.length(); i++) {
      char c = cipherText.charAt(i);

      // 「ヴィジュネル暗号」のルールにしたがって解読する

      plainText.append(c);

    }

    // 解読した文章を文字列にして返す
    return plainText.toString();
  }
}
