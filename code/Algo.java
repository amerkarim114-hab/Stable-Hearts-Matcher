// Stable Hearts Matcher. Author: Amer Karim
public class Main {
static long[] fillj(long[] a, long v) { java.util.Arrays.fill(a, v); return a; }
static long rnd(long s) {
  return (((s * 75L) + 74L)%65537L);
}
static long hsh(String w) {
  long h = 7L;
  for (long i = 0; i < w.length(); i++) {
    h = (((h * 31L) + (long)w.charAt((int)(i)))%65537L);
  }
  return h;
}
static long shuf(long[] a, long off, long n, long seed) {
  long j = (n - 1L);
  while ((j > 0L)) {
    seed = rnd(seed);
    long k = (seed%(j + 1L));
    long t = a[(int)((off + j))];
    a[(int)((off + j))] = a[(int)((off + k))];
    a[(int)((off + k))] = t;
    j = (j - 1L);
  }
  return seed;
}
static String match(long seed) {
  long n = 6L;
  long[] pm = fillj(new long[(int)(36L)], 0L);
  long[] pw = fillj(new long[(int)(36L)], 0L);
  for (long i = 0; i < n; i++) {
    for (long j = 0; j < n; j++) {
      pm[(int)(((i * n) + j))] = j;
      pw[(int)(((i * n) + j))] = j;
    }
  }
  for (long i = 0; i < n; i++) {
    seed = shuf(pm, (i * n), n, seed);
    seed = shuf(pw, (i * n), n, seed);
  }
  long[] rank = fillj(new long[(int)(36L)], 0L);
  for (long w = 0; w < n; w++) {
    for (long j = 0; j < n; j++) {
      rank[(int)(((w * n) + pw[(int)(((w * n) + j))]))] = j;
    }
  }
  long[] nxt = fillj(new long[(int)(6L)], 0L);
  long[] hm = fillj(new long[(int)(6L)], 99L);
  long[] wh = fillj(new long[(int)(6L)], 99L);
  for (long r = 0; r < 40L; r++) {
    for (long m = 0; m < n; m++) {
      if ((hm[(int)(m)] == 99L)) {
        long w = pm[(int)(((m * n) + nxt[(int)(m)]))];
        nxt[(int)(m)] = (nxt[(int)(m)] + 1L);
        if ((wh[(int)(w)] == 99L)) {
          wh[(int)(w)] = m;
          hm[(int)(m)] = w;
        } else {
          long cur = wh[(int)(w)];
          if ((rank[(int)(((w * n) + m))] < rank[(int)(((w * n) + cur))])) {
            wh[(int)(w)] = m;
            hm[(int)(m)] = w;
            hm[(int)(cur)] = 99L;
          }
        }
      }
    }
  }
  String o = "";
  for (long m = 0; m < n; m++) {
    o = (((((o + "A") + String.valueOf((m + 1L))) + "-B") + String.valueOf((hm[(int)(m)] + 1L))) + " ");
  }
  return o;
}
public static void main(String[] args) {
  System.out.println(match(hsh("moon")));
  System.out.println(match(hsh("forever")));
}
}
