// Stable Hearts Matcher. Author: Amer Karim
function rnd(s) {
  return (((s * 75) + 74)%65537);
}
function hsh(w) {
  let h = 7;
  for (let i = 0; i < w.length; i++) {
    h = (((h * 31) + w.charCodeAt(i))%65537);
  }
  return h;
}
function shuf(a, off, n, seed) {
  let j = (n - 1);
  while ((j > 0)) {
    seed = rnd(seed);
    let k = (seed%(j + 1));
    let t = a[(off + j)];
    a[(off + j)] = a[(off + k)];
    a[(off + k)] = t;
    j = (j - 1);
  }
  return seed;
}
function match(seed) {
  let n = 6;
  let pm = new Array(36).fill(0);
  let pw = new Array(36).fill(0);
  for (let i = 0; i < n; i++) {
    for (let j = 0; j < n; j++) {
      pm[((i * n) + j)] = j;
      pw[((i * n) + j)] = j;
    }
  }
  for (let i = 0; i < n; i++) {
    seed = shuf(pm, (i * n), n, seed);
    seed = shuf(pw, (i * n), n, seed);
  }
  let rank = new Array(36).fill(0);
  for (let w = 0; w < n; w++) {
    for (let j = 0; j < n; j++) {
      rank[((w * n) + pw[((w * n) + j)])] = j;
    }
  }
  let nxt = new Array(6).fill(0);
  let hm = new Array(6).fill(99);
  let wh = new Array(6).fill(99);
  for (let r = 0; r < 40; r++) {
    for (let m = 0; m < n; m++) {
      if ((hm[m] == 99)) {
        let w = pm[((m * n) + nxt[m])];
        nxt[m] = (nxt[m] + 1);
        if ((wh[w] == 99)) {
          wh[w] = m;
          hm[m] = w;
        } else {
          let cur = wh[w];
          if ((rank[((w * n) + m)] < rank[((w * n) + cur)])) {
            wh[w] = m;
            hm[m] = w;
            hm[cur] = 99;
          }
        }
      }
    }
  }
  let o = "";
  for (let m = 0; m < n; m++) {
    o = (((((o + "A") + String((m + 1))) + "-B") + String((hm[m] + 1))) + " ");
  }
  return o;
}
function main() {
  console.log(match(hsh("moon")));
  console.log(match(hsh("forever")));
}
main();
