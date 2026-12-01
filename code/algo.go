// Stable Hearts Matcher. Author: Amer Karim
package main

import (
	"fmt"
	"strconv"
)

func fill(a []int, v int) []int {
	for i := range a {
		a[i] = v
	}
	return a
}

func rnd(s int) int {
  return (((s * 75) + 74)%65537)
}
func hsh(w string) int {
  h := 7
  for i := 0; i < len(w); i++ {
    h = (((h * 31) + int(w[i]))%65537)
  }
  return h
}
func shuf(a []int, off int, n int, seed int) int {
  j := (n - 1)
  for (j > 0) {
    seed = rnd(seed)
    k := (seed%(j + 1))
    t := a[(off + j)]
    a[(off + j)] = a[(off + k)]
    a[(off + k)] = t
    j = (j - 1)
  }
  return seed
}
func match(seed int) string {
  n := 6
  pm := fill(make([]int, 36), 0)
  pw := fill(make([]int, 36), 0)
  for i := 0; i < n; i++ {
    for j := 0; j < n; j++ {
      pm[((i * n) + j)] = j
      pw[((i * n) + j)] = j
    }
  }
  for i := 0; i < n; i++ {
    seed = shuf(pm, (i * n), n, seed)
    seed = shuf(pw, (i * n), n, seed)
  }
  rank := fill(make([]int, 36), 0)
  for w := 0; w < n; w++ {
    for j := 0; j < n; j++ {
      rank[((w * n) + pw[((w * n) + j)])] = j
    }
  }
  nxt := fill(make([]int, 6), 0)
  hm := fill(make([]int, 6), 99)
  wh := fill(make([]int, 6), 99)
  for r := 0; r < 40; r++ {
    for m := 0; m < n; m++ {
      if (hm[m] == 99) {
        w := pm[((m * n) + nxt[m])]
        nxt[m] = (nxt[m] + 1)
        if (wh[w] == 99) {
          wh[w] = m
          hm[m] = w
        } else {
          cur := wh[w]
          if (rank[((w * n) + m)] < rank[((w * n) + cur)]) {
            wh[w] = m
            hm[m] = w
            hm[cur] = 99
          }
        }
      }
    }
  }
  o := ""
  for m := 0; m < n; m++ {
    o = (((((o + "A") + strconv.Itoa((m + 1))) + "-B") + strconv.Itoa((hm[m] + 1))) + " ")
  }
  return o
}
func main() {
  fmt.Println(match(hsh("moon")))
  fmt.Println(match(hsh("forever")))
}

var _ = strconv.Itoa
