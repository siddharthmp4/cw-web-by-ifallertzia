import base64, sys, re, os, json

def dec(s, key="UTF-8"):
    try:
        b = bytearray(base64.b64decode(s + "=" * (-len(s) % 4)))
    except Exception:
        return None
    k = key.encode()
    out = bytearray()
    j = 0
    for ch in b:
        out.append(ch ^ k[j % len(k)])
        j += 1
    try:
        return out.decode("utf-8")
    except Exception:
        return None

def extract(path):
    txt = open(path, encoding="utf-8", errors="replace").read()
    res = []
    for m in re.finditer(r'C0343\.m2530\("([^"]+)"\)', txt):
        d = dec(m.group(1))
        if d is not None:
            res.append((m.group(1), d))
    return res

if __name__ == "__main__":
    for p in sys.argv[1:]:
        print("###", p)
        seen = set()
        for enc, d in extract(p):
            if d in seen: continue
            seen.add(d)
            print(repr(d))
