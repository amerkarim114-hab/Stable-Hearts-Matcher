# Stable Hearts Matcher. Author: Amer Karim
def rnd(s: int) -> int:
    return (s * 75 + 74) % 65537

def hsh(w: str) -> int:
    h = 7
    for i in range(len(w)):
        h = (h * 31 + ord(w[i])) % 65537
    return h

def shuf(a: list, off: int, n: int, seed: int) -> int:
    j = n - 1
    while j > 0:
        seed = rnd(seed)
        k = seed % (j + 1)
        t = a[off + j]
        a[off + j] = a[off + k]
        a[off + k] = t
        j = j - 1
    return seed

def match(seed: int) -> str:
    n = 6
    pm = [0] * 36
    pw = [0] * 36
    for i in range(n):
        for j in range(n):
            pm[i * n + j] = j
            pw[i * n + j] = j
    for i in range(n):
        seed = shuf(pm, i * n, n, seed)
        seed = shuf(pw, i * n, n, seed)
    rank = [0] * 36
    for w in range(n):
        for j in range(n):
            rank[w * n + pw[w * n + j]] = j
    nxt = [0] * 6
    hm = [99] * 6
    wh = [99] * 6
    for r in range(40):
        for m in range(n):
            if hm[m] == 99:
                w = pm[m * n + nxt[m]]
                nxt[m] = nxt[m] + 1
                if wh[w] == 99:
                    wh[w] = m
                    hm[m] = w
                else:
                    cur = wh[w]
                    if rank[w * n + m] < rank[w * n + cur]:
                        wh[w] = m
                        hm[m] = w
                        hm[cur] = 99
    o = ""
    for m in range(n):
        o = o + "A" + str(m + 1) + "-B" + str(hm[m] + 1) + " "
    return o

def main():
    print(match(hsh("moon")))
    print(match(hsh("forever")))

main()
