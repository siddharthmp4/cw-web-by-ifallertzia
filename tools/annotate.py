import re, sys
sys.path.insert(0,'/home/user/cw-web-by-ifallertzia/tools')
from deobf import dec

def annotate(path):
    txt=open(path,encoding='utf-8',errors='replace').read()
    def rep(m):
        d=dec(m.group(1))
        if d is None: return m.group(0)
        return '"'+d.replace('"','\\"').replace('\n','\\n')+'"'
    return re.sub(r'C0343\.m2530\("([^"]+)"\)', rep, txt)

if __name__=="__main__":
    for p in sys.argv[1:]:
        print(annotate(p))
