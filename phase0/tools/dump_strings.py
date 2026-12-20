#!/usr/bin/env python3
import sys, os, logging
logging.disable(logging.CRITICAL)
from androguard.core.dex import DEX

APK = sys.argv[1]
OUT = sys.argv[2]
os.makedirs(OUT, exist_ok=True)
allstr = set()
with __import__('zipfile').ZipFile(APK) as z:
    for n in sorted(z.namelist()):
        if n.startswith('classes') and n.endswith('.dex'):
            data = z.read(n)
            d = DEX(data)
            for s in d.get_strings():
                allstr.add(s.get_value() if hasattr(s, 'get_value') else str(s))
with open(os.path.join(OUT, 'strings.txt'), 'w', encoding='utf-8', errors='replace') as f:
    for s in sorted(allstr):
        f.write(s + '\n')
print('strings', len(allstr))
