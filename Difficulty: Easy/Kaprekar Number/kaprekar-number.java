class Solution {
  public boolean isKaprekar(int n) {
    // code here
    if (n == 1)
      return true;

    // Square ko String mein convert karo (long use kiya taaki overflow na ho)
    String sq = String.valueOf((long)n * n);

    // Har possible jagah (index 1 se length-1 tak) se string ko 2 parts mein
    // kaato
    for (int i = 1; i < sq.length(); i++) {
      int left = Integer.parseInt(sq.substring(0, i));
      int right = Integer.parseInt(sq.substring(i));

      // Right part 0 nahi hona chahiye aur dono ka sum n ke barabar ho
      if (right > 0 && left + right == n) {
        return true;
      }
    }

    return false;
  }
};