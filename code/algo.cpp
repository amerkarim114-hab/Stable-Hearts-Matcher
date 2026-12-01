// Stable Hearts Matcher. Author: Amer Karim
#include <iostream>
#include <string>
#include <vector>

long long rnd(long long s) {
  return (((s * 75) + 74)%65537);
}
long long hsh(std::string w) {
  long long h = 7;
  for (long long i = 0; i < (long long)w.size(); i++) {
    h = (((h * 31) + (long long)(unsigned char)w[i])%65537);
  }
  return h;
}
long long shuf(std::vector<long long>& a, long long off, long long n, long long seed) {
  long long j = (n - 1);
  while ((j > 0)) {
    seed = rnd(seed);
    long long k = (seed%(j + 1));
    long long t = a[(off + j)];
    a[(off + j)] = a[(off + k)];
    a[(off + k)] = t;
    j = (j - 1);
  }
  return seed;
}
std::string match(long long seed) {
  long long n = 6;
  std::vector<long long> pm = std::vector<long long>((size_t)(36),0);
  std::vector<long long> pw = std::vector<long long>((size_t)(36),0);
  for (long long i = 0; i < n; i++) {
    for (long long j = 0; j < n; j++) {
      pm[((i * n) + j)] = j;
      pw[((i * n) + j)] = j;
    }
  }
  for (long long i = 0; i < n; i++) {
    seed = shuf(pm, (i * n), n, seed);
    seed = shuf(pw, (i * n), n, seed);
  }
  std::vector<long long> rank = std::vector<long long>((size_t)(36),0);
  for (long long w = 0; w < n; w++) {
    for (long long j = 0; j < n; j++) {
      rank[((w * n) + pw[((w * n) + j)])] = j;
    }
  }
  std::vector<long long> nxt = std::vector<long long>((size_t)(6),0);
  std::vector<long long> hm = std::vector<long long>((size_t)(6),99);
  std::vector<long long> wh = std::vector<long long>((size_t)(6),99);
  for (long long r = 0; r < 40; r++) {
    for (long long m = 0; m < n; m++) {
      if ((hm[m] == 99)) {
        long long w = pm[((m * n) + nxt[m])];
        nxt[m] = (nxt[m] + 1);
        if ((wh[w] == 99)) {
          wh[w] = m;
          hm[m] = w;
        } else {
          long long cur = wh[w];
          if ((rank[((w * n) + m)] < rank[((w * n) + cur)])) {
            wh[w] = m;
            hm[m] = w;
            hm[cur] = 99;
          }
        }
      }
    }
  }
  std::string o = "";
  for (long long m = 0; m < n; m++) {
    o = (((((o + "A") + std::to_string((m + 1))) + "-B") + std::to_string((hm[m] + 1))) + " ");
  }
  return o;
}
int main() {
  std::cout << match(hsh("moon")) << "\n";
  std::cout << match(hsh("forever")) << "\n";
  return 0;
}
